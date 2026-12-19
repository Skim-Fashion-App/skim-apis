package app.skim.api.shared;

import app.skim.contract.model.ErrorCode;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.ConsumptionProbe;
import io.github.bucket4j.EstimationProbe;
import io.github.bucket4j.distributed.BucketProxy;
import io.github.bucket4j.distributed.ExpirationAfterWriteStrategy;
import io.github.bucket4j.distributed.jdbc.PrimaryKeyMapper;
import io.github.bucket4j.postgresql.Bucket4jPostgreSQL;
import io.github.bucket4j.postgresql.PostgreSQLSelectForUpdateBasedProxyManager;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.HexFormat;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.sql.DataSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Limitation des tentatives (ADR 0007), partagée par toutes les instances de l'API (ADR 0028).
 * Une clé identifie un compteur (par exemple « sign-in:email:ines@example.com ») ; chaque compteur
 * est un seau Bucket4j de {@code limit.attempts} jetons, rechargé intégralement toutes les {@code limit.period},
 * dont l'état est conservé dans la table {@code attempt_bucket}.
 */
@Component
public class AttemptLimiter {

    /** Nombre de tentatives autorisées par période. */
    public record Limit(int attempts, Duration period) {
        public Limit {
            if (attempts < 1 || period.isNegative() || period.isZero()) {
                throw new IllegalArgumentException("Limite invalide : " + attempts + " / " + period);
            }
        }
    }

    /** Lignes supprimées par passage de la purge. */
    private static final int PURGE_BATCH = 1_000;

    private final PostgreSQLSelectForUpdateBasedProxyManager<String> buckets;

    public AttemptLimiter(DataSource dataSource) {
        this.buckets = Bucket4jPostgreSQL.selectForUpdateBasedBuilder(dataSource)
                .primaryKeyMapper(PrimaryKeyMapper.STRING)
                .table("attempt_bucket")
                // Une ligne expire une minute après que son seau est redevenu plein : elle ne limite plus rien.
                .expirationAfterWrite(ExpirationAfterWriteStrategy.basedOnTimeForRefillingBucketUpToMax(Duration.ofMinutes(1)))
                .build();
    }

    /** Consomme une tentative ; lève {@code 429 TOO_MANY_ATTEMPTS} si la limite est atteinte. */
    public void consume(String key, Limit limit) {
        ConsumptionProbe probe = bucket(key, limit).tryConsumeAndReturnRemaining(1);
        if (!probe.isConsumed()) {
            throw tooManyAttempts(probe.getNanosToWaitForRefill());
        }
    }

    /** Vérifie sans consommer (les échecs sont comptés à part, avec {@link #recordFailure}). */
    public void check(String key, Limit limit) {
        EstimationProbe probe = bucket(key, limit).estimateAbilityToConsume(1);
        if (!probe.canBeConsumed()) {
            throw tooManyAttempts(probe.getNanosToWaitForRefill());
        }
    }

    public void recordFailure(String key, Limit limit) {
        bucket(key, limit).tryConsume(1);
    }

    /** Purge les compteurs expirés ; plusieurs instances peuvent purger en même temps (SKIP LOCKED). */
    @Scheduled(fixedDelay = 10, timeUnit = TimeUnit.MINUTES)
    public void purgeExpired() {
        while (buckets.removeExpired(PURGE_BATCH) == PURGE_BATCH) {
            // un lot plein : il en reste peut-être d'autres
        }
    }

    private BucketProxy bucket(String key, Limit limit) {
        BucketConfiguration configuration = BucketConfiguration.builder()
                .addLimit(Bandwidth.builder()
                        .capacity(limit.attempts())
                        .refillIntervally(limit.attempts(), limit.period())
                        .build())
                .build();
        return buckets.builder().build(rowId(key + "|" + limit.attempts() + "/" + limit.period()), configuration);
    }

    /** Empreinte SHA-256 de la clé : l'e-mail ou l'adresse IP qu'elle contient n'est pas stocké en clair. */
    private static String rowId(String key) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(key.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 est garanti par la plateforme Java", e);
        }
    }

    private static SkimException tooManyAttempts(long nanosToWait) {
        long seconds = Math.max(1, Duration.ofNanos(nanosToWait).toSeconds() + 1);
        return new SkimException(ErrorCode.TOO_MANY_ATTEMPTS, HttpStatus.TOO_MANY_REQUESTS,
                "Trop de tentatives. Réessayez plus tard.", Map.of(),
                Map.of(HttpHeaders.RETRY_AFTER, String.valueOf(seconds)));
    }
}
