package app.skim.api.commerce.internal;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.Retailer;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Commandes (ADR 0024). Le paiement est fictif : payer fige le panier en commande et le vide, dans la même
 * transaction. L'abonné ne voit que ses commandes ({@code 404} sinon) ; un administrateur les voit toutes et fait
 * avancer chaque enseigne, une étape après l'autre.
 */
@Service
public class OrderService {

    public enum DeadlineState { OK, SOON, OVERDUE }

    /** En deçà, l'échéance de commande chez les enseignes est proche. */
    static final Duration DEADLINE_SOON = Duration.ofHours(12);
    private static final DateTimeFormatter NUMBER_DATE = DateTimeFormatter.ofPattern("yyMMdd").withZone(ZoneOffset.UTC);

    private final OrderStore store;
    private final CartService carts;
    private final CartStore cartStore;
    private final AccountDirectory accounts;
    private final Clock clock;

    OrderService(OrderStore store, CartService carts, CartStore cartStore, AccountDirectory accounts, Clock clock) {
        this.store = store;
        this.carts = carts;
        this.cartStore = cartStore;
        this.accounts = accounts;
        this.clock = clock;
    }

    // ───── Abonnés ─────

    @Transactional
    public Order place(SessionUser user, StyleProfile profile, Order.Address address) {
        Cart cart = carts.cart(user, profile);
        if (cart.itemCount() == 0) {
            throw conflict(ErrorCode.CART_EMPTY, "Le panier est vide.");
        }
        boolean unavailable = cart.groups().stream().flatMap(g -> g.lines().stream())
                .anyMatch(l -> l.product().variant(l.size()).map(Product.Variant::availability).orElse(Availability.UNAVAILABLE)
                        != Availability.AVAILABLE);
        if (unavailable) {
            throw conflict(ErrorCode.SIZE_UNAVAILABLE, "Une taille du panier n'est plus disponible.");
        }
        Instant now = clock.instant();
        List<Order.RetailerOrder> retailerOrders = cart.groups().stream().map(g -> new Order.RetailerOrder(
                g.retailer(),
                g.lines().stream().map(l -> new Order.Line(UUID.randomUUID(), l.product().id(), l.product().brand(),
                        l.product().name(), l.product().imageUrl(), l.product().price(), l.size())).toList(),
                g.subtotal(), g.selected().mode(),
                g.selectedPickupPointId() == null ? null : g.selected().pickupPoint(g.selectedPickupPointId()).orElseThrow(),
                g.shippingCost(), Order.Status.TO_PLACE, null, null, null, null, null)).toList();
        String number = "SK-" + NUMBER_DATE.format(now) + "-" + String.format("%05d", store.nextNumber());
        Order order = new Order(UUID.randomUUID(), number, user.id(), now, cart.itemsSubtotal(), cart.shippingTotal(),
                cart.serviceFee(), cart.total(), address, retailerOrders);
        store.insert(order);
        cartStore.clear(user.id());
        return order;
    }

    @Transactional(readOnly = true)
    public PageResult<Order> mine(SessionUser user, int page, int size) {
        return store.page(user.id(), page, size);
    }

    @Transactional(readOnly = true)
    public Order mine(SessionUser user, UUID id) {
        return store.find(id).filter(o -> o.subscriberId().equals(user.id())).orElseThrow(SkimException::notFound);
    }

    // ───── Administrateurs (rôle vérifié par la configuration de sécurité) ─────

    @Transactional(readOnly = true)
    public PageResult<Order> all(int page, int size) {
        return store.page(null, page, size);
    }

    @Transactional(readOnly = true)
    public Order get(UUID id) {
        return store.find(id).orElseThrow(SkimException::notFound);
    }

    /** Commandée chez l'enseigne : numéro de commande et prénom de l'administrateur, figé. */
    @Transactional
    public Order markPlaced(SessionUser admin, UUID orderId, Retailer retailer, String retailerOrderNumber) {
        String number = retailerOrderNumber.strip();
        if (number.isEmpty()) {
            throw SkimException.invalidField("retailerOrderNumber", "Le numéro de commande de l'enseigne est requis.");
        }
        String name = accounts.find(admin.id()).map(AccountSummary::firstName).orElseThrow();
        return advance(orderId, retailer, Order.Status.TO_PLACE, Order.Status.PLACED, number, admin.id(), name);
    }

    @Transactional
    public Order markShipped(UUID orderId, Retailer retailer) {
        return advance(orderId, retailer, Order.Status.PLACED, Order.Status.SHIPPED, null, null, null);
    }

    @Transactional
    public Order markDelivered(UUID orderId, Retailer retailer) {
        return advance(orderId, retailer, Order.Status.SHIPPED, Order.Status.DELIVERED, null, null, null);
    }

    /** {@code null} une fois toutes les enseignes commandées. */
    public DeadlineState deadlineState(Order order) {
        if (order.retailerOrders().stream().noneMatch(r -> r.status() == Order.Status.TO_PLACE)) {
            return null;
        }
        Duration left = Duration.between(clock.instant(), order.placeDeadline());
        return left.isNegative() ? DeadlineState.OVERDUE : left.compareTo(DEADLINE_SOON) < 0 ? DeadlineState.SOON : DeadlineState.OK;
    }

    /** Mise à jour conditionnée à l'étape de départ : deux clics simultanés n'avancent que d'une étape. */
    private Order advance(UUID orderId, Retailer retailer, Order.Status from, Order.Status to, String number, UUID by, String byName) {
        Order order = get(orderId);
        if (order.retailerOrders().stream().noneMatch(r -> r.retailer() == retailer)) {
            throw SkimException.notFound();
        }
        if (!store.advance(orderId, retailer, from, to, clock.instant(), number, by, byName)) {
            throw conflict(ErrorCode.INVALID_TRANSITION, "Cette action ne correspond pas à l'étape de la commande chez l'enseigne.");
        }
        return get(orderId);
    }

    private static SkimException conflict(ErrorCode code, String message) {
        return new SkimException(code, HttpStatus.CONFLICT, message);
    }
}
