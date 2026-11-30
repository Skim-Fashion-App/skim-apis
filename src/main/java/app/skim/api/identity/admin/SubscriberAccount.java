package app.skim.api.identity.admin;

import app.skim.api.identity.Plan;
import java.time.Instant;
import java.util.UUID;

/** Abonné vu par l'administration, e-mail compris. */
public record SubscriberAccount(UUID id, String email, String firstName, Plan plan, boolean tester,
        boolean onboardingCompleted, Instant createdAt) {}
