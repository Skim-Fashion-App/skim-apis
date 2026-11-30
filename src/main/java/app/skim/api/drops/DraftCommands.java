package app.skim.api.drops;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** Composition des drops (module curation). Les contrôles de périmètre et de publication sont faits par l'appelant. */
public interface DraftCommands {

    int MAX_ITEMS = 20;

    /**
     * Crée ou remplace le brouillon (ADR 0014) : {@code expectedVersion} vaut {@code null} pour le créer, puis
     * la dernière version lue. {@code 409 DROP_FULL} au-delà de 20 articles, {@code 409 DRAFT_VERSION_CONFLICT}
     * si le brouillon a changé, {@code 400} pour un article inconnu ou en double.
     */
    DropView saveDraft(UUID subscriberId, String intro, List<DraftItem> items, Long expectedVersion);

    /** Publie le brouillon ; il devient le drop en cours et ne sera plus jamais modifié. */
    DropView publish(UUID subscriberId, long expectedVersion, String curatorName, UUID publishedBy, LocalDate weekOf);
}
