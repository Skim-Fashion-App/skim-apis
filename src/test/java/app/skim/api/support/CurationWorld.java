package app.skim.api.support;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Situation de curation, construite par l'API : un administrateur, deux curateurs (Léa et Sacha), et Inès,
 * abonnée Premium attribuée à Léa (femme ; S/M ; pointures 38-39 ; évite Bershka ; ne porte jamais de sweat à
 * capuche ; budget « Hauts » de 80 €).
 */
public record CurationWorld(TestUser admin, TestUser lea, TestUser sacha, TestUser ines, Products products) {

    public static Quiz inesQuiz() {
        return Quiz.defaults()
                .sizes(List.of("S", "M"), List.of("S", "M"), List.of(38, 39))
                .avoidedBrands("Bershka")
                .neverWorn("HOODIE")
                .budget("TOPS", 8000);
    }

    /** Corps d'un enregistrement de brouillon : articles et explications dans l'ordre. */
    public static Map<String, Object> draft(String intro, Long expectedVersion, Map<UUID, String> items) {
        List<Map<String, Object>> list = new ArrayList<>();
        items.forEach((id, explanation) -> list.add(Map.of("productId", id, "explanation", explanation)));
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("intro", intro);
        body.put("items", list);
        body.put("expectedVersion", expectedVersion);
        return body;
    }

    public String draftPath(TestUser subscriber) {
        return "/api/v1/curation/subscribers/" + subscriber.id() + "/draft";
    }

    /** Compose et publie un drop pour l'abonné, par ce membre de l'équipe ; renvoie l'identifiant du drop. */
    public UUID publish(TestUser by, TestUser subscriber, Map<UUID, String> items) {
        Long version = null;
        ApiResponse existing = by.client().get(draftPath(subscriber)).send();
        if (existing.status() == 200) {
            version = existing.json().path("version").asLong();
        }
        ApiResponse saved = by.client().put(draftPath(subscriber)).json(draft("Bonjour", version, items)).send();
        assertThat(saved.status()).as(saved.body()).isEqualTo(200);
        ApiResponse published = by.client().post(draftPath(subscriber) + "/publication")
                .json(Map.of("expectedVersion", saved.json().path("version").asLong())).send();
        assertThat(published.status()).as(published.body()).isEqualTo(200);
        return UUID.fromString(published.json().path("id").asString());
    }
}
