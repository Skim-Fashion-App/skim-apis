package app.skim.api.identity;

import java.io.Serializable;
import java.util.Set;
import java.util.UUID;

/**
 * Utilisateur de la session courante, tel que les autres modules le voient : ni e-mail ni donnée
 * personnelle au-delà de ce qu'exigent les contrôles d'accès (ADR 0010). Relu en base à chaque requête (ADR 0005).
 *
 * @param plan {@code null} pour un compte de l'équipe
 * @param features fonctionnalités accessibles : toutes pour un Premium, sinon celles offertes par un code promo (ADR 0029)
 */
public record SessionUser(UUID id, UserRole role, Plan plan, Language language, boolean onboardingCompleted,
        Set<Feature> features) implements Serializable {

    public SessionUser {
        // Une session enregistrée avant l'ADR 0029 n'a pas de fonctionnalités ; elle est relue à chaque requête.
        features = features == null ? Set.of() : Set.copyOf(features);
    }

    public boolean isPremium() {
        return role == UserRole.USER && plan == Plan.PREMIUM;
    }

    public boolean has(Feature feature) {
        return features.contains(feature);
    }
}
