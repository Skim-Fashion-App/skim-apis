package app.skim.api.identity;

import java.util.Set;
import java.util.UUID;

/**
 * Compte vu par les autres modules : jamais d'e-mail (ADR 0010). {@code plan} est nul pour l'équipe.
 *
 * @param features fonctionnalités accessibles (ADR 0029)
 */
public record AccountSummary(UUID id, String firstName, UserRole role, Plan plan, boolean tester, Set<Feature> features) {

    public AccountSummary {
        features = Set.copyOf(features);
    }


    public boolean has(Feature feature) {
        return features.contains(feature);
    }
}
