package app.skim.api.tryon.internal;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Essayage virtuel de l'abonné connecté (ADR 0025). Sans fournisseur : la photo, contrôlée par le contrôleur, n'est
 * ni transmise ni conservée ; le résultat est l'image de l'article. Seul l'essai est enregistré, pour le quota.
 */
@Service
public class TryOnService {

    static final int FREE_LIFETIME_LIMIT = 3;
    static final int PREMIUM_MONTHLY_LIMIT = 15;

    public enum Period { LIFETIME, MONTH }

    /** {@code resetsAt} : début du mois suivant (UTC) pour un Premium, {@code null} pour un compte gratuit. */
    public record Quota(int used, int limit, Period period, Instant resetsAt) {
        public int remaining() {
            return Math.max(0, limit - used);
        }
    }

    public record Result(UUID id, Product product, Instant createdAt, Quota quota) {}

    private final JdbcClient jdbc;
    private final ProductCatalog catalog;
    private final Clock clock;

    TryOnService(JdbcClient jdbc, ProductCatalog catalog, Clock clock) {
        this.jdbc = jdbc;
        this.catalog = catalog;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public Quota quota(SessionUser user) {
        return quota(user, clock.instant());
    }

    @Transactional
    public Result tryOn(SessionUser user, StyleProfile profile, UUID productId) {
        Product product = catalog.findVisible(productId, profile).orElseThrow(SkimException::notFound);
        if (!product.tryOnEligible()) {
            throw new SkimException(ErrorCode.NOT_TRY_ON_ELIGIBLE, HttpStatus.UNPROCESSABLE_CONTENT,
                    "L'essayage n'est pas disponible pour cet article.");
        }
        // Sérialise les essais d'un abonné jusqu'à la fin de la transaction : deux envois simultanés ne dépassent pas le quota.
        jdbc.sql("select pg_advisory_xact_lock(hashtextextended(?, 0))").param("try-on:" + user.id()).query().singleRow();
        Instant now = clock.instant();
        if (quota(user, now).remaining() == 0) {
            throw new SkimException(ErrorCode.TRY_ON_QUOTA_EXCEEDED, HttpStatus.TOO_MANY_REQUESTS,
                    "Quota d'essayages épuisé.");
        }
        UUID id = UUID.randomUUID();
        jdbc.sql("insert into try_on (id, subscriber_id, product_id, created_at) values (?, ?, ?, ?)")
                .params(id, user.id(), productId, OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                .update();
        return new Result(id, product, now, quota(user, now));
    }

    /** Sans la fonctionnalité : tous les essais du compte ; avec (Premium ou code promo) : ceux du mois civil en cours (UTC). */
    private Quota quota(SessionUser user, Instant now) {
        if (!user.has(Feature.TRY_ON)) {
            int used = count(user.id(), Instant.EPOCH);
            return new Quota(used, FREE_LIFETIME_LIMIT, Period.LIFETIME, null);
        }
        YearMonth month = YearMonth.from(now.atOffset(ZoneOffset.UTC));
        Instant start = month.atDay(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant next = month.plusMonths(1).atDay(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        return new Quota(count(user.id(), start), PREMIUM_MONTHLY_LIMIT, Period.MONTH, next);
    }

    private int count(UUID subscriberId, Instant since) {
        return jdbc.sql("select count(*) from try_on where subscriber_id = ? and created_at >= ?")
                .params(subscriberId, OffsetDateTime.ofInstant(since, ZoneOffset.UTC))
                .query(Integer.class)
                .single();
    }
}
