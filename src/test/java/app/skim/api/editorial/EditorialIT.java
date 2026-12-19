package app.skim.api.editorial;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.catalog.ProductGender;
import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.BinaryResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Products;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Inspirations (ADR 0021) : rédaction et publication par l'équipe, lecture par les abonnés, images. */
class EditorialIT extends IntegrationTest {

    private static final String STAFF = "/api/v1/editorial/inspirations";
    private static final String PUBLISHED = "/api/v1/inspirations";
    /** Début d'un JPEG : la signature suffit, l'image n'est pas décodée. */
    private static final byte[] JPEG = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 16, 'J', 'F', 'I', 'F', 0};

    @Test
    void theTeamPublishesAndASubscriberReadsWithTheProductsOfHisProfile() {
        Products products = products();
        UUID women = products.product("Robe " + products.token()).gender(ProductGender.WOMEN).sizes("M").create();
        UUID men = products.product("Chemise " + products.token()).gender(ProductGender.MEN).sizes("M").create();
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");

        ApiResponse created = lea.client().post(STAFF).json(input("L'hiver en capsule", List.of(men, women))).send();
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        String id = created.json().path("id").asString();
        assertThat(created.json().path("status").asString()).isEqualTo("DRAFT");
        assertThat(created.json().path("imageUrl").isNull()).isTrue();
        assertThat(ids(created.json().path("products"))).containsExactly(men.toString(), women.toString());

        ApiResponse withImage = lea.client().put(STAFF + "/" + id + "/image").bytes(JPEG, "image/jpeg").send();
        assertThat(withImage.status()).as(withImage.body()).isEqualTo(200);
        String staffImageUrl = withImage.json().path("imageUrl").asString();
        assertThat(staffImageUrl).startsWith(STAFF + "/" + id + "/image?v=");
        assertThat(lea.client().put(STAFF + "/" + id + "/publication").send().json().path("status").asString()).isEqualTo("PUBLISHED");

        TestUser ines = newOnboardedSubscriber("Inès", Quiz.defaults().gender("FEMALE"));
        assertThat(ids(ines.client().get(PUBLISHED + "?size=100").send().json().path("items"))).contains(id);
        ApiResponse read = ines.client().get(PUBLISHED + "/" + id).send();
        assertThat(read.status()).as(read.body()).isEqualTo(200);
        // L'article homme est retiré pour un profil femme.
        assertThat(ids(read.json().path("products"))).containsExactly(women.toString());

        BinaryResponse image = ines.client().get(read.json().path("imageUrl").asString()).sendForBytes();
        assertThat(image.status()).isEqualTo(200);
        assertThat(image.body()).isEqualTo(JPEG);
        assertThat(image.header("Content-Type")).contains("image/jpeg");
        assertThat(image.header("Cache-Control").orElseThrow()).contains("immutable");
        assertThat(image.header("Content-Security-Policy").orElseThrow()).contains("sandbox");
    }

    @Test
    void aDraftIsInvisibleToSubscribers() {
        TestUser sacha = newStaff(UserRole.CURATOR, "Sacha");
        String id = draftWithImage(sacha);
        TestUser rose = newSubscriber("Rose");

        assertThat(ids(rose.client().get(PUBLISHED + "?size=100").send().json().path("items"))).doesNotContain(id);
        assertThat(rose.client().get(PUBLISHED + "/" + id).send().status()).isEqualTo(404);
        assertThat(rose.client().get(PUBLISHED + "/" + id + "/image").sendForBytes().status()).isEqualTo(404);
        assertThat(sacha.client().get(STAFF + "/" + id + "/image").sendForBytes().status()).isEqualTo(200);

        // Publiée puis dépubliée : de nouveau invisible.
        sacha.client().put(STAFF + "/" + id + "/publication").send();
        assertThat(rose.client().get(PUBLISHED + "/" + id).send().status()).isEqualTo(200);
        ApiResponse unpublished = sacha.client().delete(STAFF + "/" + id + "/publication").send();
        assertThat(unpublished.json().path("status").asString()).isEqualTo("DRAFT");
        assertThat(unpublished.json().path("publishedAt").isNull()).isTrue();
        assertThat(rose.client().get(PUBLISHED + "/" + id).send().status()).isEqualTo(404);
    }

    @Test
    void anInspirationIsPublishedOnlyWithAnImage() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        String id = admin.client().post(STAFF).json(input("Sans image", List.of())).send().json().path("id").asString();

        ApiResponse refused = admin.client().put(STAFF + "/" + id + "/publication").send();
        assertThat(refused.status()).isEqualTo(409);
        assertThat(refused.problemCode()).isEqualTo("INSPIRATION_IMAGE_MISSING");
    }

    @Test
    void anImageMustMatchItsDeclaredType() {
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");
        String id = lea.client().post(STAFF).json(input("Image", List.of())).send().json().path("id").asString();

        ApiResponse refused = lea.client().put(STAFF + "/" + id + "/image").bytes(JPEG, "image/png").send();
        assertThat(refused.status()).isEqualTo(400);
        assertThat(refused.problemCode()).isEqualTo("INVALID_INPUT");
        assertThat(lea.client().get(STAFF + "/" + id).send().json().path("imageUrl").isNull()).isTrue();
    }

    @Test
    void textsAndProductsAreValidated() {
        UUID product = products().product("Pull").create();
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");

        assertThat(lea.client().post(STAFF).json(input("  ", List.of())).send().status()).isEqualTo(400);
        assertThat(lea.client().post(STAFF).json(input("Doublon", List.of(product, product))).send().status()).isEqualTo(400);
        assertThat(lea.client().post(STAFF).json(input("Inconnu", List.of(UUID.randomUUID()))).send().status()).isEqualTo(400);

        String id = lea.client().post(STAFF).json(input("  Titre  ", List.of(product))).send().json().path("id").asString();
        ApiResponse updated = lea.client().put(STAFF + "/" + id).json(input("Nouveau titre", List.of())).send();
        assertThat(updated.json().path("title").asString()).isEqualTo("Nouveau titre");
        assertThat(updated.json().path("products").size()).isZero();
        assertThat(lea.client().put(STAFF + "/" + UUID.randomUUID()).json(input("x", List.of())).send().status()).isEqualTo(404);
    }

    @Test
    void theTeamSearchesTheWholeCatalogue() {
        Products products = products();
        UUID women = products.product("Jupe " + products.token()).gender(ProductGender.WOMEN).create();
        UUID men = products.product("Veste " + products.token()).gender(ProductGender.MEN).create();
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");

        ApiResponse found = lea.client().get("/api/v1/editorial/products?q=" + products.token()).send();
        assertThat(found.status()).as(found.body()).isEqualTo(200);
        assertThat(ids(found.json().path("items"))).containsExactlyInAnyOrder(women.toString(), men.toString());
    }

    @Test
    void routesAreClosedByRole() {
        TestUser rose = newSubscriber("Rose");
        TestUser lea = newStaff(UserRole.CURATOR, "Léa");
        String id = draftWithImage(lea);

        assertThat(rose.client().get(STAFF).send().status()).isEqualTo(403);
        assertThat(rose.client().get(STAFF + "/" + id + "/image").sendForBytes().status()).isEqualTo(403);
        assertThat(rose.client().get("/api/v1/editorial/products").send().status()).isEqualTo(403);
        assertThat(lea.client().get(PUBLISHED).send().status()).isEqualTo(403);
        assertThat(newClient().get(PUBLISHED).send().status()).isEqualTo(401);
        assertThat(lea.client().post(STAFF).json(input("Sans CSRF", List.of())).withoutCsrf().send().status()).isEqualTo(403);
    }

    private String draftWithImage(TestUser staff) {
        String id = staff.client().post(STAFF).json(input("Brouillon", List.of())).send().json().path("id").asString();
        assertThat(staff.client().put(STAFF + "/" + id + "/image").bytes(JPEG, "image/jpeg").send().status()).isEqualTo(200);
        return id;
    }

    private static Map<String, Object> input(String title, List<UUID> productIds) {
        return Map.of("title", title, "excerpt", "Chapô", "body", "Texte.", "productIds", productIds);
    }

    private static List<String> ids(JsonNode items) {
        List<String> ids = new ArrayList<>();
        items.forEach(item -> ids.add(item.path("id").asString()));
        return ids;
    }
}
