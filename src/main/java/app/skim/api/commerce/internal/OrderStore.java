package app.skim.api.commerce.internal;

import app.skim.api.catalog.Retailer;
import app.skim.api.shared.PageResult;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Tables {@code customer_order}, {@code retailer_order}, {@code order_line}. */
@Repository
class OrderStore {

    private static final String COLUMNS = "id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, "
            + "total, full_name, line1, line2, postal_code, city";

    private final JdbcClient jdbc;

    OrderStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    long nextNumber() {
        return jdbc.sql("select nextval('customer_order_number')").query(Long.class).single();
    }

    void insert(Order order) {
        Order.Address a = order.address();
        jdbc.sql("insert into customer_order (" + COLUMNS + ") values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
                .params(order.id(), order.number(), order.subscriberId(), utc(order.createdAt()), order.itemsSubtotal(),
                        order.shippingTotal(), order.serviceFee(), order.total(), a.fullName(), a.line1(), a.line2(),
                        a.postalCode(), a.city())
                .update();
        for (Order.RetailerOrder r : order.retailerOrders()) {
            ShippingOffer.PickupPoint point = r.pickupPoint();
            jdbc.sql("""
                            insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id,
                                pickup_point_name, pickup_point_address, shipping_cost, status)
                            values (?, ?, ?, ?, ?, ?, ?, ?, ?)""")
                    .params(order.id(), r.retailer().name(), r.subtotal(), r.shippingMode().name(),
                            point == null ? null : point.id(), point == null ? null : point.name(),
                            point == null ? null : point.address(), r.shippingCost(), r.status().name())
                    .update();
            for (int i = 0; i < r.lines().size(); i++) {
                Order.Line l = r.lines().get(i);
                jdbc.sql("""
                                insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
                                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)""")
                        .params(l.id(), order.id(), r.retailer().name(), i + 1, l.productId(), l.brand(), l.name(),
                                l.imageUrl(), l.price(), l.size())
                        .update();
            }
        }
    }

    Optional<Order> find(UUID id) {
        return jdbc.sql("select " + COLUMNS + " from customer_order where id = ?").param(id)
                .query(OrderStore::map).optional()
                .map(o -> withChildren(List.of(o)).getFirst());
    }

    /** Commandes d'un abonné ({@code subscriberId} non nul) ou de tous, les plus récentes d'abord. */
    PageResult<Order> page(UUID subscriberId, int page, int size) {
        String where = subscriberId == null ? "" : " where subscriber_id = :subscriber";
        JdbcClient.StatementSpec count = jdbc.sql("select count(*) from customer_order" + where);
        JdbcClient.StatementSpec select = jdbc.sql("select " + COLUMNS + " from customer_order" + where
                + " order by created_at desc, id limit :size offset :offset");
        if (subscriberId != null) {
            count = count.param("subscriber", subscriberId);
            select = select.param("subscriber", subscriberId);
        }
        long total = count.query(Long.class).single();
        List<Order> items = select.param("size", size).param("offset", (long) page * size).query(OrderStore::map).list();
        return new PageResult<>(withChildren(items), total, page, size);
    }

    /** Passe l'enseigne de l'étape {@code from} à {@code to} ; faux si elle n'y est pas (ou plus). */
    boolean advance(UUID orderId, Retailer retailer, Order.Status from, Order.Status to, Instant now,
            String retailerOrderNumber, UUID placedBy, String placedByName) {
        String set = switch (to) {
            case PLACED -> "placed_at = :now, retailer_order_number = :number, placed_by = :by, placed_by_name = :byName";
            case SHIPPED -> "shipped_at = :now";
            case DELIVERED -> "delivered_at = :now";
            case TO_PLACE -> throw new IllegalArgumentException("Aucune étape ne ramène à TO_PLACE.");
        };
        return jdbc.sql("update retailer_order set status = :to, " + set
                        + " where order_id = :order and retailer = :retailer and status = :from")
                .param("to", to.name()).param("now", utc(now)).param("number", retailerOrderNumber)
                .param("by", placedBy).param("byName", placedByName)
                .param("order", orderId).param("retailer", retailer.name()).param("from", from.name())
                .update() == 1;
    }

    private List<Order> withChildren(List<Order> orders) {
        if (orders.isEmpty()) {
            return orders;
        }
        List<UUID> ids = orders.stream().map(Order::id).toList();
        Map<String, List<Order.Line>> lines = new HashMap<>();
        jdbc.sql("select * from order_line where order_id in (:ids) order by position").param("ids", ids)
                .query(rs -> {
                    lines.computeIfAbsent(key(rs), k -> new ArrayList<>()).add(new Order.Line(rs.getObject("id", UUID.class),
                            rs.getObject("product_id", UUID.class), rs.getString("brand"), rs.getString("name"),
                            rs.getString("image_url"), rs.getInt("price"), rs.getString("size")));
                });
        Map<UUID, List<Order.RetailerOrder>> retailers = new HashMap<>();
        jdbc.sql("select * from retailer_order where order_id in (:ids)").param("ids", ids)
                .query(rs -> {
                    UUID pointId = rs.getObject("pickup_point_id", UUID.class);
                    retailers.computeIfAbsent(rs.getObject("order_id", UUID.class), k -> new ArrayList<>()).add(
                            new Order.RetailerOrder(Retailer.valueOf(rs.getString("retailer")), lines.getOrDefault(key(rs), List.of()),
                                    rs.getInt("subtotal"), ShippingOffer.Mode.valueOf(rs.getString("shipping_mode")),
                                    pointId == null ? null : new ShippingOffer.PickupPoint(pointId, rs.getString("pickup_point_name"),
                                            rs.getString("pickup_point_address")),
                                    rs.getInt("shipping_cost"), Order.Status.valueOf(rs.getString("status")),
                                    rs.getString("retailer_order_number"), instant(rs, "placed_at"), rs.getString("placed_by_name"),
                                    instant(rs, "shipped_at"), instant(rs, "delivered_at")));
                });
        // Ordre des enseignes : celui de l'énumération, comme dans le panier.
        return orders.stream().map(o -> new Order(o.id(), o.number(), o.subscriberId(), o.createdAt(), o.itemsSubtotal(),
                o.shippingTotal(), o.serviceFee(), o.total(), o.address(),
                retailers.getOrDefault(o.id(), List.of()).stream()
                        .sorted(Comparator.comparing(Order.RetailerOrder::retailer)).toList()))
                .toList();
    }

    private static String key(ResultSet rs) throws SQLException {
        return rs.getObject("order_id", UUID.class) + "/" + rs.getString("retailer");
    }

    private static Order map(ResultSet rs, int row) throws SQLException {
        return new Order(rs.getObject("id", UUID.class), rs.getString("number"), rs.getObject("subscriber_id", UUID.class),
                instant(rs, "created_at"), rs.getInt("items_subtotal"), rs.getInt("shipping_total"), rs.getInt("service_fee"),
                rs.getInt("total"), new Order.Address(rs.getString("full_name"), rs.getString("line1"), rs.getString("line2"),
                        rs.getString("postal_code"), rs.getString("city")),
                List.of());
    }

    private static Instant instant(ResultSet rs, String column) throws SQLException {
        Timestamp value = rs.getTimestamp(column);
        return value == null ? null : value.toInstant();
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
