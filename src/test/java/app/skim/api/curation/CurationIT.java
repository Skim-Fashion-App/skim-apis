package app.skim.api.curation;

import static app.skim.api.support.CurationWorld.draft;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import app.skim.api.catalog.ProductGender;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;

/** Curation : périmètre, conflits, composition, publication, historique (ADR 0010, 0013, 0014). */
class CurationIT extends IntegrationTest {

    @Autowired
    JdbcTemplate jdbc;

    // ───── Périmètre ─────

    @Test
    void aCuratorOnlySeesTheSubscribersAssignedToThem() {
        CurationWorld w = curationWorld();
        assertThat(subscriberIds(w.lea().client().get("/api/v1/curation/subscribers?size=100").send())).containsExactly(w.ines().id());
        assertThat(subscriberIds(w.sacha().client().get("/api/v1/curation/subscribers?size=100").send())).doesNotContain(w.ines().id());
        assertThat(subscriberIds(w.admin().client().get("/api/v1/curation/subscribers?size=100").send())).contains(w.ines().id());
    }

    @Test
    void aSubscriberOutsideTheScopeIs404OnEveryRouteEvenWithTheirId() {
        CurationWorld w = curationWorld();
        UUID dropId = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        String base = "/api/v1/curation/subscribers/" + w.ines().id();
        List<ApiResponse> responses = List.of(
                w.sacha().client().get(base).send(),
                w.sacha().client().get(base + "/catalog").send(),
                w.sacha().client().get(base + "/drops").send(),
                w.sacha().client().get(base + "/drops/" + dropId).send(),
                w.sacha().client().get(base + "/draft").send(),
                w.sacha().client().put(base + "/draft").json(draft("x", null, Map.of())).send(),
                w.sacha().client().post(base + "/draft/publication").json(Map.of("expectedVersion", 0)).send());
        assertThat(responses).allSatisfy(r -> {
            assertThat(r.status()).as(r.body()).isEqualTo(404);
            assertThat(r.problemCode()).isEqualTo("NOT_FOUND");
        });
        // Rien n'a été créé pour Inès par Sacha.
        assertThat(w.lea().client().get(base + "/draft").send().problemCode()).isEqualTo("NO_DRAFT");
        // Un identifiant inconnu répond exactement comme un abonné hors périmètre.
        assertThat(w.sacha().client().get("/api/v1/curation/subscribers/" + UUID.randomUUID()).send().body())
                .isEqualTo(w.sacha().client().get(base).send().body());
    }

    @Test
    void freeAccountsAndStaffAreNeverInScope() {
        CurationWorld w = curationWorld();
        TestUser free = newOnboardedSubscriber("Lina", CurationWorld.inesQuiz());
        assertThat(w.admin().client().get("/api/v1/curation/subscribers/" + free.id()).send().status()).isEqualTo(404);
        assertThat(w.admin().client().get("/api/v1/curation/subscribers/" + w.lea().id()).send().status()).isEqualTo(404);
        // Un abonné repassé en gratuit sort du périmètre de son ancien curateur.
        w.admin().client().put("/api/v1/admin/subscribers/" + w.ines().id() + "/subscription")
                .json(Map.of("plan", "FREE", "isTester", false)).send();
        assertThat(w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id()).send().status()).isEqualTo(404);
    }

    @Test
    void curationRoutesAreForStaffOnly() {
        CurationWorld w = curationWorld();
        ApiResponse subscriber = w.ines().client().get("/api/v1/curation/subscribers").send();
        assertThat(subscriber.status()).isEqualTo(403);
        assertThat(newClient().get("/api/v1/curation/subscribers").send().status()).isEqualTo(401);
        ApiResponse noCsrf = w.lea().client().put(w.draftPath(w.ines())).json(draft("x", null, Map.of())).withoutCsrf().send();
        assertThat(noCsrf.status()).isEqualTo(403);
        assertThat(noCsrf.problemCode()).isEqualTo("CSRF_INVALID");
    }

    // ───── Confidentialité ─────

    @Test
    void noCuratorResponseEverContainsTheSubscriberEmailOrDeliveryData() {
        CurationWorld w = curationWorld();
        w.ines().client().put("/api/v1/me/shipping-address")
                .json(Map.of("fullName", "Inès Durand", "line1", "8 rue Oberkampf", "postalCode", "75011", "city", "Paris")).send();
        UUID top = w.products().product("Top").create();
        UUID first = w.publish(w.lea(), w.ines(), Map.of(top, "Explication."));
        UUID item = UUID.fromString(w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(0).path("id").asString());
        w.ines().client().put("/api/v1/drops/" + first + "/items/" + item + "/removal").send();
        w.lea().client().put(w.draftPath(w.ines())).json(draft("Suite", null, Map.of(top, ""))).send();

        String base = "/api/v1/curation/subscribers/" + w.ines().id();
        for (TestUser staff : List.of(w.lea(), w.admin())) {
            List<ApiResponse> responses = List.of(
                    staff.client().get("/api/v1/curation/subscribers?size=100").send(),
                    staff.client().get(base).send(),
                    staff.client().get(base + "/catalog?onlyProfileSizes=false&size=100").send(),
                    staff.client().get(base + "/drops").send(),
                    staff.client().get(base + "/drops/" + first).send(),
                    staff.client().get(base + "/draft").send());
            assertThat(responses).allSatisfy(r -> {
                assertThat(r.status()).as(r.body()).isEqualTo(200);
                // Le code postal est cherché comme valeur JSON (entre guillemets) : nu, « 75011 » peut apparaître dans un UUID.
                assertThat(r.body()).doesNotContain(w.ines().email(), "@", "\"email\"", "\"postalCode\"", "Oberkampf", "\"75011\"", "Durand");
            });
        }
    }

    // ───── Fiche abonné et catalogue ─────

    @Test
    void subscriberSheetShowsTheProfileAndTasteSignals() {
        CurationWorld w = curationWorld();
        ApiResponse sheet = w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id()).send();
        assertThat(sheet.json().path("firstName").asString()).isEqualTo("Ines");
        assertThat(sheet.json().path("curatorName").asString()).isEqualTo("Lea");
        assertThat(sheet.json().path("profile").path("sizes").path("shoes").valueStream().map(JsonNode::asInt)).containsExactly(38, 39);
        assertThat(sheet.json().path("monthlyBudgetTotal").asInt()).isEqualTo(8000 + 6000 + 5000 + 3000 + 6000 + 4000);
        assertThat(sheet.json().path("favoriteCategories").valueStream().map(JsonNode::asString)).containsExactly("TOPS", "BOTTOMS");
        assertThat(sheet.json().path("weekDrop").path("state").asString()).isEqualTo("TODO");
    }

    @Test
    void catalogForTheSubscriberFlagsConflictsWithTheProfile() {
        CurationWorld w = curationWorld();
        var p = w.products();
        UUID avoided = p.product("Pull").brand("Bershka").create();
        UUID hoodie = p.product("Sweat").garments(GarmentType.HOODIE).create();
        UUID expensive = p.product("Manteau").price(12900).create();
        UUID unavailable = p.product("Chemise").sizes("XS", "-S", "-M").create();
        UUID clean = p.product("Débardeur").price(1500).create();
        UUID removed = p.product("Jupe").category(Category.SKIRTS).gender(ProductGender.WOMEN).create();
        UUID firstDrop = w.publish(w.lea(), w.ines(), Map.of(removed, "Explication."));
        String itemId = w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(0).path("id").asString();
        w.ines().client().put("/api/v1/drops/" + firstDrop + "/items/" + itemId + "/removal").send();

        Map<String, JsonNode> items = byId(w.lea().client()
                .get("/api/v1/curation/subscribers/" + w.ines().id() + "/catalog?onlyProfileSizes=false&size=100&q=" + p.token()).send());

        assertThat(types(items.get(avoided.toString()))).containsExactly("AVOIDED_BRAND");
        assertThat(items.get(avoided.toString()).path("conflicts").get(0).path("brand").asString()).isEqualTo("Bershka");
        assertThat(types(items.get(hoodie.toString()))).containsExactly("NEVER_WORN");
        assertThat(types(items.get(expensive.toString()))).containsExactly("OVER_BUDGET");
        assertThat(items.get(expensive.toString()).path("conflicts").get(0).path("budget").asInt()).isEqualTo(8000);
        assertThat(types(items.get(unavailable.toString()))).containsExactly("SIZE_UNAVAILABLE");
        assertThat(items.get(unavailable.toString()).path("conflicts").get(0).path("blocking").asBoolean()).isTrue();
        assertThat(types(items.get(removed.toString()))).containsExactly("PREVIOUSLY_REMOVED");
        assertThat(items.get(removed.toString()).path("conflicts").get(0).path("removedFromDropId").asString()).isEqualTo(firstDrop.toString());
        assertThat(types(items.get(clean.toString()))).isEmpty();

        // Par défaut, seuls les articles disponibles dans ses tailles.
        assertThat(byId(w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id() + "/catalog?size=100&q=" + p.token()).send()))
                .doesNotContainKey(unavailable.toString());
    }

    // ───── Composition ─────

    @Test
    void draftLifecycleWithOptimisticLocking() {
        CurationWorld w = curationWorld();
        UUID a = w.products().product("A").create();
        UUID b = w.products().product("B").create();
        assertThat(w.lea().client().get(w.draftPath(w.ines())).send().problemCode()).isEqualTo("NO_DRAFT");

        ApiResponse created = w.lea().client().put(w.draftPath(w.ines())).json(draft("Intro", null, ordered(a, "", b, "Deux"))).send();
        assertThat(created.status()).isEqualTo(200);
        assertThat(created.json().path("status").asString()).isEqualTo("DRAFT");
        assertThat(created.json().path("weekOf").isNull()).isTrue();
        assertThat(created.json().path("maxItems").asInt()).isEqualTo(20);
        long v0 = created.json().path("version").asLong();

        // Réordonner : l'ordre du tableau est l'ordre du drop ; un article garde son identifiant.
        String itemA = created.json().path("items").get(0).path("id").asString();
        ApiResponse reordered = w.lea().client().put(w.draftPath(w.ines())).json(draft("Intro", v0, ordered(b, "Deux", a, "Un"))).send();
        assertThat(reordered.json().path("items").get(1).path("id").asString()).isEqualTo(itemA);
        assertThat(reordered.json().path("items").get(1).path("position").asInt()).isEqualTo(2);
        assertThat(reordered.json().path("version").asLong()).isGreaterThan(v0);

        ApiResponse stale = w.admin().client().put(w.draftPath(w.ines())).json(draft("Écrasement", v0, ordered(a, "x"))).send();
        assertThat(stale.status()).isEqualTo(409);
        assertThat(stale.problemCode()).isEqualTo("DRAFT_VERSION_CONFLICT");
        ApiResponse recreate = w.admin().client().put(w.draftPath(w.ines())).json(draft("Nouveau", null, ordered(a, "x"))).send();
        assertThat(recreate.problemCode()).isEqualTo("DRAFT_VERSION_CONFLICT");

        assertThat(w.lea().client().get("/api/v1/curation/subscribers?weekState=DRAFT&size=100").send().body()).contains(w.ines().id().toString());
    }

    @Test
    void draftLimitsAndInvalidItems() {
        CurationWorld w = curationWorld();
        Map<UUID, String> many = new LinkedHashMap<>();
        IntStream.range(0, 21).forEach(i -> many.put(w.products().product("Article " + i).create(), "x"));
        ApiResponse full = w.lea().client().put(w.draftPath(w.ines())).json(draft("", null, many)).send();
        assertThat(full.status()).isEqualTo(409);
        assertThat(full.problemCode()).isEqualTo("DROP_FULL");

        ApiResponse unknown = w.lea().client().put(w.draftPath(w.ines())).json(draft("", null, Map.of(UUID.randomUUID(), "x"))).send();
        assertThat(unknown.status()).isEqualTo(400);
        UUID a = w.products().product("A").create();
        Map<String, Object> duplicate = Map.of("intro", "", "expectedVersion", 0,
                "items", List.of(Map.of("productId", a, "explanation", "1"), Map.of("productId", a, "explanation", "2")));
        assertThat(w.lea().client().put(w.draftPath(w.ines())).json(duplicate).send().status()).isEqualTo(400);
    }

    @Test
    void publicationIsRefusedWithEveryIssueThenSucceedsOnceFixed() {
        CurationWorld w = curationWorld();
        var p = w.products();
        UUID avoidedBrand = p.product("Pull Bershka").brand("Bershka").create();
        UUID noExplanation = p.product("Jean").category(Category.BOTTOMS).create();
        UUID unavailable = p.product("Chemise").sizes("-S", "-M").create();
        UUID unknown = p.product("Veste").sizes("?S", "-M").create();

        ApiResponse saved = w.lea().client().put(w.draftPath(w.ines())).json(draft("Intro", null,
                ordered(avoidedBrand, "Je sais que la marque ne vous plaît pas : cette coupe-ci est l'exception.",
                        noExplanation, "   ", unavailable, "Explication.", unknown, "Explication."))).send();
        assertThat(saved.json().path("issues").size()).isEqualTo(3);

        ApiResponse refused = w.lea().client().post(w.draftPath(w.ines()) + "/publication")
                .json(Map.of("expectedVersion", saved.json().path("version").asLong())).send();
        assertThat(refused.status()).isEqualTo(422);
        assertThat(refused.problemCode()).isEqualTo("DROP_NOT_PUBLISHABLE");
        assertThat(refused.json().path("issues").valueStream().map(i -> i.path("code").asString() + ":" + i.path("productId").asString()))
                .containsExactlyInAnyOrder("MISSING_EXPLANATION:" + noExplanation, "SIZE_UNAVAILABLE:" + unavailable,
                        "SIZE_UNKNOWN:" + unknown);

        // Corrigé : la marque à éviter n'est qu'un avertissement, elle ne bloque pas.
        ApiResponse fixed = w.lea().client().put(w.draftPath(w.ines())).json(draft("Intro", saved.json().path("version").asLong(),
                ordered(avoidedBrand, "Je sais que la marque ne vous plaît pas : cette coupe-ci est l'exception.",
                        noExplanation, "Un jean droit, taille haute."))).send();
        assertThat(fixed.json().path("issues").size()).isZero();
        assertThat(fixed.json().path("items").get(0).path("conflicts").get(0).path("type").asString()).isEqualTo("AVOIDED_BRAND");

        ApiResponse published = w.lea().client().post(w.draftPath(w.ines()) + "/publication")
                .json(Map.of("expectedVersion", fixed.json().path("version").asLong())).send();
        assertThat(published.status()).isEqualTo(200);
        assertThat(published.json().path("status").asString()).isEqualTo("PUBLISHED");
        assertThat(published.json().path("weekOf").asString()).isNotBlank();
        assertThat(published.json().path("curatorName").asString()).isEqualTo("Lea");
        assertThat(w.lea().client().get(w.draftPath(w.ines())).send().problemCode()).isEqualTo("NO_DRAFT");
        assertThat(w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id()).send()
                .json().path("weekDrop").path("state").asString()).isEqualTo("PUBLISHED");
    }

    @Test
    void anEmptyDraftCannotBePublishedAndAStaleVersionIsRejected() {
        CurationWorld w = curationWorld();
        ApiResponse empty = w.lea().client().put(w.draftPath(w.ines())).json(draft("", null, Map.of())).send();
        ApiResponse refused = w.lea().client().post(w.draftPath(w.ines()) + "/publication")
                .json(Map.of("expectedVersion", empty.json().path("version").asLong())).send();
        assertThat(refused.json().path("issues").get(0).path("code").asString()).isEqualTo("EMPTY");
        ApiResponse stale = w.lea().client().post(w.draftPath(w.ines()) + "/publication").json(Map.of("expectedVersion", 999)).send();
        assertThat(stale.problemCode()).isEqualTo("DRAFT_VERSION_CONFLICT");
    }

    @Test
    void anAdminPublishingShowsTheAssignedCuratorName() {
        CurationWorld w = curationWorld();
        w.publish(w.admin(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        assertThat(w.ines().client().get("/api/v1/drops/current").send().json().path("curatorName").asString()).isEqualTo("Lea");
    }

    // ───── Historique et immutabilité ─────

    @Test
    void historyShowsPublishedDropsWithTheSubscriberRemovals() {
        CurationWorld w = curationWorld();
        UUID top = w.products().product("Top").create();
        UUID skirt = w.products().product("Jupe").category(Category.SKIRTS).create();
        UUID dropId = w.publish(w.lea(), w.ines(), ordered(top, "Un", skirt, "Deux"));
        String removedItem = w.ines().client().get("/api/v1/drops/current").send().json().path("items").get(1).path("id").asString();
        w.ines().client().put("/api/v1/drops/" + dropId + "/items/" + removedItem + "/removal").send();

        ApiResponse history = w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id() + "/drops").send();
        JsonNode summary = history.json().path("items").get(0);
        assertThat(summary.path("itemCount").asInt()).isEqualTo(2);
        assertThat(summary.path("removedCount").asInt()).isEqualTo(1);

        ApiResponse detail = w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id() + "/drops/" + dropId).send();
        assertThat(detail.json().path("items").get(1).path("removedBySubscriber").asBoolean()).isTrue();
        assertThat(detail.json().path("items").get(1).path("removedAt").isNull()).isFalse();
        assertThat(detail.json().path("issues").size()).isZero();

        ApiResponse sheet = w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id()).send();
        assertThat(sheet.json().path("removedProducts").get(0).path("product").path("id").asString()).isEqualTo(skirt.toString());
    }

    @Test
    void theDatabaseRefusesToChangeAPublishedDrop() {
        CurationWorld w = curationWorld();
        UUID dropId = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Top").create(), "Explication."));
        assertThatThrownBy(() -> jdbc.update("update curated_drop set intro = 'réécrit' where id = ?", dropId))
                .hasMessageContaining("Un drop publié ne peut être ni modifié ni supprimé");
        assertThatThrownBy(() -> jdbc.update("update drop_item set explanation = 'réécrit' where drop_id = ?", dropId))
                .hasMessageContaining("drop publié");
        assertThatThrownBy(() -> jdbc.update("delete from drop_item where drop_id = ?", dropId)).hasMessageContaining("drop publié");
        assertThatThrownBy(() -> jdbc.update("delete from curated_drop where id = ?", dropId)).hasMessageContaining("drop publié");
    }

    @Test
    void aNewPublicationNeverOverwritesThePreviousOne() {
        CurationWorld w = curationWorld();
        UUID first = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Premier").create(), "Un."));
        UUID second = w.publish(w.lea(), w.ines(), Map.of(w.products().product("Second").create(), "Deux."));
        assertThat(second).isNotEqualTo(first);
        ApiResponse history = w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id() + "/drops").send();
        assertThat(history.json().path("items").valueStream().map(d -> d.path("id").asString()))
                .containsExactly(second.toString(), first.toString());
        assertThat(w.lea().client().get("/api/v1/curation/subscribers/" + w.ines().id() + "/drops/" + first).send()
                .json().path("items").get(0).path("explanation").asString()).isEqualTo("Un.");
    }

    private static Map<UUID, String> ordered(Object... pairs) {
        Map<UUID, String> map = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) {
            map.put((UUID) pairs[i], (String) pairs[i + 1]);
        }
        return map;
    }

    private static List<UUID> subscriberIds(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return page.json().path("items").valueStream().map(s -> UUID.fromString(s.path("id").asString())).toList();
    }

    private static Map<String, JsonNode> byId(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        Map<String, JsonNode> map = new LinkedHashMap<>();
        page.json().path("items").valueStream().forEach(i -> map.put(i.path("id").asString(), i));
        return map;
    }

    private static List<String> types(JsonNode item) {
        return item.path("conflicts").valueStream().map(c -> c.path("type").asString()).toList();
    }
}
