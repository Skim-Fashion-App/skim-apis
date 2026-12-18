package app.skim.api.occasions;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.catalog.ProductGender;
import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.BinaryResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Demandes sur occasion (ADR 0022) : envoi par l'abonné Premium, réponse par l'équipe de son périmètre. */
class OccasionsIT extends IntegrationTest {

    private static final String MINE = "/api/v1/occasions";
    private static final String STAFF = "/api/v1/curation/occasions";
    /** Début d'un JPEG : la signature suffit, l'image n'est pas décodée. */
    private static final byte[] JPEG = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 16, 'J', 'F', 'I', 'F', 0};

    @Test
    void aPremiumSubscriberSendsARequestWithPhotos() {
        CurationWorld w = curationWorld();

        ApiResponse created = w.ines().client().post(MINE).json(input("WEDDING", 30, 25000, "Mariage de ma sœur, en plein air.")).send();
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        String id = created.json().path("id").asString();
        assertThat(created.json().path("status").asString()).isEqualTo("PENDING");
        assertThat(created.json().path("response").isNull()).isTrue();
        assertThat(created.json().path("photos").size()).isZero();

        ApiResponse withPhoto = w.ines().client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send();
        assertThat(withPhoto.status()).as(withPhoto.body()).isEqualTo(201);
        String photoUrl = withPhoto.json().path("photos").get(0).path("url").asString();
        assertThat(photoUrl).startsWith(MINE + "/" + id + "/photos/");

        BinaryResponse photo = w.ines().client().get(photoUrl).sendForBytes();
        assertThat(photo.status()).isEqualTo(200);
        assertThat(photo.body()).isEqualTo(JPEG);
        assertThat(photo.header("Content-Security-Policy").orElseThrow()).contains("sandbox");

        ApiResponse list = w.ines().client().get(MINE).send();
        assertThat(ids(list.json().path("items"))).containsExactly(id);
        assertThat(w.ines().client().get(MINE + "/" + id).send().json().path("description").asString())
                .isEqualTo("Mariage de ma sœur, en plein air.");
    }

    @Test
    void aFreeAccountIsInvitedToGoPremium() {
        TestUser rose = newOnboardedSubscriber("Rose", app.skim.api.support.Quiz.defaults());

        ApiResponse refused = rose.client().post(MINE).json(input("PARTY", 10, 5000, "Une soirée entre amis.")).send();
        assertThat(refused.status()).isEqualTo(403);
        assertThat(refused.problemCode()).isEqualTo("PREMIUM_REQUIRED");
        assertThat(rose.client().get(MINE).send().problemCode()).isEqualTo("PREMIUM_REQUIRED");
    }

    @Test
    void aRequestIsVisibleOnlyToItsAuthorAndToTheTeamInScope() {
        CurationWorld w = curationWorld();
        String id = requestWithPhoto(w.ines());
        String photoId = w.ines().client().get(MINE + "/" + id).send().json().path("photos").get(0).path("id").asString();
        TestUser other = newOnboardedSubscriber("Malik", app.skim.api.support.Quiz.defaults());
        makePremium(w.admin(), other);

        // Un autre abonné, même avec l'identifiant : 404.
        assertThat(other.client().get(MINE + "/" + id).send().status()).isEqualTo(404);
        assertThat(other.client().get(MINE + "/" + id + "/photos/" + photoId).sendForBytes().status()).isEqualTo(404);
        assertThat(other.client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send().status()).isEqualTo(404);
        assertThat(ids(other.client().get(MINE).send().json().path("items"))).doesNotContain(id);

        // Sacha n'a pas Inès dans son périmètre : 404 et liste sans la demande.
        assertThat(ids(w.sacha().client().get(STAFF + "?size=100").send().json().path("items"))).doesNotContain(id);
        assertThat(w.sacha().client().get(STAFF + "/" + id).send().status()).isEqualTo(404);
        assertThat(w.sacha().client().get(STAFF + "/" + id + "/photos/" + photoId).sendForBytes().status()).isEqualTo(404);
        assertThat(w.sacha().client().put(STAFF + "/" + id + "/answer").json(answer("x", List.of())).send().status()).isEqualTo(404);

        // Léa (curatrice attribuée) et l'administrateur la voient, sans e-mail.
        ApiResponse seen = w.lea().client().get(STAFF + "/" + id).send();
        assertThat(seen.status()).as(seen.body()).isEqualTo(200);
        assertThat(seen.json().path("subscriberFirstName").asString()).isEqualTo("Ines");
        assertThat(seen.json().path("curatorName").asString()).isEqualTo("Lea");
        assertThat(seen.body()).doesNotContain(w.ines().email()).doesNotContain("\"email\"");
        assertThat(w.lea().client().get(seen.json().path("photos").get(0).path("url").asString()).sendForBytes().status()).isEqualTo(200);
        assertThat(ids(w.admin().client().get(STAFF + "?size=100").send().json().path("items"))).contains(id);
    }

    @Test
    void theCuratorAnswersOnceWithProductsVisibleToTheSubscriber() {
        CurationWorld w = curationWorld();
        UUID dress = w.products().product("Robe " + w.products().token()).gender(ProductGender.WOMEN).sizes("M").create();
        UUID bag = w.products().product("Sac " + w.products().token()).gender(ProductGender.UNISEX).create();
        UUID shirt = w.products().product("Chemise " + w.products().token()).gender(ProductGender.MEN).sizes("M").create();
        String id = requestWithPhoto(w.ines());

        // Un article homme n'est pas visible pour Inès : refusé.
        ApiResponse invisible = w.lea().client().put(STAFF + "/" + id + "/answer")
                .json(answer("Voici mes idées", List.of(option("Chic", List.of(shirt))))).send();
        assertThat(invisible.status()).isEqualTo(400);
        assertThat(w.lea().client().put(STAFF + "/" + id + "/answer")
                .json(answer("Voici", List.of(option("Doublon", List.of(dress, dress))))).send().status()).isEqualTo(400);
        assertThat(w.lea().client().put(STAFF + "/" + id + "/answer").json(answer("   ", List.of())).send().status()).isEqualTo(400);

        ApiResponse answered = w.lea().client().put(STAFF + "/" + id + "/answer")
                .json(answer("  Deux pistes pour le mariage.  ", List.of(option(" Chic ", List.of(dress, bag)), option("", List.of(bag)))))
                .send();
        assertThat(answered.status()).as(answered.body()).isEqualTo(200);
        assertThat(answered.json().path("status").asString()).isEqualTo("ANSWERED");

        ApiResponse read = w.ines().client().get(MINE + "/" + id).send();
        JsonNode response = read.json().path("response");
        assertThat(response.path("message").asString()).isEqualTo("Deux pistes pour le mariage.");
        assertThat(response.path("curatorName").asString()).isEqualTo("Lea");
        assertThat(response.path("options").get(0).path("title").asString()).isEqualTo("Chic");
        assertThat(ids(response.path("options").get(0).path("products"))).containsExactly(dress.toString(), bag.toString());
        assertThat(ids(response.path("options").get(1).path("products"))).containsExactly(bag.toString());

        // Une seule réponse, et plus de photo après la réponse.
        ApiResponse again = w.admin().client().put(STAFF + "/" + id + "/answer").json(answer("Autre", List.of())).send();
        assertThat(again.status()).isEqualTo(409);
        assertThat(again.problemCode()).isEqualTo("OCCASION_ALREADY_ANSWERED");
        ApiResponse photo = w.ines().client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send();
        assertThat(photo.status()).isEqualTo(409);
        assertThat(photo.problemCode()).isEqualTo("OCCASION_ALREADY_ANSWERED");
    }

    @Test
    void theTeamSeesPendingRequestsFirstByOccasionDate() {
        CurationWorld w = curationWorld();
        String later = create(w.ines(), 40);
        String sooner = create(w.ines(), 5);
        String answered = create(w.ines(), 1);
        w.lea().client().put(STAFF + "/" + answered + "/answer").json(answer("Réponse", List.of())).send();

        List<String> all = ids(w.lea().client().get(STAFF + "?size=100").send().json().path("items"));
        assertThat(all).containsExactly(sooner, later, answered);
        assertThat(ids(w.lea().client().get(STAFF + "?status=PENDING&size=100").send().json().path("items"))).containsExactly(sooner, later);
        assertThat(ids(w.lea().client().get(STAFF + "?status=ANSWERED&size=100").send().json().path("items"))).containsExactly(answered);
    }

    @Test
    void requestsAndPhotosAreValidated() {
        CurationWorld w = curationWorld();
        TestUser ines = w.ines();

        assertThat(ines.client().post(MINE).json(input("WEDDING", 10, 5000, "   court   ")).send().status()).isEqualTo(400);
        assertThat(ines.client().post(MINE).json(input("WEDDING", -3, 5000, "Une date passée.")).send().status()).isEqualTo(400);
        assertThat(ines.client().post(MINE).json(input("WEDDING", 10, 0, "Un budget nul.")).send().status()).isEqualTo(400);
        assertThat(ines.client().post(MINE).json(input("FUNERAL", 10, 5000, "Un type inconnu.")).send().status()).isEqualTo(400);

        String id = create(ines, 10);
        assertThat(ines.client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/png").send().status()).isEqualTo(400);
        for (int i = 0; i < 5; i++) {
            assertThat(ines.client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send().status()).isEqualTo(201);
        }
        ApiResponse sixth = ines.client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send();
        assertThat(sixth.status()).isEqualTo(400);
        assertThat(ines.client().get(MINE + "/" + id).send().json().path("photos").size()).isEqualTo(5);
    }

    @Test
    void routesAreClosedByRole() {
        CurationWorld w = curationWorld();
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");

        assertThat(w.ines().client().get(STAFF).send().status()).isEqualTo(403);
        assertThat(lea.client().get(MINE).send().status()).isEqualTo(403);
        assertThat(newClient().get(MINE).send().status()).isEqualTo(401);
        assertThat(w.ines().client().post(MINE).json(input("PARTY", 5, 5000, "Sans jeton CSRF.")).withoutCsrf().send().status())
                .isEqualTo(403);
    }

    private String requestWithPhoto(TestUser subscriber) {
        String id = create(subscriber, 20);
        assertThat(subscriber.client().post(MINE + "/" + id + "/photos").bytes(JPEG, "image/jpeg").send().status()).isEqualTo(201);
        return id;
    }

    private String create(TestUser subscriber, int inDays) {
        ApiResponse created = subscriber.client().post(MINE).json(input("PARTY", inDays, 15000, "Une soirée à préparer.")).send();
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        return created.json().path("id").asString();
    }

    private static Map<String, Object> input(String type, int inDays, int budget, String description) {
        return Map.of("type", type, "date", LocalDate.now(ZoneOffset.UTC).plusDays(inDays).toString(), "budget", budget,
                "description", description);
    }

    private static Map<String, Object> answer(String message, List<Map<String, Object>> options) {
        return Map.of("message", message, "options", options);
    }

    private static Map<String, Object> option(String title, List<UUID> productIds) {
        return Map.of("title", title, "productIds", productIds);
    }

    private static List<String> ids(JsonNode items) {
        List<String> ids = new ArrayList<>();
        items.forEach(item -> ids.add(item.path("id").asString()));
        return ids;
    }
}
