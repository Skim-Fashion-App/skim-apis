package app.skim.api.identity.admin;

import app.skim.api.identity.Plan;
import java.time.Instant;
import java.util.UUID;

/**
 * Abonné vu par l'administration, e-mail compris.
 *
 * @param premiumEndsAt fin du Premium offert par un code promo ; {@code null} sinon (ADR 0029)
 */
public record SubscriberAccount(UUID id, String email, String firstName, Plan plan, boolean tester, Instant premiumEndsAt,
        boolean onboardingCompleted, Instant createdAt) {}
