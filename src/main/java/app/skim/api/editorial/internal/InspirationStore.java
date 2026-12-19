package app.skim.api.editorial.internal;

import app.skim.api.shared.PageResult;
import app.skim.api.shared.StoredImage;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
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

/** Tables {@code inspiration} et {@code inspiration_product}. L'image n'est lue que pour être servie. */
@Repository
class InspirationStore {

    private static final String COLUMNS =
            "id, title, excerpt, body, status, image_type, image_updated_at, updated_at, published_at";

    private final JdbcClient jdbc;

    InspirationStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<Inspiration> find(UUID id, boolean publishedOnly) {
        return jdbc.sql("select " + COLUMNS + " from inspiration where id = ?" + (publishedOnly ? " and status = 'PUBLISHED'" : ""))
                .param(id).query(InspirationStore::map).optional()
                .map(i -> i.withProducts(productsOf(List.of(i.id())).getOrDefault(i.id(), List.of())));
    }

    /** Publiées (les plus récentes d'abord), ou toutes (les plus récemment modifiées d'abord). */
    PageResult<Inspiration> page(boolean publishedOnly, int page, int size) {
        String where = publishedOnly ? " where status = 'PUBLISHED'" : "";
        String order = publishedOnly ? " order by published_at desc, id" : " order by updated_at desc, id";
        long total = jdbc.sql("select count(*) from inspiration" + where).query(Long.class).single();
        List<Inspiration> items = jdbc.sql("select " + COLUMNS + " from inspiration" + where + order + " limit ? offset ?")
                .params(size, (long) page * size).query(InspirationStore::map).list();
        Map<UUID, List<UUID>> products = productsOf(items.stream().map(Inspiration::id).toList());
        return new PageResult<>(items, total, page, size).map(i -> i.withProducts(products.getOrDefault(i.id(), List.of())));
    }

    void create(UUID id, InspirationText text, UUID by, Instant now) {
        jdbc.sql("""
                        insert into inspiration (id, title, excerpt, body, status, created_by, created_at, updated_at)
                        values (?, ?, ?, ?, 'DRAFT', ?, ?, ?)""")
                .params(id, text.title(), text.excerpt(), text.body(), by, utc(now), utc(now))
                .update();
        replaceProducts(id, text.productIds());
    }

    /** Faux si l'inspiration n'existe pas. */
    boolean update(UUID id, InspirationText text, Instant now) {
        int updated = jdbc.sql("update inspiration set title = ?, excerpt = ?, body = ?, updated_at = ? where id = ?")
                .params(text.title(), text.excerpt(), text.body(), utc(now), id)
                .update();
        if (updated > 0) {
            replaceProducts(id, text.productIds());
        }
        return updated > 0;
    }

    boolean replaceImage(UUID id, StoredImage image, Instant now) {
        return jdbc.sql("update inspiration set image_content = ?, image_type = ?, image_updated_at = ?, updated_at = ? where id = ?")
                .params(image.content(), image.contentType(), utc(now), utc(now), id)
                .update() > 0;
    }

    Optional<StoredImage> image(UUID id, boolean publishedOnly) {
        return jdbc.sql("select image_content, image_type from inspiration where id = ? and image_content is not null"
                        + (publishedOnly ? " and status = 'PUBLISHED'" : ""))
                .param(id)
                .query((rs, row) -> new StoredImage(rs.getBytes("image_content"), rs.getString("image_type")))
                .optional();
    }

    /** Publie (date de publication conservée si déjà publiée) ; la base refuse une publication sans image. */
    void publish(UUID id, Instant now) {
        jdbc.sql("update inspiration set status = 'PUBLISHED', published_at = coalesce(published_at, ?), updated_at = ? where id = ?")
                .params(utc(now), utc(now), id)
                .update();
    }

    void unpublish(UUID id, Instant now) {
        jdbc.sql("update inspiration set status = 'DRAFT', published_at = null, updated_at = ? where id = ? and status = 'PUBLISHED'")
                .params(utc(now), id)
                .update();
    }

    private void replaceProducts(UUID id, List<UUID> productIds) {
        jdbc.sql("delete from inspiration_product where inspiration_id = ?").param(id).update();
        for (int i = 0; i < productIds.size(); i++) {
            jdbc.sql("insert into inspiration_product (inspiration_id, position, product_id) values (?, ?, ?)")
                    .params(id, i + 1, productIds.get(i))
                    .update();
        }
    }

    private Map<UUID, List<UUID>> productsOf(Collection<UUID> ids) {
        Map<UUID, List<UUID>> products = new HashMap<>();
        if (ids.isEmpty()) {
            return products;
        }
        jdbc.sql("select inspiration_id, product_id from inspiration_product where inspiration_id in (:ids) order by position")
                .param("ids", ids)
                .query((rs, row) -> products
                        .computeIfAbsent(rs.getObject("inspiration_id", UUID.class), k -> new ArrayList<>())
                        .add(rs.getObject("product_id", UUID.class)))
                .list();
        return products;
    }

    private static Inspiration map(ResultSet rs, int row) throws SQLException {
        OffsetDateTime imageUpdatedAt = rs.getObject("image_updated_at", OffsetDateTime.class);
        OffsetDateTime publishedAt = rs.getObject("published_at", OffsetDateTime.class);
        return new Inspiration(
                rs.getObject("id", UUID.class),
                new InspirationText(rs.getString("title"), rs.getString("excerpt"), rs.getString("body"), List.of()),
                Inspiration.Status.valueOf(rs.getString("status")),
                imageUpdatedAt == null ? null : imageUpdatedAt.toInstant(),
                rs.getObject("updated_at", OffsetDateTime.class).toInstant(),
                publishedAt == null ? null : publishedAt.toInstant());
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
