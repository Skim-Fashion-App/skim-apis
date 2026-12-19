package app.skim.api.occasions.internal;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Demande sur occasion. {@code type} est le nom de la valeur du contrat ({@code OccasionType}) ;
 * {@code answer} est nulle tant que l'équipe n'a pas répondu.
 */
public record Occasion(UUID id, UUID subscriberId, String type, LocalDate date, int budget, String description,
        List<UUID> photoIds, Instant createdAt, Answer answer) {

    public record Answer(String message, String curatorName, Instant answeredAt, List<Option> options) {}

    /** Option de la réponse : un titre (peut être vide) et des articles, dans l'ordre choisi. */
    public record Option(String title, List<UUID> productIds) {}

    public boolean answered() {
        return answer != null;
    }
}
