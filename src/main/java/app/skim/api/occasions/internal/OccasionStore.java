package app.skim.api.occasions.internal;

import app.skim.api.shared.PageResult;
import app.skim.api.shared.StoredImage;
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

/** Tables {@code occasion_*}. Le contenu d'une photo n'est lu que pour être servi. */
@Repository
class OccasionStore {

    private static final String COLUMNS = "id, subscriber_id, type, occasion_date, budget, description, created_at, "
            + "answer_message, curator_name, answered_at";

    /** En attente d'abord (occasion la plus proche en tête), puis répondues (réponse la plus récente en tête). */
    private static final String STAFF_ORDER = " order by answered_at is not null, "
            + "case when answered_at is null then occasion_date end, answered_at desc, id";

    private final JdbcClient jdbc;

    OccasionStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    /** État d'une demande au moment d'y ajouter une photo, ligne verrouillée jusqu'à la fin de la transaction. */
    record PhotoSlot(UUID subscriberId, boolean answered, int photoCount) {}

    void create(UUID id, UUID subscriberId, String type, LocalDate date, int budget, String description, Instant now) {
        jdbc.sql("""
                        insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at)
                        values (?, ?, ?, ?, ?, ?, ?)""")
                .params(id, subscriberId, type, date, budget, description, utc(now))
                .update();
    }

    Optional<Occasion> find(UUID id) {
        return jdbc.sql("select " + COLUMNS + " from occasion_request where id = ?")
                .param(id).query(OccasionStore::map).optional()
                .map(o -> withChildren(List.of(o)).getFirst());
    }

    PageResult<Occasion> pageOfSubscriber(UUID subscriberId, int page, int size) {
        long total = jdbc.sql("select count(*) from occasion_request where subscriber_id = ?")
                .param(subscriberId).query(Long.class).single();
        List<Occasion> items = jdbc.sql("select " + COLUMNS
                        + " from occasion_request where subscriber_id = ? order by created_at desc, id limit ? offset ?")
                .params(subscriberId, size, (long) page * size).query(OccasionStore::map).list();
        return new PageResult<>(withChildren(items), total, page, size);
    }

    /** Demandes des abonnés donnés ; {@code answered} nul : toutes. */
    PageResult<Occasion> pageOfSubscribers(Collection<UUID> subscriberIds, Boolean answered, int page, int size) {
        if (subscriberIds.isEmpty()) {
            return new PageResult<>(List.of(), 0, page, size);
        }
        String where = " where subscriber_id in (:ids)"
                + (answered == null ? "" : answered ? " and answered_at is not null" : " and answered_at is null");
        long total = jdbc.sql("select count(*) from occasion_request" + where)
                .param("ids", subscriberIds).query(Long.class).single();
        List<Occasion> items = jdbc.sql("select " + COLUMNS + " from occasion_request" + where + STAFF_ORDER
                        + " limit :size offset :offset")
                .param("ids", subscriberIds).param("size", size).param("offset", (long) page * size)
                .query(OccasionStore::map).list();
        return new PageResult<>(withChildren(items), total, page, size);
    }

    Optional<PhotoSlot> lockForPhoto(UUID id) {
        return jdbc.sql("""
                        select subscriber_id, answered_at is not null as answered,
                               (select count(*) from occasion_photo p where p.occasion_id = r.id) as photo_count
                        from occasion_request r where id = ? for update""")
                .param(id)
                .query((rs, row) -> new PhotoSlot(rs.getObject("subscriber_id", UUID.class), rs.getBoolean("answered"),
                        rs.getInt("photo_count")))
                .optional();
    }

    void addPhoto(UUID occasionId, UUID photoId, int position, StoredImage image, Instant now) {
        jdbc.sql("""
                        insert into occasion_photo (id, occasion_id, position, content, content_type, created_at)
                        values (?, ?, ?, ?, ?, ?)""")
                .params(photoId, occasionId, position, image.content(), image.contentType(), utc(now))
                .update();
    }

    Optional<StoredImage> photo(UUID occasionId, UUID photoId) {
        return jdbc.sql("select content, content_type from occasion_photo where id = ? and occasion_id = ?")
                .params(photoId, occasionId)
                .query((rs, row) -> new StoredImage(rs.getBytes("content"), rs.getString("content_type")))
                .optional();
    }

    /** Faux si la demande a déjà une réponse (deux réponses simultanées : la seconde échoue). */
    boolean answer(UUID id, String message, UUID by, String curatorName, List<Occasion.Option> options, Instant now) {
        int updated = jdbc.sql("""
                        update occasion_request set answer_message = ?, answered_by = ?, curator_name = ?, answered_at = ?
                        where id = ? and answered_at is null""")
                .params(message, by, curatorName, utc(now), id)
                .update();
        if (updated == 0) {
            return false;
        }
        for (int o = 0; o < options.size(); o++) {
            Occasion.Option option = options.get(o);
            jdbc.sql("insert into occasion_option (occasion_id, position, title) values (?, ?, ?)")
                    .params(id, o + 1, option.title()).update();
            for (int p = 0; p < option.productIds().size(); p++) {
                jdbc.sql("""
                                insert into occasion_option_product (occasion_id, option_position, position, product_id)
                                values (?, ?, ?, ?)""")
                        .params(id, o + 1, p + 1, option.productIds().get(p)).update();
            }
        }
        return true;
    }

    /** Photos et options des demandes, lues en deux requêtes pour toute la page. */
    private List<Occasion> withChildren(List<Occasion> occasions) {
        if (occasions.isEmpty()) {
            return occasions;
        }
        List<UUID> ids = occasions.stream().map(Occasion::id).toList();
        Map<UUID, List<UUID>> photos = new HashMap<>();
        jdbc.sql("select occasion_id, id from occasion_photo where occasion_id in (:ids) order by position")
                .param("ids", ids)
                .query((rs, row) -> photos.computeIfAbsent(rs.getObject("occasion_id", UUID.class), k -> new ArrayList<>())
                        .add(rs.getObject("id", UUID.class)))
                .list();
        // Lignes triées par demande, option puis article : une option commence à chaque changement de position.
        Map<UUID, List<Occasion.Option>> options = new HashMap<>();
        jdbc.sql("""
                        select o.occasion_id, o.position, o.title, p.product_id
                        from occasion_option o
                        left join occasion_option_product p on p.occasion_id = o.occasion_id and p.option_position = o.position
                        where o.occasion_id in (:ids) order by o.occasion_id, o.position, p.position""")
                .param("ids", ids)
                .query((rs, row) -> new OptionRow(rs.getObject("occasion_id", UUID.class), rs.getInt("position"),
                        rs.getString("title"), rs.getObject("product_id", UUID.class)))
                .list()
                .forEach(r -> {
                    List<Occasion.Option> list = options.computeIfAbsent(r.occasionId(), k -> new ArrayList<>());
                    if (list.size() < r.position()) {
                        list.add(new Occasion.Option(r.title(), new ArrayList<>()));
                    }
                    if (r.productId() != null) {
                        list.getLast().productIds().add(r.productId());
                    }
                });
        return occasions.stream().map(o -> new Occasion(o.id(), o.subscriberId(), o.type(), o.date(), o.budget(), o.description(),
                        List.copyOf(photos.getOrDefault(o.id(), List.of())), o.createdAt(),
                        o.answer() == null ? null : new Occasion.Answer(o.answer().message(), o.answer().curatorName(),
                                o.answer().answeredAt(), List.copyOf(options.getOrDefault(o.id(), List.of())))))
                .toList();
    }

    private record OptionRow(UUID occasionId, int position, String title, UUID productId) {}

    private static Occasion map(ResultSet rs, int row) throws SQLException {
        OffsetDateTime answeredAt = rs.getObject("answered_at", OffsetDateTime.class);
        return new Occasion(
                rs.getObject("id", UUID.class),
                rs.getObject("subscriber_id", UUID.class),
                rs.getString("type"),
                rs.getObject("occasion_date", LocalDate.class),
                rs.getInt("budget"),
                rs.getString("description"),
                List.of(),
                rs.getObject("created_at", OffsetDateTime.class).toInstant(),
                answeredAt == null ? null
                        : new Occasion.Answer(rs.getString("answer_message"), rs.getString("curator_name"), answeredAt.toInstant(), List.of()));
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
