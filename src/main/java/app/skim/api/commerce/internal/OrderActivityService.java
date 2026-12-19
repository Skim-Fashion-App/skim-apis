package app.skim.api.commerce.internal;

import app.skim.api.commerce.OrderActivity;
import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Agrégats des commandes pour le tableau de bord (ADR 0026), avec les règles d'échéance d'{@link OrderService}. */
@Service
class OrderActivityService implements OrderActivity {

    private final JdbcClient jdbc;
    private final Clock clock;

    OrderActivityService(JdbcClient jdbc, Clock clock) {
        this.jdbc = jdbc;
        this.clock = clock;
    }

    @Override
    @Transactional(readOnly = true)
    public Summary summary(Instant serviceFeesSince) {
        Instant now = clock.instant();
        // Échéance = paiement + 48 h : en retard si payée avant now − 48 h ; bientôt si moins de 12 h restent.
        Instant lateBefore = now.minus(Order.PLACE_DELAY);
        Instant soonBefore = lateBefore.plus(OrderService.DEADLINE_SOON);
        List<Deadline> deadlines = jdbc.sql("""
                select o.id, o.number, o.created_at from customer_order o
                where o.created_at < :soonBefore
                  and exists (select 1 from retailer_order r where r.order_id = o.id and r.status = 'TO_PLACE')
                order by o.created_at, o.id
                """)
                .param("soonBefore", utc(soonBefore))
                .query((rs, n) -> {
                    Instant deadline = rs.getObject("created_at", OffsetDateTime.class).toInstant().plus(Order.PLACE_DELAY);
                    return new Deadline(rs.getObject("id", UUID.class), rs.getString("number"), deadline, deadline.isBefore(now));
                })
                .list();
        return jdbc.sql("""
                select count(*) as total,
                       count(*) filter (where to_place) as to_place,
                       count(*) filter (where to_place and created_at < :lateBefore) as late,
                       coalesce(sum(service_fee) filter (where created_at >= :since), 0) as service_fees,
                       coalesce(sum(items_subtotal + shipping_total), 0) as volume,
                       coalesce(round(avg(items_subtotal)), 0) as average_basket
                from (select o.*, exists (select 1 from retailer_order r where r.order_id = o.id and r.status = 'TO_PLACE') as to_place
                      from customer_order o) o
                """)
                .param("lateBefore", utc(lateBefore))
                .param("since", utc(serviceFeesSince))
                .query((rs, n) -> new Summary(rs.getInt("total"), rs.getInt("to_place"), rs.getInt("late"),
                        rs.getInt("service_fees"), rs.getInt("volume"), rs.getInt("average_basket"), deadlines))
                .single();
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
