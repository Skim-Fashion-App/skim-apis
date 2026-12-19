package app.skim.api.commerce.internal;

import app.skim.api.catalog.Retailer;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Tables {@code cart_*}. */
@Repository
class CartStore {

    record StoredLine(UUID id, UUID productId, String size, String source) {}

    record Choice(ShippingOffer.Mode mode, UUID pickupPointId) {}

    private final JdbcClient jdbc;

    CartStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    /** Sérialise les écritures sur le panier d'un abonné jusqu'à la fin de la transaction (limite de lignes). */
    void lock(UUID subscriberId) {
        jdbc.sql("select pg_advisory_xact_lock(hashtextextended(?, 0))").param("cart:" + subscriberId).query().singleRow();
    }

    List<StoredLine> lines(UUID subscriberId) {
        return jdbc.sql("select id, product_id, size, source from cart_line where subscriber_id = ? order by added_at, id")
                .param(subscriberId)
                .query((rs, n) -> new StoredLine(rs.getObject("id", UUID.class), rs.getObject("product_id", UUID.class),
                        rs.getString("size"), rs.getString("source")))
                .list();
    }

    void addLine(UUID subscriberId, UUID productId, String size, String source, Instant now) {
        jdbc.sql("insert into cart_line (id, subscriber_id, product_id, size, source, added_at) values (?, ?, ?, ?, ?, ?)")
                .params(UUID.randomUUID(), subscriberId, productId, size, source, OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                .update();
    }

    boolean removeLine(UUID subscriberId, UUID lineId) {
        return jdbc.sql("delete from cart_line where id = ? and subscriber_id = ?").params(lineId, subscriberId).update() == 1;
    }

    void removeLines(UUID subscriberId, Collection<UUID> lineIds) {
        lineIds.forEach(id -> removeLine(subscriberId, id));
    }

    Map<Retailer, Choice> choices(UUID subscriberId) {
        return jdbc.sql("select retailer, mode, pickup_point_id from cart_shipping_choice where subscriber_id = ?")
                .param(subscriberId)
                .query((rs, n) -> Map.entry(Retailer.valueOf(rs.getString("retailer")),
                        new Choice(ShippingOffer.Mode.valueOf(rs.getString("mode")), rs.getObject("pickup_point_id", UUID.class))))
                .list().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    void saveChoice(UUID subscriberId, Retailer retailer, Choice choice) {
        jdbc.sql("""
                        insert into cart_shipping_choice (subscriber_id, retailer, mode, pickup_point_id) values (?, ?, ?, ?)
                        on conflict (subscriber_id, retailer) do update set mode = excluded.mode, pickup_point_id = excluded.pickup_point_id""")
                .params(subscriberId, retailer.name(), choice.mode().name(), choice.pickupPointId())
                .update();
    }

    void removeChoice(UUID subscriberId, Retailer retailer) {
        jdbc.sql("delete from cart_shipping_choice where subscriber_id = ? and retailer = ?")
                .params(subscriberId, retailer.name()).update();
    }

    /** Vide le panier (lignes et choix de livraison), une fois commandé. */
    void clear(UUID subscriberId) {
        jdbc.sql("delete from cart_line where subscriber_id = ?").param(subscriberId).update();
        jdbc.sql("delete from cart_shipping_choice where subscriber_id = ?").param(subscriberId).update();
    }
}
