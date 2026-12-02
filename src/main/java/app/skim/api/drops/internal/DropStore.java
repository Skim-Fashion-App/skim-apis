package app.skim.api.drops.internal;

import app.skim.api.drops.DropStatus;
import app.skim.api.drops.DropView;
import app.skim.api.drops.Removal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Accès aux tables du module drops, en SQL explicite (les déclencheurs de la base gardent les drops publiés). */
@Repository
class DropStore {

    private record Header(UUID id, UUID subscriberId, DropStatus status, LocalDate weekOf, String curatorName, String intro,
            long version, Instant createdAt, Instant updatedAt, Instant publishedAt) {}

    private static final String COLUMNS = "id, subscriber_id, status, week_of, curator_name, intro, version, created_at, "
            + "updated_at, published_at";

    private final JdbcClient jdbc;

    DropStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<DropView> draft(UUID subscriberId) {
        return one("select " + COLUMNS + " from curated_drop where subscriber_id = ? and status = 'DRAFT'", subscriberId);
    }

    Optional<DropView> current(UUID subscriberId) {
        return one("select " + COLUMNS + " from curated_drop where subscriber_id = ? and status = 'PUBLISHED' "
                + "order by published_at desc, id limit 1", subscriberId);
    }

    Optional<DropView> published(UUID subscriberId, UUID dropId) {
        return one("select " + COLUMNS + " from curated_drop where subscriber_id = ? and id = ? and status = 'PUBLISHED'",
                subscriberId, dropId);
    }

    long countPublished(UUID subscriberId) {
        return jdbc.sql("select count(*) from curated_drop where subscriber_id = ? and status = 'PUBLISHED'")
                .param(subscriberId).query(Long.class).single();
    }

    List<DropView> publishedPage(UUID subscriberId, int offset, int limit) {
        List<Header> headers = jdbc.sql("select " + COLUMNS + " from curated_drop where subscriber_id = ? "
                        + "and status = 'PUBLISHED' order by published_at desc, id limit ? offset ?")
                .params(subscriberId, limit, offset)
                .query(DropStore::header)
                .list();
        return withItems(headers);
    }

    List<Removal> removals(UUID subscriberId) {
        return jdbc.sql("""
                        select i.product_id, d.id, d.week_of, r.removed_at
                        from drop_item_removal r
                        join drop_item i on i.id = r.drop_item_id
                        join curated_drop d on d.id = i.drop_id
                        where d.subscriber_id = ? and d.status = 'PUBLISHED'
                        order by r.removed_at desc""")
                .param(subscriberId)
                .query((rs, n) -> new Removal(rs.getObject(1, UUID.class), rs.getObject(2, UUID.class),
                        rs.getObject(3, LocalDate.class), instant(rs, 4)))
                .list();
    }

    /** Drops publiés la semaine donnée et brouillons ouverts, pour ces abonnés. */
    Map<UUID, int[]> weekSnapshot(Collection<UUID> subscriberIds, LocalDate weekOf) {
        Map<UUID, int[]> result = new HashMap<>(); // [publiéCetteSemaine, brouillonOuvert, articlesDuBrouillon]
        if (subscriberIds.isEmpty()) {
            return result;
        }
        jdbc.sql("""
                        select d.subscriber_id,
                               bool_or(d.status = 'PUBLISHED' and d.week_of = :week),
                               bool_or(d.status = 'DRAFT'),
                               coalesce(sum(case when d.status = 'DRAFT' then
                                   (select count(*) from drop_item i where i.drop_id = d.id) end), 0)
                        from curated_drop d
                        where d.subscriber_id in (:ids)
                        group by d.subscriber_id""")
                .param("week", weekOf)
                .param("ids", subscriberIds)
                .query((ResultSet rs) -> {
                    result.put(rs.getObject(1, UUID.class),
                            new int[] {rs.getBoolean(2) ? 1 : 0, rs.getBoolean(3) ? 1 : 0, rs.getInt(4)});
                });
        return result;
    }

    UUID createDraft(UUID subscriberId, String intro, Instant now) {
        UUID id = UUID.randomUUID();
        jdbc.sql("insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at) "
                        + "values (?, ?, 'DRAFT', ?, 0, ?, ?)")
                .params(id, subscriberId, intro, utc(now), utc(now))
                .update();
        return id;
    }

    /** Met à jour le brouillon si sa version n'a pas changé ; renvoie faux sinon. */
    boolean updateDraft(UUID dropId, long expectedVersion, String intro, Instant now) {
        return jdbc.sql("update curated_drop set intro = ?, version = version + 1, updated_at = ? "
                        + "where id = ? and status = 'DRAFT' and version = ?")
                .params(intro, utc(now), dropId, expectedVersion)
                .update() == 1;
    }

    void replaceItems(UUID dropId, List<DropView.Item> items) {
        jdbc.sql("delete from drop_item where drop_id = ?").param(dropId).update();
        for (DropView.Item item : items) {
            jdbc.sql("insert into drop_item (id, drop_id, position, product_id, explanation) values (?, ?, ?, ?, ?)")
                    .params(item.id(), dropId, item.position(), item.productId(), item.explanation())
                    .update();
        }
    }

    boolean publish(UUID dropId, long expectedVersion, LocalDate weekOf, String curatorName, UUID publishedBy, Instant now) {
        return jdbc.sql("""
                        update curated_drop set status = 'PUBLISHED', week_of = ?, curator_name = ?, published_by = ?,
                               published_at = ?, updated_at = ?, version = version + 1
                        where id = ? and status = 'DRAFT' and version = ?""")
                .params(weekOf, curatorName, publishedBy, utc(now), utc(now), dropId, expectedVersion)
                .update() == 1;
    }

    void addRemoval(UUID itemId, Instant now) {
        jdbc.sql("insert into drop_item_removal (drop_item_id, removed_at) values (?, ?) on conflict do nothing")
                .params(itemId, utc(now))
                .update();
    }

    void deleteRemoval(UUID itemId) {
        jdbc.sql("delete from drop_item_removal where drop_item_id = ?").param(itemId).update();
    }

    private Optional<DropView> one(String sql, Object... params) {
        List<Header> headers = jdbc.sql(sql).params(params).query(DropStore::header).list();
        return withItems(headers).stream().findFirst();
    }

    private List<DropView> withItems(List<Header> headers) {
        if (headers.isEmpty()) {
            return List.of();
        }
        Map<UUID, List<DropView.Item>> items = new HashMap<>();
        jdbc.sql("""
                        select i.drop_id, i.id, i.position, i.product_id, i.explanation, r.removed_at
                        from drop_item i left join drop_item_removal r on r.drop_item_id = i.id
                        where i.drop_id in (:ids) order by i.position""")
                .param("ids", headers.stream().map(Header::id).toList())
                .query((ResultSet rs) -> {
                    items.computeIfAbsent(rs.getObject(1, UUID.class), k -> new ArrayList<>())
                            .add(new DropView.Item(rs.getObject(2, UUID.class), rs.getInt(3), rs.getObject(4, UUID.class),
                                    rs.getString(5), instant(rs, 6)));
                });
        return headers.stream()
                .map(h -> new DropView(h.id(), h.subscriberId(), h.status(), h.weekOf(), h.curatorName(), h.intro(),
                        h.version(), h.createdAt(), h.updatedAt(), h.publishedAt(), items.getOrDefault(h.id(), List.of())))
                .toList();
    }

    private static Header header(ResultSet rs, int n) throws SQLException {
        return new Header(rs.getObject("id", UUID.class), rs.getObject("subscriber_id", UUID.class),
                DropStatus.valueOf(rs.getString("status")), rs.getObject("week_of", LocalDate.class),
                rs.getString("curator_name"), rs.getString("intro"), rs.getLong("version"),
                instant(rs, "created_at"), instant(rs, "updated_at"), instant(rs, "published_at"));
    }

    private static Instant instant(ResultSet rs, String column) throws SQLException {
        OffsetDateTime value = rs.getObject(column, OffsetDateTime.class);
        return value == null ? null : value.toInstant();
    }

    private static Instant instant(ResultSet rs, int column) throws SQLException {
        OffsetDateTime value = rs.getObject(column, OffsetDateTime.class);
        return value == null ? null : value.toInstant();
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
