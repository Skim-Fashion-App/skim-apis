package app.skim.api.team.internal;

import app.skim.api.identity.Feature;
import app.skim.api.shared.PageResult;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Codes promo et leurs utilisations (ADR 0029). */
@Repository
class PromoCodeStore {

    private static final String COLUMNS = "id, code, kind, features, duration_months, expires_at, max_redemptions, "
            + "sign_up_only, active, redemption_count, created_at";

    private final JdbcClient jdbc;

    PromoCodeStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    /** Lève {@code DuplicateKeyException} si le code existe déjà. */
    void insert(PromoCode code, UUID createdBy) {
        jdbc.sql("insert into promo_code (" + COLUMNS + ", created_by) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
                .params(code.id(), code.code(), code.kind().name(),
                        code.features().stream().map(Feature::name).sorted().toArray(String[]::new),
                        code.durationMonths(), utc(code.expiresAt()), code.maxRedemptions(), code.signUpOnly(), code.active(),
                        code.redemptionCount(), utc(code.createdAt()), createdBy)
                .update();
    }

    Optional<PromoCode> find(UUID id) {
        return jdbc.sql("select " + COLUMNS + " from promo_code where id = ?").param(id).query(PromoCodeStore::map).optional();
    }

    Optional<PromoCode> findByCode(String code) {
        return jdbc.sql("select " + COLUMNS + " from promo_code where code = ?").param(code).query(PromoCodeStore::map).optional();
    }

    PageResult<PromoCode> page(int page, int size) {
        long total = jdbc.sql("select count(*) from promo_code").query(Long.class).single();
        List<PromoCode> items = jdbc.sql("select " + COLUMNS + " from promo_code order by created_at desc, id limit ? offset ?")
                .params(size, (long) page * size).query(PromoCodeStore::map).list();
        return new PageResult<>(items, total, page, size);
    }

    void setActive(UUID id, boolean active) {
        jdbc.sql("update promo_code set active = ? where id = ?").params(active, id).update();
    }

    /** Enregistre l'utilisation ; {@code false} si ce compte a déjà utilisé ce code. */
    boolean recordRedemption(UUID codeId, UUID subscriberId, Instant now) {
        return jdbc.sql("""
                        insert into promo_redemption (promo_code_id, user_id, redeemed_at) values (?, ?, ?)
                        on conflict do nothing""")
                .params(codeId, subscriberId, utc(now))
                .update() == 1;
    }

    /**
     * Compte une utilisation si le code est encore utilisable (actif, non expiré, non épuisé) ; {@code false} sinon.
     * La condition et l'incrément sont une seule mise à jour : deux utilisations simultanées ne dépassent pas la limite.
     */
    boolean countRedemptionIfUsable(UUID codeId, Instant now) {
        return jdbc.sql("""
                        update promo_code set redemption_count = redemption_count + 1
                        where id = ? and active
                          and (expires_at is null or expires_at > ?)
                          and (max_redemptions is null or redemption_count < max_redemptions)""")
                .params(codeId, utc(now))
                .update() == 1;
    }

    private static PromoCode map(ResultSet rs, int row) throws SQLException {
        String[] features = (String[]) rs.getArray("features").getArray();
        OffsetDateTime expiresAt = rs.getObject("expires_at", OffsetDateTime.class);
        return new PromoCode(rs.getObject("id", UUID.class), rs.getString("code"), PromoCode.Kind.valueOf(rs.getString("kind")),
                Arrays.stream(features).map(Feature::valueOf).collect(Collectors.toSet()),
                rs.getInt("duration_months"), expiresAt == null ? null : expiresAt.toInstant(),
                rs.getObject("max_redemptions", Integer.class), rs.getBoolean("sign_up_only"), rs.getBoolean("active"),
                rs.getInt("redemption_count"), rs.getObject("created_at", OffsetDateTime.class).toInstant());
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
