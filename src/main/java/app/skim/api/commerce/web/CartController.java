package app.skim.api.commerce.web;

import app.skim.api.catalog.ProductViews;
import app.skim.api.commerce.internal.Cart;
import app.skim.api.commerce.internal.CartService;
import app.skim.api.commerce.internal.ShippingOffer;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.contract.api.CartApi;
import app.skim.contract.model.CartGroup;
import app.skim.contract.model.CartLine;
import app.skim.contract.model.CartLineInput;
import app.skim.contract.model.CartLineSource;
import app.skim.contract.model.PickupPoint;
import app.skim.contract.model.Retailer;
import app.skim.contract.model.ShippingChoiceInput;
import app.skim.contract.model.ShippingMode;
import app.skim.contract.model.ShippingOption;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Panier de l'abonné connecté (tag {@code Cart}, ADR 0023). */
@RestController
class CartController implements CartApi {

    private final CartService carts;
    private final ProductViews views;
    private final ProfileQueries profiles;
    private final CurrentUserProvider currentUser;

    CartController(CartService carts, ProductViews views, ProfileQueries profiles, CurrentUserProvider currentUser) {
        this.carts = carts;
        this.views = views;
        this.profiles = profiles;
        this.currentUser = currentUser;
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Cart> getCart() {
        SessionUser user = currentUser.require();
        StyleProfile profile = profiles.styleProfile(user.id());
        return ResponseEntity.ok(toContract(carts.cart(user, profile), profile));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Cart> addCartLine(CartLineInput input) {
        SessionUser user = currentUser.require();
        StyleProfile profile = profiles.styleProfile(user.id());
        Cart cart = carts.add(user, profile, input.getProductId(), input.getSize(), input.getSource().getValue());
        return ResponseEntity.status(HttpStatus.CREATED).body(toContract(cart, profile));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Cart> removeCartLine(UUID lineId) {
        SessionUser user = currentUser.require();
        StyleProfile profile = profiles.styleProfile(user.id());
        return ResponseEntity.ok(toContract(carts.remove(user, profile, lineId), profile));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Cart> selectCartShipping(Retailer retailer, ShippingChoiceInput input) {
        SessionUser user = currentUser.require();
        StyleProfile profile = profiles.styleProfile(user.id());
        Cart cart = carts.selectShipping(user, profile, app.skim.api.catalog.Retailer.valueOf(retailer.getValue()),
                ShippingOffer.Mode.valueOf(input.getMode().getValue()), input.getPickupPointId());
        return ResponseEntity.ok(toContract(cart, profile));
    }

    private app.skim.contract.model.Cart toContract(Cart cart, StyleProfile profile) {
        app.skim.contract.model.Cart dto = new app.skim.contract.model.Cart();
        dto.setGroups(cart.groups().stream().map(g -> group(g, profile)).toList());
        dto.setItemCount(cart.itemCount());
        dto.setMaxItems(cart.maxItems());
        dto.setItemsSubtotal(cart.itemsSubtotal());
        dto.setShippingTotal(cart.shippingTotal());
        dto.setServiceFee(cart.serviceFee());
        dto.setServiceFeeWaived(cart.serviceFeeWaived());
        dto.setTotal(cart.total());
        return dto;
    }

    private CartGroup group(Cart.Group group, StyleProfile profile) {
        CartGroup dto = new CartGroup();
        dto.setRetailer(Retailer.fromValue(group.retailer().name()));
        dto.setLines(group.lines().stream().map(l -> {
            CartLine line = new CartLine();
            line.setId(l.id());
            line.setProduct(views.toContract(l.product(), profile));
            line.setSize(l.size());
            line.setSource(CartLineSource.fromValue(l.source()));
            return line;
        }).toList());
        dto.setSubtotal(group.subtotal());
        dto.setOptions(group.options().stream().map(CartController::option).toList());
        dto.setSelectedMode(ShippingMode.fromValue(group.selected().mode().name()));
        dto.setSelectedPickupPointId(group.selectedPickupPointId());
        dto.setShippingCost(group.shippingCost());
        dto.setRemainingForFreeShipping(group.remainingForFreeShipping());
        return dto;
    }

    private static ShippingOption option(ShippingOffer.Option option) {
        ShippingOption dto = new ShippingOption();
        dto.setMode(ShippingMode.fromValue(option.mode().name()));
        dto.setPrice(option.price());
        dto.setFreeAbove(option.freeAbove());
        dto.setPickupPoints(option.pickupPoints().stream()
                .map(p -> new PickupPoint(p.id(), p.name(), p.address()))
                .toList());
        return dto;
    }
}
