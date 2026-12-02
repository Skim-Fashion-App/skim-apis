package app.skim.api.team.internal;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class AssignmentStore {

    private final JdbcClient jdbc;

    AssignmentStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<UUID> curatorOf(UUID subscriberId) {
        return jdbc.sql("select curator_id from curator_assignment where subscriber_id = ?")
                .param(subscriberId).query(UUID.class).optional();
    }

    Map<UUID, UUID> curatorsOf(Collection<UUID> subscriberIds) {
        Map<UUID, UUID> result = new HashMap<>();
        if (subscriberIds.isEmpty()) {
            return result;
        }
        jdbc.sql("select subscriber_id, curator_id from curator_assignment where subscriber_id in (:ids)")
                .param("ids", subscriberIds)
                .query((java.sql.ResultSet rs) -> {
                    result.put(rs.getObject(1, UUID.class), rs.getObject(2, UUID.class));
                });
        return result;
    }

    List<UUID> subscribersOf(UUID curatorId) {
        return jdbc.sql("select subscriber_id from curator_assignment where curator_id = ?")
                .param(curatorId).query(UUID.class).list();
    }

    List<UUID> assignedSubscribers() {
        return jdbc.sql("select subscriber_id from curator_assignment").query(UUID.class).list();
    }

    void assign(UUID subscriberId, UUID curatorId, UUID by, Instant now) {
        jdbc.sql("""
                        insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by) values (?, ?, ?, ?)
                        on conflict (subscriber_id) do update set curator_id = excluded.curator_id,
                            assigned_at = excluded.assigned_at, assigned_by = excluded.assigned_by""")
                .params(subscriberId, curatorId, utc(now), by)
                .update();
        event(subscriberId, curatorId, by, now);
    }

    void unassign(UUID subscriberId, UUID by, Instant now) {
        if (jdbc.sql("delete from curator_assignment where subscriber_id = ?").param(subscriberId).update() > 0) {
            event(subscriberId, null, by, now);
        }
    }

    private void event(UUID subscriberId, UUID curatorId, UUID by, Instant now) {
        jdbc.sql("insert into curator_assignment_event (id, subscriber_id, curator_id, changed_at, changed_by) values (?, ?, ?, ?, ?)")
                .params(UUID.randomUUID(), subscriberId, curatorId, utc(now), by)
                .update();
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
