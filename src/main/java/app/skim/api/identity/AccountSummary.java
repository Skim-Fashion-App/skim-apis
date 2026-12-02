package app.skim.api.identity;

import java.util.UUID;

/** Compte vu par les autres modules : jamais d'e-mail (ADR 0010). {@code plan} est nul pour l'équipe. */
public record AccountSummary(UUID id, String firstName, UserRole role, Plan plan, boolean tester) {

    public boolean isPremiumSubscriber() {
        return role == UserRole.USER && plan == Plan.PREMIUM;
    }
}
