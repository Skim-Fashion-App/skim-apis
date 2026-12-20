package app.skim.api.commerce.internal;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.Retailer;
import app.skim.api.commerce.internal.CartStore.Choice;
import app.skim.api.commerce.internal.CartStore.StoredLine;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Panier de l'abonné connecté, quel que soit son forfait (ADR 0023). Seul l'abonné voit et modifie le sien : une
 * ligne d'autrui donne {@code 404}. Une ligne dont l'article n'est plus visible pour son profil est retirée, de même
 * que le choix de livraison d'une enseigne qui n'a plus de ligne.
 */
@Service
public class CartService {

    static final int MAX_LINES = 10;
    static final int SERVICE_FEE = 499;

    private final CartStore store;
    private final ProductCatalog catalog;
    private final Clock clock;

    CartService(CartStore store, ProductCatalog catalog, Clock clock) {
        this.store = store;
        this.catalog = catalog;
        this.clock = clock;
    }

    @Transactional
    public Cart cart(SessionUser user, StyleProfile profile) {
        store.lock(user.id());
        return load(user, profile);
    }

    @Transactional
    public Cart add(SessionUser user, StyleProfile profile, UUID productId, String size, String source) {
        Product product = catalog.findVisible(productId, profile).orElseThrow(SkimException::notFound);
        if (product.variant(size).map(Product.Variant::availability).orElse(Availability.UNAVAILABLE) != Availability.AVAILABLE) {
            throw conflict(ErrorCode.SIZE_UNAVAILABLE, "Cette taille n'est pas disponible.");
        }
        store.lock(user.id());
        Cart cart = load(user, profile);
        if (cart.itemCount() >= MAX_LINES) {
            throw conflict(ErrorCode.CART_FULL, "Le panier compte déjà " + MAX_LINES + " articles.");
        }
        boolean present = cart.groups().stream().flatMap(g -> g.lines().stream())
                .anyMatch(l -> l.product().id().equals(productId) && l.size().equals(size));
        if (present) {
            throw conflict(ErrorCode.ALREADY_IN_CART, "L'article est déjà dans le panier, dans cette taille.");
        }
        store.addLine(user.id(), productId, size, source, clock.instant());
        return load(user, profile);
    }

    @Transactional
    public Cart remove(SessionUser user, StyleProfile profile, UUID lineId) {
        store.lock(user.id());
        if (!store.removeLine(user.id(), lineId)) {
            throw SkimException.notFound();
        }
        return load(user, profile);
    }

    /** Le point de retrait doit appartenir au mode ; absent, le premier du mode est retenu à la lecture. */
    @Transactional
    public Cart selectShipping(SessionUser user, StyleProfile profile, Retailer retailer, ShippingOffer.Mode mode, UUID pickupPointId) {
        store.lock(user.id());
        boolean inCart = load(user, profile).groups().stream().anyMatch(g -> g.retailer() == retailer);
        if (!inCart) {
            throw SkimException.notFound();
        }
        ShippingOffer.Option option = ShippingOffer.option(retailer, mode)
                .orElseThrow(() -> SkimException.invalidField("mode", "L'enseigne ne propose pas ce mode de livraison."));
        if (pickupPointId != null && option.pickupPoint(pickupPointId).isEmpty()) {
            throw SkimException.invalidField("pickupPointId", "Ce point de retrait n'appartient pas au mode choisi.");
        }
        store.saveChoice(user.id(), retailer, new Choice(mode, pickupPointId));
        return load(user, profile);
    }

    /** Lit le panier, retire ce qui n'a plus lieu d'être et calcule les montants. Appelé sous le verrou du panier. */
    private Cart load(SessionUser user, StyleProfile profile) {
        Map<UUID, Product> visible = new HashMap<>();
        List<UUID> gone = new ArrayList<>();
        Map<Retailer, List<Cart.Line>> linesByRetailer = new HashMap<>();
        for (StoredLine line : store.lines(user.id())) {
            Product product = visible.computeIfAbsent(line.productId(), id -> catalog.findVisible(id, profile).orElse(null));
            if (product == null) {
                gone.add(line.id());
                continue;
            }
            linesByRetailer.computeIfAbsent(product.retailer(), r -> new ArrayList<>())
                    .add(new Cart.Line(line.id(), product, line.size(), line.source()));
        }
        store.removeLines(user.id(), gone);

        Map<Retailer, Choice> choices = store.choices(user.id());
        List<Cart.Group> groups = new ArrayList<>();
        for (Retailer retailer : Retailer.values()) {
            List<Cart.Line> lines = linesByRetailer.get(retailer);
            if (lines == null) {
                if (choices.containsKey(retailer)) {
                    store.removeChoice(user.id(), retailer);
                }
                continue;
            }
            groups.add(group(retailer, lines, choices.get(retailer)));
        }

        int itemCount = groups.stream().mapToInt(g -> g.lines().size()).sum();
        int itemsSubtotal = groups.stream().mapToInt(Cart.Group::subtotal).sum();
        int shippingTotal = groups.stream().mapToInt(Cart.Group::shippingCost).sum();
        int serviceFee = itemCount == 0 || user.has(Feature.NO_SERVICE_FEE) ? 0 : SERVICE_FEE;
        return new Cart(groups, itemCount, MAX_LINES, itemsSubtotal, shippingTotal, serviceFee,
                itemCount > 0 && user.has(Feature.NO_SERVICE_FEE), itemsSubtotal + shippingTotal + serviceFee);
    }

    /** Mode choisi s'il est toujours proposé, sinon livraison standard à domicile ; point choisi, sinon le premier. */
    private static Cart.Group group(Retailer retailer, List<Cart.Line> lines, Choice choice) {
        List<ShippingOffer.Option> options = ShippingOffer.options(retailer);
        ShippingOffer.Option selected = (choice == null ? Optional.<ShippingOffer.Option>empty()
                : ShippingOffer.option(retailer, choice.mode()))
                .or(() -> ShippingOffer.option(retailer, ShippingOffer.DEFAULT_MODE))
                .orElse(options.getFirst());
        UUID pickupPointId = (choice == null || choice.mode() != selected.mode() ? Optional.<ShippingOffer.PickupPoint>empty()
                : selected.pickupPoint(choice.pickupPointId()))
                .or(() -> selected.pickupPoints().stream().findFirst())
                .map(ShippingOffer.PickupPoint::id)
                .orElse(null);
        int subtotal = lines.stream().mapToInt(l -> l.product().price()).sum();
        return new Cart.Group(retailer, lines, subtotal, options, selected, pickupPointId,
                selected.cost(subtotal), selected.remainingForFree(subtotal));
    }

    private static SkimException conflict(ErrorCode code, String message) {
        return new SkimException(code, HttpStatus.CONFLICT, message);
    }
}
