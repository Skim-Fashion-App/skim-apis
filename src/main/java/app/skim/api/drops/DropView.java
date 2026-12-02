package app.skim.api.drops;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Drop (brouillon ou publié), tel que les autres modules le voient.
 *
 * @param weekOf lundi de la semaine de publication ; {@code null} pour un brouillon
 * @param curatorName prénom du curateur attitré, figé à la publication ; {@code null} pour un brouillon
 */
public record DropView(
        UUID id,
        UUID subscriberId,
        DropStatus status,
        LocalDate weekOf,
        String curatorName,
        String intro,
        long version,
        Instant createdAt,
        Instant updatedAt,
        Instant publishedAt,
        List<Item> items) {

    /** Article d'un drop ; {@code removedAt} est renseigné si l'abonné l'a retiré. */
    public record Item(UUID id, int position, UUID productId, String explanation, Instant removedAt) {
        public boolean removed() {
            return removedAt != null;
        }
    }

    public DropView {
        items = List.copyOf(items);
    }
}
