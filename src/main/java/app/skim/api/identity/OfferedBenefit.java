package app.skim.api.identity;

import java.util.Set;

/**
 * Avantage offert par un code promo (ADR 0029) : le Premium, ou des fonctionnalités.
 *
 * @param features vide pour le Premium
 */
public record OfferedBenefit(boolean premium, Set<Feature> features, int months) {

    public OfferedBenefit {
        features = Set.copyOf(features);
        if (premium != features.isEmpty() || months < 1) {
            throw new IllegalArgumentException("Avantage invalide : " + premium + " " + features + " " + months);
        }
    }
}
