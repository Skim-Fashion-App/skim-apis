package app.skim.api.identity;

import java.io.Serializable;
import java.util.UUID;

/**
 * Utilisateur de la session courante, tel que les autres modules le voient : ni e-mail ni donnée
 * personnelle au-delà de ce qu'exigent les contrôles d'accès (ADR 0010). Relu en base à chaque requête (ADR 0005).
 *
 * @param plan {@code null} pour un compte de l'équipe
 */
public record SessionUser(UUID id, UserRole role, Plan plan, Language language, boolean onboardingCompleted)
        implements Serializable {

    public boolean isPremium() {
        return role == UserRole.USER && plan == Plan.PREMIUM;
    }
}
