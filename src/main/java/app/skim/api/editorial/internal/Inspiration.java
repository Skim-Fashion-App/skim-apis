package app.skim.api.editorial.internal;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Inspiration telle que stockée, sans le contenu de son image.
 *
 * @param imageUpdatedAt date de la dernière image envoyée ({@code null} sans image) : version de son URL
 * @param publishedAt {@code null} pour un brouillon
 */
public record Inspiration(UUID id, InspirationText text, Status status, Instant imageUpdatedAt, Instant updatedAt, Instant publishedAt) {

    public enum Status {
        DRAFT,
        PUBLISHED
    }

    Inspiration withProducts(List<UUID> productIds) {
        return new Inspiration(id, new InspirationText(text.title(), text.excerpt(), text.body(), productIds),
                status, imageUpdatedAt, updatedAt, publishedAt);
    }
}
