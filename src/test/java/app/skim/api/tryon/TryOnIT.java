package app.skim.api.tryon;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.catalog.ProductGender;
import app.skim.api.shared.Category;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Essayage virtuel (ADR 0025) : quota par forfait, articles éligibles, photo contrôlée, isolement. */
class TryOnIT extends IntegrationTest {

    private static final String QUOTA = "/api/v1/try-on/quota";
    private static final byte[] JPEG = {(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 16, 'J', 'F', 'I', 'F', 0};

    @Test
    void aFreeSubscriberHasThreeTryOnsForLife() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        UUID top = products().product("Top").create();

        JsonNode quota = rose.client().get(QUOTA).send().json();
        assertThat(quota.path("period").asString()).isEqualTo("LIFETIME");
        assertThat(quota.path("limit").asInt()).isEqualTo(3);
        assertThat(quota.path("remaining").asInt()).isEqualTo(3);
        assertThat(quota.path("resetsAt").isNull()).isTrue();

        for (int remaining = 2; remaining >= 0; remaining--) {
            ApiResponse tried = tryOn(rose, top);
            assertThat(tried.status()).as(tried.body()).isEqualTo(201);
            assertThat(tried.json().path("productId").asString()).isEqualTo(top.toString());
            assertThat(tried.json().path("imageUrl").asString()).isEqualTo("/mock/products/test.svg");
            assertThat(tried.json().path("quota").path("remaining").asInt()).isEqualTo(remaining);
        }

        ApiResponse exhausted = tryOn(rose, top);
        assertThat(exhausted.status()).isEqualTo(429);
        assertThat(exhausted.problemCode()).isEqualTo("TRY_ON_QUOTA_EXCEEDED");
        assertThat(rose.client().get(QUOTA).send().json().path("used").asInt()).isEqualTo(3);
    }

    @Test
    void aPremiumSubscriberHasFifteenTryOnsPerCalendarMonth() {
        CurationWorld w = curationWorld();
        UUID dress = products().product("Robe").category(Category.DRESSES).create();

        JsonNode quota = w.ines().client().get(QUOTA).send().json();
        LocalDate nextMonth = LocalDate.now(ZoneOffset.UTC).withDayOfMonth(1).plusMonths(1);
        assertThat(quota.path("period").asString()).isEqualTo("MONTH");
        assertThat(quota.path("limit").asInt()).isEqualTo(15);
        assertThat(quota.path("resetsAt").asString()).startsWith(nextMonth + "T00:00");

        for (int i = 0; i < 15; i++) {
            assertThat(tryOn(w.ines(), dress).status()).isEqualTo(201);
        }
        assertThat(tryOn(w.ines(), dress).problemCode()).isEqualTo("TRY_ON_QUOTA_EXCEEDED");
    }

    @Test
    void refusedTryOnsDoNotUseTheQuota() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        UUID scarf = products().product("Écharpe").category(Category.ACCESSORIES).create();
        UUID menOnly = products().product("Chemise").gender(ProductGender.MEN).create();
        UUID top = products().product("Top").create();

        ApiResponse notEligible = tryOn(rose, scarf);
        assertThat(notEligible.status()).isEqualTo(422);
        assertThat(notEligible.problemCode()).isEqualTo("NOT_TRY_ON_ELIGIBLE");
        assertThat(tryOn(rose, menOnly).status()).isEqualTo(404);
        assertThat(tryOn(rose, UUID.randomUUID()).status()).isEqualTo(404);
        // Contenu JPEG annoncé PNG : refusé avant tout décompte.
        assertThat(rose.client().post(path(top)).bytes(JPEG, "image/png").send().status()).isEqualTo(400);

        assertThat(rose.client().get(QUOTA).send().json().path("used").asInt()).isZero();
    }

    @Test
    void onlySubscribersTryOnAndEachHasTheirOwnQuota() {
        CurationWorld w = curationWorld();
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        TestUser theo = newOnboardedSubscriber("Théo", Quiz.defaults());
        UUID top = products().product("Top").create();

        assertThat(tryOn(rose, top).status()).isEqualTo(201);
        assertThat(theo.client().get(QUOTA).send().json().path("used").asInt()).isZero();

        // L'équipe n'essaie pas ; sans session : 401 ; sans jeton CSRF : 403, sans décompte.
        assertThat(w.lea().client().get(QUOTA).send().status()).isEqualTo(403);
        assertThat(tryOn(w.admin(), top).status()).isEqualTo(403);
        assertThat(newClient().get(QUOTA).send().status()).isEqualTo(401);
        assertThat(rose.client().post(path(top)).bytes(JPEG, "image/jpeg").withoutCsrf().send().status()).isEqualTo(403);
        assertThat(rose.client().get(QUOTA).send().json().path("used").asInt()).isEqualTo(1);
    }

    private static String path(UUID productId) {
        return "/api/v1/try-on/products/" + productId;
    }

    private static ApiResponse tryOn(TestUser user, UUID productId) {
        return user.client().post(path(productId)).bytes(JPEG, "image/jpeg").send();
    }
}
