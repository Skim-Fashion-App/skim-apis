package app.skim.api.editorial.internal;

import java.util.List;
import java.util.UUID;

/** Ce que l'équipe rédige : texte et articles, dans l'ordre d'affichage. */
public record InspirationText(String title, String excerpt, String body, List<UUID> productIds) {

    public InspirationText {
        productIds = List.copyOf(productIds);
    }
}
