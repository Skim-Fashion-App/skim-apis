package app.skim.api.team.internal;

import java.time.Instant;
import java.util.UUID;

/**
 * Demande de Premium (ADR 0019).
 *
 * @param decidedAt {@code null} tant que la demande est en attente
 */
public record PremiumRequest(UUID id, UUID subscriberId, Status status, Instant requestedAt, Instant decidedAt) {

    public enum Status { PENDING, GRANTED, REFUSED }
}
