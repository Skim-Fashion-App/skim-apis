package app.skim.api.team.internal;

import app.skim.api.identity.Feature;
import app.skim.api.identity.OfferedBenefit;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/**
 * Code promo (ADR 0029).
 *
 * @param features vide pour un code {@link Kind#PREMIUM}
 * @param expiresAt {@code null} : sans date d'expiration
 * @param maxRedemptions {@code null} : sans limite d'utilisations
 */
public record PromoCode(UUID id, String code, Kind kind, Set<Feature> features, int durationMonths, Instant expiresAt,
        Integer maxRedemptions, boolean signUpOnly, boolean active, int redemptionCount, Instant createdAt) {

    public enum Kind {
        PREMIUM,
        FEATURES
    }

    public PromoCode {
        features = Set.copyOf(features);
    }

    OfferedBenefit benefit() {
        return new OfferedBenefit(kind == Kind.PREMIUM, features, durationMonths);
    }
}
