package app.skim.api;

import static app.skim.api.support.RecordingEmailSender.tokenIn;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Products;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/**
 * Les cinq parcours des critères de fin, enchaînés comme dans la vie réelle, uniquement par l'API :
 * 1. inscription → quiz → catalogue filtré sur les tailles → fiche article ;
 * 2. administrateur : attribution d'un abonné Premium à un curateur ;
 * 3. curateur : composition avec conflits signalés → publication refusée puis corrigée → publication ;
 * 4. abonné : drop en cours → retrait d'un article → historique ;
 * 5. curateur : historique de l'abonné, avec l'article retiré, sans jamais voir son e-mail.
 */
class JourneysIT extends IntegrationTest {

    @Test
    void theFiveJourneys() {
        Products catalog = products();
        UUID pull = catalog.product("Pull en maille torsadée").brand("Weekday").price(4999).sizes("XS", "S", "M", "L").create();
        UUID jean = catalog.product("Jean ultra stretch").category(Category.BOTTOMS).brand("Uniqlo").price(3990).sizes("S", "-M").create();
        UUID hoodie = catalog.product("Sweat à capuche").brand("Collusion").garments(GarmentType.HOODIE).price(3499).create();
        UUID chemise = catalog.product("Chemise en lin").brand("ASOS DESIGN").price(3299).sizes("-S", "-M", "L").create();
        UUID mocassins = catalog.product("Mocassins").category(Category.SHOES).brand("Topshop").price(5999).sizes("38", "-39").create();
        UUID robeHomme = catalog.product("Blazer homme").gender(app.skim.api.catalog.ProductGender.MEN).create();

        // ───── 1. Inscription → quiz → catalogue filtré → fiche article ─────
        ApiClient inesBrowser = newClient();
        inesBrowser.get("/api/v1/me").send(); // 401, dépose le cookie CSRF
        String inesEmail = uniqueEmail("ines");
        ApiResponse signedUp = inesBrowser.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Inès", "email", inesEmail, "password", PASSWORD)).send();
        assertThat(signedUp.status()).isEqualTo(201);
        TestUser ines = new TestUser(inesBrowser, UUID.fromString(signedUp.json().path("id").asString()), inesEmail, "Inès");
        completeQuiz(ines, Quiz.defaults().sizes(List.of("S", "M"), List.of("S"), List.of(38, 39)).neverWorn("HOODIE"));
        assertThat(inesBrowser.get("/api/v1/me").send().json().path("onboardingCompleted").asBoolean()).isTrue();

        ApiResponse list = inesBrowser.get("/api/v1/catalog/products?q=" + catalog.token()).send();
        List<String> visible = list.json().path("items").valueStream().map(p -> p.path("id").asString()).toList();
        assertThat(visible).contains(pull.toString(), jean.toString(), hoodie.toString(), mocassins.toString())
                .doesNotContain(chemise.toString(), robeHomme.toString());

        ApiResponse sheet = inesBrowser.get("/api/v1/catalog/products/" + jean).send();
        assertThat(sheet.json().path("profileSizes").valueStream().map(JsonNode::asString)).containsExactly("S");
        assertThat(sheet.json().path("variants").valueStream().map(v -> v.path("size").asString() + ":" + v.path("availability").asString()))
                .containsExactly("S:AVAILABLE", "M:UNAVAILABLE");

        // Gratuite, Inès n'a pas encore accès aux drops.
        assertThat(inesBrowser.get("/api/v1/drops/current").send().problemCode()).isEqualTo("PREMIUM_REQUIRED");

        // ───── 2. Administrateur : Premium et attribution à une curatrice ─────
        TestUser admin = newStaff(UserRole.ADMIN, "Cédric");
        String leaEmail = uniqueEmail("lea");
        assertThat(admin.client().post("/api/v1/admin/staff")
                .json(Map.of("email", leaEmail, "firstName", "Léa", "role", "CURATOR")).send().status()).isEqualTo(201);
        ApiClient leaBrowser = newClient();
        leaBrowser.get("/api/v1/auth/csrf").send();
        assertThat(leaBrowser.post("/api/v1/auth/password-reset/confirmation")
                .json(Map.of("token", tokenIn(emails.awaitEmail(leaEmail, 1)), "newPassword", "lea-passphrase-2026")).send().status())
                .isEqualTo(204);
        ApiResponse leaSignIn = leaBrowser.post("/api/v1/auth/sign-in").json(Map.of("email", leaEmail, "password", "lea-passphrase-2026")).send();
        UUID leaId = UUID.fromString(leaSignIn.json().path("id").asString());

        assertThat(admin.client().put("/api/v1/admin/subscribers/" + ines.id() + "/subscription")
                .json(Map.of("plan", "PREMIUM", "isTester", true)).send().json().path("plan").asString()).isEqualTo("PREMIUM");
        ApiResponse assigned = admin.client().put("/api/v1/admin/subscribers/" + ines.id() + "/curator").json(Map.of("curatorId", leaId)).send();
        assertThat(assigned.json().path("curatorName").asString()).isEqualTo("Léa");
        assertThat(inesBrowser.get("/api/v1/drops/current").send().problemCode()).isEqualTo("NO_PUBLISHED_DROP");

        // ───── 3. Curatrice : conflits → publication refusée → corrigée → publiée ─────
        List<ApiResponse> curatorResponses = new ArrayList<>();
        String base = "/api/v1/curation/subscribers/" + ines.id();
        curatorResponses.add(leaBrowser.get("/api/v1/curation/subscribers").send());
        curatorResponses.add(leaBrowser.get(base).send());
        ApiResponse candidates = leaBrowser.get(base + "/catalog?onlyProfileSizes=false&q=" + catalog.token()).send();
        curatorResponses.add(candidates);
        Map<String, List<String>> conflicts = new HashMap<>();
        candidates.json().path("items").valueStream().forEach(p -> conflicts.put(p.path("id").asString(),
                p.path("conflicts").valueStream().map(c -> c.path("type").asString()).toList()));
        assertThat(conflicts.get(hoodie.toString())).containsExactly("NEVER_WORN");
        assertThat(conflicts.get(chemise.toString())).containsExactly("SIZE_UNAVAILABLE");

        ApiResponse draft = leaBrowser.put(base + "/draft").json(draftBody(null, items(
                pull, "Une maille structurée pour le bureau, douce pour le télétravail.",
                hoodie, "Je sais que vous n'en portez jamais : celui-ci est coupé comme un sweat classique.",
                chemise, "Le lin respire.",
                jean, ""))).send();
        curatorResponses.add(draft);
        assertThat(draft.json().path("items").get(1).path("conflicts").get(0).path("type").asString()).isEqualTo("NEVER_WORN");

        ApiResponse refused = leaBrowser.post(base + "/draft/publication")
                .json(Map.of("expectedVersion", draft.json().path("version").asLong())).send();
        curatorResponses.add(refused);
        assertThat(refused.status()).isEqualTo(422);
        assertThat(refused.json().path("issues").valueStream().map(i -> i.path("code").asString() + ":" + i.path("productId").asString()))
                .containsExactlyInAnyOrder("SIZE_UNAVAILABLE:" + chemise, "MISSING_EXPLANATION:" + jean);

        ApiResponse fixed = leaBrowser.put(base + "/draft").json(draftBody(draft.json().path("version").asLong(), items(
                pull, "Une maille structurée pour le bureau, douce pour le télétravail.",
                hoodie, "Je sais que vous n'en portez jamais : celui-ci est coupé comme un sweat classique.",
                jean, "Le jean stretch respecte votre taille non élastique sans ressembler à un legging.",
                mocassins, "Des mocassins à semelle épaisse : le 38 est disponible."))).send();
        curatorResponses.add(fixed);
        ApiResponse published = leaBrowser.post(base + "/draft/publication")
                .json(Map.of("expectedVersion", fixed.json().path("version").asLong())).send();
        curatorResponses.add(published);
        assertThat(published.status()).isEqualTo(200);
        UUID dropId = UUID.fromString(published.json().path("id").asString());

        // ───── 4. Abonnée : drop en cours → retrait → historique ─────
        ApiResponse current = inesBrowser.get("/api/v1/drops/current").send();
        assertThat(current.json().path("id").asString()).isEqualTo(dropId.toString());
        assertThat(current.json().path("curatorName").asString()).isEqualTo("Léa");
        assertThat(current.json().path("items").size()).isEqualTo(4);
        JsonNode hoodieItem = current.json().path("items").get(1);
        ApiResponse removed = inesBrowser.put("/api/v1/drops/" + dropId + "/items/" + hoodieItem.path("id").asString() + "/removal").send();
        assertThat(removed.json().path("items").get(1).path("status").asString()).isEqualTo("REMOVED");

        // La semaine suivante, un nouveau drop : le précédent passe dans l'historique, retrait compris.
        ApiResponse next = leaBrowser.put(base + "/draft").json(draftBody(null, items(pull, "Le pull, dans une autre couleur."))).send();
        leaBrowser.post(base + "/draft/publication").json(Map.of("expectedVersion", next.json().path("version").asLong())).send();
        ApiResponse history = inesBrowser.get("/api/v1/drops").send();
        assertThat(history.json().path("items").get(0).path("id").asString()).isEqualTo(dropId.toString());
        assertThat(history.json().path("items").get(0).path("removedCount").asInt()).isEqualTo(1);
        assertThat(inesBrowser.get("/api/v1/drops/" + dropId).send().json().path("items").get(1).path("status").asString())
                .isEqualTo("REMOVED");

        // ───── 5. Curatrice : historique avec l'article retiré, sans l'e-mail ─────
        ApiResponse curatorHistory = leaBrowser.get(base + "/drops").send();
        curatorResponses.add(curatorHistory);
        assertThat(curatorHistory.json().path("items").get(1).path("removedCount").asInt()).isEqualTo(1);
        ApiResponse curatorDrop = leaBrowser.get(base + "/drops/" + dropId).send();
        curatorResponses.add(curatorDrop);
        assertThat(curatorDrop.json().path("items").get(1).path("removedBySubscriber").asBoolean()).isTrue();
        ApiResponse curatorSheet = leaBrowser.get(base).send();
        curatorResponses.add(curatorSheet);
        assertThat(curatorSheet.json().path("removedProducts").get(0).path("product").path("id").asString()).isEqualTo(hoodie.toString());
        // Le sweat déjà retiré est désormais signalé dans le catalogue proposé à la curatrice.
        ApiResponse after = leaBrowser.get(base + "/catalog?q=" + catalog.token()).send();
        curatorResponses.add(after);
        assertThat(after.json().path("items").valueStream().filter(p -> p.path("id").asString().equals(hoodie.toString()))
                .findFirst().orElseThrow().path("conflicts").valueStream().map(c -> c.path("type").asString()))
                .contains("PREVIOUSLY_REMOVED");

        assertThat(curatorResponses).allSatisfy(r -> assertThat(r.body()).doesNotContain(inesEmail, "@", "\"email\""));
    }

    private static Map<UUID, String> items(Object... pairs) {
        Map<UUID, String> map = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) {
            map.put((UUID) pairs[i], (String) pairs[i + 1]);
        }
        return map;
    }

    private static Map<String, Object> draftBody(Long version, Map<UUID, String> items) {
        List<Map<String, Object>> list = new ArrayList<>();
        items.forEach((id, explanation) -> list.add(Map.of("productId", id, "explanation", explanation)));
        Map<String, Object> body = new HashMap<>();
        body.put("intro", "Cette semaine, des matières qui tiennent la journée.");
        body.put("items", list);
        body.put("expectedVersion", version);
        return body;
    }
}
