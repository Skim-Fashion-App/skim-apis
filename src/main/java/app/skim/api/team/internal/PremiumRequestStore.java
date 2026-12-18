package app.skim.api.team.internal;

import app.skim.api.shared.PageResult;
import app.skim.api.team.internal.PremiumRequest.Status;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Demandes de Premium (ADR 0019). */
@Repository
class PremiumRequestStore {

    private static final String COLUMNS = "id, subscriber_id, status, requested_at, decided_at";

    private final JdbcClient jdbc;

    PremiumRequestStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<PremiumRequest> find(UUID id) {
        return jdbc.sql("select " + COLUMNS + " from premium_request where id = ?")
                .param(id).query(PremiumRequestStore::map).optional();
    }

    Optional<PremiumRequest> latestOf(UUID subscriberId) {
        return jdbc.sql("select " + COLUMNS + " from premium_request where subscriber_id = ? order by requested_at desc limit 1")
                .param(subscriberId).query(PremiumRequestStore::map).optional();
    }

    /** Demande en attente de l'abonné, créée si elle n'existe pas (l'index unique partiel tranche les envois simultanés). */
    PremiumRequest pendingOf(UUID subscriberId, Instant now) {
        jdbc.sql("""
                        insert into premium_request (id, subscriber_id, status, requested_at) values (?, ?, 'PENDING', ?)
                        on conflict (subscriber_id) where status = 'PENDING' do nothing""")
                .params(UUID.randomUUID(), subscriberId, utc(now))
                .update();
        return jdbc.sql("select " + COLUMNS + " from premium_request where subscriber_id = ? and status = 'PENDING'")
                .param(subscriberId).query(PremiumRequestStore::map).single();
    }

    PageResult<PremiumRequest> pending(int page, int size) {
        long total = jdbc.sql("select count(*) from premium_request where status = 'PENDING'").query(Long.class).single();
        List<PremiumRequest> items = jdbc.sql("select " + COLUMNS
                        + " from premium_request where status = 'PENDING' order by requested_at, id limit ? offset ?")
                .params(size, (long) page * size).query(PremiumRequestStore::map).list();
        return new PageResult<>(items, total, page, size);
    }

    /** Clôt la demande en attente de l'abonné, s'il en a une. */
    void decidePendingOf(UUID subscriberId, Status decision, UUID by, Instant now) {
        jdbc.sql("update premium_request set status = ?, decided_at = ?, decided_by = ? where subscriber_id = ? and status = 'PENDING'")
                .params(decision.name(), utc(now), by, subscriberId)
                .update();
    }

    private static PremiumRequest map(ResultSet rs, int row) throws SQLException {
        OffsetDateTime decidedAt = rs.getObject("decided_at", OffsetDateTime.class);
        return new PremiumRequest(rs.getObject("id", UUID.class), rs.getObject("subscriber_id", UUID.class),
                Status.valueOf(rs.getString("status")), rs.getObject("requested_at", OffsetDateTime.class).toInstant(),
                decidedAt == null ? null : decidedAt.toInstant());
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
