package app.skim.api.drops;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.shared.Category;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Drops de l'abonné : drop en cours, historique, retraits (ADR 0013). */
class DropsIT extends IntegrationTest {

    @Test
    void aFreeAccountHasNoAccessToDrops() {
        CurationWorld w = curationWorld();
        UUID dropId = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        TestUser free = newSubscriber("Lina");
        List<ApiResponse> responses = List.of(
                free.client().get("/api/v1/drops/current").send(),
                free.client().get("/api/v1/drops").send(),
                free.client().get("/api/v1/drops/" + dropId).send(),
                free.client().put("/api/v1/drops/" + dropId + "/items/" + UUID.randomUUID() + "/removal").send());
        assertThat(responses).allSatisfy(r -> {
            assertThat(r.status()).isEqualTo(403);
            assertThat(r.problemCode()).isEqualTo("PREMIUM_REQUIRED");
        });
    }

    @Test
    void aPremiumSubscriberWithoutAPublishedDropYet() {
        CurationWorld w = curationWorld();
        ApiResponse current = w.ines().client().get("/api/v1/drops/current").send();
        assertThat(current.status()).isEqualTo(404);
        assertThat(current.problemCode()).isEqualTo("NO_PUBLISHED_DROP");
        assertThat(w.ines().client().get("/api/v1/drops").send().json().path("total").asLong()).isZero();
        // Un brouillon n'est jamais visible par l'abonné.
        w.lea().client().put(w.draftPath(w.ines()))
                .json(CurationWorld.draft("Brouillon", null, Map.of(w.products().product("Top").create(), "x"))).send();
        assertThat(w.ines().client().get("/api/v1/drops/current").send().status()).isEqualTo(404);
    }

    @Test
    void theCurrentDropIsTheLastPublishedOne() {
        CurationWorld w = curationWorld();
        UUID top = w.products().product("Pull").sizes("XS", "-S", "M").create();
        UUID shoes = w.products().product("Baskets").category(Category.SHOES).sizes("38", "-39").create();
        UUID dropId = w.publish(w.lea(), w.ines(), ordered(top, "Une maille structurée.", shoes, "Pour le bureau."));

        ApiResponse current = w.ines().client().get("/api/v1/drops/current").send();
        assertThat(current.status()).isEqualTo(200);
        assertThat(current.json().path("id").asString()).isEqualTo(dropId.toString());
        assertThat(current.json().path("isCurrent").asBoolean()).isTrue();
        assertThat(current.json().path("curatorName").asString()).isEqualTo("Lea");
        assertThat(current.json().path("intro").asString()).isEqualTo("Bonjour");
        JsonNode first = current.json().path("items").get(0);
        assertThat(first.path("explanation").asString()).isEqualTo("Une maille structurée.");
        assertThat(first.path("status").asString()).isEqualTo("ACTIVE");
        assertThat(first.path("product").path("profileSizes").valueStream().map(JsonNode::asString)).containsExactly("S", "M");
        assertThat(current.json().path("items").get(1).path("product").path("profileSizes").valueStream().map(JsonNode::asString))
                .containsExactly("38", "39");
    }

    @Test
    void removeAndRestoreAnItemOfTheCurrentDrop() {
        CurationWorld w = curationWorld();
        UUID dropId = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        String itemId = w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(0).path("id").asString();
        String removal = "/api/v1/drops/" + dropId + "/items/" + itemId + "/removal";

        ApiResponse removed = w.ines().client().put(removal).send();
        assertThat(removed.status()).isEqualTo(200);
        assertThat(removed.json().path("items").get(0).path("status").asString()).isEqualTo("REMOVED");
        String removedAt = removed.json().path("items").get(0).path("removedAt").asString();
        // Idempotent : la date du premier retrait est conservée.
        assertThat(w.ines().client().put(removal).send().json().path("items").get(0).path("removedAt").asString()).isEqualTo(removedAt);

        ApiResponse restored = w.ines().client().delete(removal).send();
        assertThat(restored.json().path("items").get(0).path("status").asString()).isEqualTo("ACTIVE");
        assertThat(restored.json().path("items").get(0).path("removedAt").isNull()).isTrue();
        assertThat(w.ines().client().delete(removal).send().status()).isEqualTo(200);

        assertThat(w.ines().client().put(removal).withoutCsrf().send().problemCode()).isEqualTo("CSRF_INVALID");
    }

    @Test
    void historyKeepsPastDropsAndTheirRemovalsAndLocksThem() {
        CurationWorld w = curationWorld();
        UUID oldTop = w.products().product("Ancien").create();
        UUID oldSkirt = w.products().product("Jupe").category(Category.SKIRTS).create();
        UUID first = w.publish(w.lea(), w.ines(), ordered(oldTop, "Un.", oldSkirt, "Deux."));
        String skirtItem = w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(1).path("id").asString();
        w.ines().client().put("/api/v1/drops/" + first + "/items/" + skirtItem + "/removal").send();
        UUID second = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Nouveau").create(), "Trois."));

        assertThat(w.ines().client().get("/api/v1/drops/current").send().json().path("id").asString()).isEqualTo(second.toString());

        ApiResponse history = w.ines().client().get("/api/v1/drops").send();
        assertThat(history.json().path("total").asLong()).isEqualTo(1);
        JsonNode past = history.json().path("items").get(0);
        assertThat(past.path("id").asString()).isEqualTo(first.toString());
        assertThat(past.path("itemCount").asInt()).isEqualTo(2);
        assertThat(past.path("removedCount").asInt()).isEqualTo(1);
        assertThat(past.path("previewImageUrls").size()).isEqualTo(1);

        ApiResponse detail = w.ines().client().get("/api/v1/drops/" + first).send();
        assertThat(detail.json().path("isCurrent").asBoolean()).isFalse();
        assertThat(detail.json().path("items").get(1).path("status").asString()).isEqualTo("REMOVED");

        ApiResponse locked = w.ines().client().delete("/api/v1/drops/" + first + "/items/" + skirtItem + "/removal").send();
        assertThat(locked.status()).isEqualTo(409);
        assertThat(locked.problemCode()).isEqualTo("DROP_LOCKED");
        String topItem = detail.json().path("items").get(0).path("id").asString();
        assertThat(w.ines().client().put("/api/v1/drops/" + first + "/items/" + topItem + "/removal").send().problemCode())
                .isEqualTo("DROP_LOCKED");
    }

    @Test
    void aSubscriberCanNeitherReadNorChangeAnotherSubscribersDropEvenWithItsIds() {
        CurationWorld w = curationWorld();
        UUID inesDrop = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        String inesItem = w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(0).path("id").asString();

        TestUser nora = newOnboardedSubscriber("Nora", CurationWorld.inesQuiz());
        makePremium(w.admin(), nora);
        assignCurator(w.admin(), nora, w.lea());
        UUID noraDrop = w.publish(w.lea(), nora, Map.of(w.products().product("Robe").category(Category.DRESSES).create(), "Pour Nora."));

        assertThat(nora.client().get("/api/v1/drops/" + inesDrop).send().status()).isEqualTo(404);
        assertThat(nora.client().put("/api/v1/drops/" + inesDrop + "/items/" + inesItem + "/removal").send().status()).isEqualTo(404);
        // L'article d'Inès, glissé dans le drop de Nora, est inconnu de ce drop.
        assertThat(nora.client().put("/api/v1/drops/" + noraDrop + "/items/" + inesItem + "/removal").send().status()).isEqualTo(404);
        assertThat(w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(0).path("status").asString())
                .isEqualTo("ACTIVE");
        assertThat(nora.client().get("/api/v1/drops/current").send().json().path("id").asString()).isEqualTo(noraDrop.toString());
    }

    @Test
    void dropsAreForSubscribers() {
        CurationWorld w = curationWorld();
        assertThat(w.lea().client().get("/api/v1/drops/current").send().status()).isEqualTo(403);
        assertThat(newClient().get("/api/v1/drops/current").send().status()).isEqualTo(401);
    }

    private static Map<UUID, String> ordered(Object... pairs) {
        Map<UUID, String> map = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) {
            map.put((UUID) pairs[i], (String) pairs[i + 1]);
        }
        return map;
    }
}
