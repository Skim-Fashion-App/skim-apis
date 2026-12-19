package app.skim.api.commerce.web;

import app.skim.api.commerce.internal.Order;
import app.skim.api.commerce.internal.OrderService;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.shared.PageResult;
import app.skim.contract.api.OrdersApi;
import app.skim.contract.model.DeadlineState;
import app.skim.contract.model.OrderCustomer;
import app.skim.contract.model.OrderForAdmin;
import app.skim.contract.model.OrderForAdminPage;
import app.skim.contract.model.OrderGroup;
import app.skim.contract.model.OrderInput;
import app.skim.contract.model.OrderLine;
import app.skim.contract.model.OrderPage;
import app.skim.contract.model.OrderPickupPoint;
import app.skim.contract.model.OrderStatus;
import app.skim.contract.model.Plan;
import app.skim.contract.model.Retailer;
import app.skim.contract.model.RetailerOrderForAdmin;
import app.skim.contract.model.RetailerOrderPlacementInput;
import app.skim.contract.model.RetailerOrderStatus;
import app.skim.contract.model.ShippingAddress;
import app.skim.contract.model.ShippingMode;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Commandes (tag {@code Orders}, ADR 0024) : paiement fictif par l'abonné, suivi par enseigne par un administrateur. */
@RestController
class OrdersController implements OrdersApi {

    /** Avancement vu par l'abonné, d'après l'enseigne la moins avancée. */
    private static final Map<Order.Status, OrderStatus> SUBSCRIBER_STATUS = Map.of(
            Order.Status.TO_PLACE, OrderStatus.PAID,
            Order.Status.PLACED, OrderStatus.PLACED_WITH_RETAILERS,
            Order.Status.SHIPPED, OrderStatus.SHIPPED,
            Order.Status.DELIVERED, OrderStatus.DELIVERED);

    private final OrderService orders;
    private final ProfileQueries profiles;
    private final AccountDirectory accounts;
    private final CurrentUserProvider currentUser;

    OrdersController(OrderService orders, ProfileQueries profiles, AccountDirectory accounts, CurrentUserProvider currentUser) {
        this.orders = orders;
        this.profiles = profiles;
        this.accounts = accounts;
        this.currentUser = currentUser;
    }

    // ───── Abonnés ─────

    @Override
    public ResponseEntity<OrderPage> listOrders(Integer page, Integer size) {
        PageResult<app.skim.contract.model.Order> result = orders.mine(currentUser.require(), page, size).map(OrdersController::forSubscriber);
        return ResponseEntity.ok(new OrderPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Order> placeOrder(OrderInput input) {
        SessionUser user = currentUser.require();
        ShippingAddress a = input.getAddress();
        String line2 = a.getLine2() == null || a.getLine2().isBlank() ? null : a.getLine2().strip();
        Order order = orders.place(user, profiles.styleProfile(user.id()),
                new Order.Address(a.getFullName().strip(), a.getLine1().strip(), line2, a.getPostalCode(), a.getCity().strip()));
        return ResponseEntity.status(HttpStatus.CREATED).body(forSubscriber(order));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Order> getOrder(UUID orderId) {
        return ResponseEntity.ok(forSubscriber(orders.mine(currentUser.require(), orderId)));
    }

    // ───── Administrateurs ─────

    @Override
    public ResponseEntity<OrderForAdminPage> listOrdersForAdmin(Integer page, Integer size) {
        PageResult<Order> result = orders.all(page, size);
        Map<UUID, AccountSummary> customers = accounts.findAll(result.items().stream().map(Order::subscriberId).toList());
        List<OrderForAdmin> items = result.items().stream().map(o -> forAdmin(o, customers.get(o.subscriberId()))).toList();
        return ResponseEntity.ok(new OrderForAdminPage(result.total(), result.page(), result.size(), items));
    }

    @Override
    public ResponseEntity<OrderForAdmin> getOrderForAdmin(UUID orderId) {
        return ResponseEntity.ok(forAdmin(orders.get(orderId)));
    }

    @Override
    public ResponseEntity<OrderForAdmin> placeRetailerOrder(UUID orderId, Retailer retailer, RetailerOrderPlacementInput input) {
        return ResponseEntity.ok(forAdmin(orders.markPlaced(currentUser.require(), orderId, retailer(retailer), input.getRetailerOrderNumber())));
    }

    @Override
    public ResponseEntity<OrderForAdmin> shipRetailerOrder(UUID orderId, Retailer retailer) {
        return ResponseEntity.ok(forAdmin(orders.markShipped(orderId, retailer(retailer))));
    }

    @Override
    public ResponseEntity<OrderForAdmin> deliverRetailerOrder(UUID orderId, Retailer retailer) {
        return ResponseEntity.ok(forAdmin(orders.markDelivered(orderId, retailer(retailer))));
    }

    // ───── Vues ─────

    private static app.skim.contract.model.Order forSubscriber(Order order) {
        app.skim.contract.model.Order dto = new app.skim.contract.model.Order();
        dto.setId(order.id());
        dto.setNumber(order.number());
        dto.setCreatedAt(utc(order.createdAt()));
        dto.setStatus(SUBSCRIBER_STATUS.get(order.status()));
        dto.setGroups(order.retailerOrders().stream().map(r -> {
            OrderGroup group = new OrderGroup();
            group.setRetailer(Retailer.fromValue(r.retailer().name()));
            group.setLines(lines(r));
            group.setSubtotal(r.subtotal());
            group.setShippingMode(ShippingMode.fromValue(r.shippingMode().name()));
            group.setPickupPoint(pickupPoint(r));
            group.setShippingCost(r.shippingCost());
            group.setStatus(RetailerOrderStatus.fromValue(r.status().name()));
            return group;
        }).toList());
        dto.setItemsSubtotal(order.itemsSubtotal());
        dto.setShippingTotal(order.shippingTotal());
        dto.setServiceFee(order.serviceFee());
        dto.setTotal(order.total());
        dto.setAddress(address(order.address()));
        return dto;
    }

    private OrderForAdmin forAdmin(Order order) {
        return forAdmin(order, accounts.find(order.subscriberId()).orElseThrow());
    }

    private OrderForAdmin forAdmin(Order order, AccountSummary customer) {
        OrderForAdmin dto = new OrderForAdmin();
        dto.setId(order.id());
        dto.setNumber(order.number());
        dto.setCustomer(new OrderCustomer(customer.id(), customer.firstName(), Plan.fromValue(customer.plan().name())));
        dto.setCreatedAt(utc(order.createdAt()));
        dto.setPlaceDeadline(utc(order.placeDeadline()));
        OrderService.DeadlineState deadline = orders.deadlineState(order);
        dto.setDeadlineState(deadline == null ? null : DeadlineState.fromValue(deadline.name()));
        dto.setStatus(RetailerOrderStatus.fromValue(order.status().name()));
        dto.setRetailerOrders(order.retailerOrders().stream().map(r -> {
            RetailerOrderForAdmin ro = new RetailerOrderForAdmin();
            ro.setRetailer(Retailer.fromValue(r.retailer().name()));
            ro.setLines(lines(r));
            ro.setSubtotal(r.subtotal());
            ro.setShippingMode(ShippingMode.fromValue(r.shippingMode().name()));
            ro.setPickupPoint(pickupPoint(r));
            ro.setShippingCost(r.shippingCost());
            ro.setStatus(RetailerOrderStatus.fromValue(r.status().name()));
            ro.setRetailerOrderNumber(r.retailerOrderNumber());
            ro.setPlacedAt(utc(r.placedAt()));
            ro.setPlacedBy(r.placedBy());
            ro.setShippedAt(utc(r.shippedAt()));
            ro.setDeliveredAt(utc(r.deliveredAt()));
            return ro;
        }).toList());
        dto.setItemsSubtotal(order.itemsSubtotal());
        dto.setShippingTotal(order.shippingTotal());
        dto.setServiceFee(order.serviceFee());
        dto.setTotal(order.total());
        dto.setAddress(address(order.address()));
        return dto;
    }

    private static List<OrderLine> lines(Order.RetailerOrder r) {
        return r.lines().stream()
                .map(l -> new OrderLine(l.id(), l.productId(), l.brand(), l.name(), l.imageUrl(), l.price(), l.size()))
                .toList();
    }

    private static OrderPickupPoint pickupPoint(Order.RetailerOrder r) {
        return r.pickupPoint() == null ? null
                : new OrderPickupPoint(r.pickupPoint().id(), r.pickupPoint().name(), r.pickupPoint().address());
    }

    private static ShippingAddress address(Order.Address a) {
        ShippingAddress dto = new ShippingAddress(a.fullName(), a.line1(), a.postalCode(), a.city());
        dto.setLine2(a.line2());
        return dto;
    }

    private static app.skim.api.catalog.Retailer retailer(Retailer retailer) {
        return app.skim.api.catalog.Retailer.valueOf(retailer.getValue());
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }
}
