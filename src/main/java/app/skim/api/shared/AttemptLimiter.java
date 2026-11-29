package app.skim.api.shared;

import app.skim.contract.model.ErrorCode;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.EstimationProbe;
import io.github.bucket4j.ConsumptionProbe;
import java.time.Duration;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

/**
 * Limitation des tentatives (ADR 0007), en mémoire : valable pour une seule instance de l'API.
 * Une clé identifie un compteur (par exemple « sign-in:email:ines@example.com ») ; chaque compteur
 * est un seau Bucket4j de {@code limit.attempts} jetons, rechargé intégralement toutes les {@code limit.period}.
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

    private final Cache<String, Bucket> buckets = Caffeine.newBuilder()
            .expireAfterAccess(Duration.ofHours(2))
            .maximumSize(200_000)
            .build();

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

    private Bucket bucket(String key, Limit limit) {
        return buckets.get(key + "|" + limit.attempts() + "/" + limit.period(), k -> Bucket.builder()
                .addLimit(Bandwidth.builder()
                        .capacity(limit.attempts())
                        .refillIntervally(limit.attempts(), limit.period())
                        .build())
                .build());
    }

    private static SkimException tooManyAttempts(long nanosToWait) {
        long seconds = Math.max(1, Duration.ofNanos(nanosToWait).toSeconds() + 1);
        return new SkimException(ErrorCode.TOO_MANY_ATTEMPTS, HttpStatus.TOO_MANY_REQUESTS,
                "Trop de tentatives. Réessayez plus tard.", Map.of(),
                Map.of(HttpHeaders.RETRY_AFTER, String.valueOf(seconds)));
    }
}
