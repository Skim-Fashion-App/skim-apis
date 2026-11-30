package app.skim.api.profile;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** Profil de style et quiz (ADR 0011). */
class ProfileIT extends IntegrationTest {

    @Test
    void aNewSubscriberHasAnEmptyProfile() {
        ApiResponse profile = newSubscriber("Nora").client().get("/api/v1/me/profile").send();
        assertThat(profile.status()).isEqualTo(200);
        assertThat(profile.json().path("onboardingStep").asInt()).isZero();
        assertThat(profile.json().path("morphology").isNull()).isTrue();
        assertThat(profile.json().path("brands").isNull()).isTrue();
    }

    @Test
    void theSevenStepsInOrderThenCompletion() {
        TestUser user = newSubscriber("Ines");
        int step = 0;
        for (Map.Entry<String, Object> section : Quiz.defaults().steps()) {
            ApiResponse saved = user.client().put(section.getKey()).json(section.getValue()).send();
            assertThat(saved.status()).as(saved.body()).isEqualTo(200);
            assertThat(saved.json().path("onboardingStep").asInt()).isEqualTo(++step);
        }
        ApiResponse me = user.client().post("/api/v1/me/profile/onboarding-completion").send();
        assertThat(me.status()).isEqualTo(200);
        assertThat(me.json().path("onboardingCompleted").asBoolean()).isTrue();

        ApiResponse profile = user.client().get("/api/v1/me/profile").send();
        assertThat(profile.json().path("sizes").path("tops").valueStream().map(n -> n.asString())).containsExactly("S", "M");
        assertThat(profile.json().path("lifestyle").path("NIGHT_OUT").asInt()).isEqualTo(10);
        assertThat(profile.json().path("budget").path("monthlyByCategory").path("TOPS").asInt()).isEqualTo(8000);
        assertThat(profile.json().path("brands").path("behavior").asString()).isEqualTo("PLANNED");
    }

    @Test
    void aStepCannotBeSkippedDuringTheQuiz() {
        TestUser user = newSubscriber("Malik");
        ApiResponse sizes = user.client().put("/api/v1/me/profile/sizes")
                .json(Map.of("tops", List.of("L"), "bottoms", List.of("L"), "shoes", List.of(43)))
                .send();
        assertThat(sizes.status()).isEqualTo(409);
        assertThat(sizes.problemCode()).isEqualTo("STEP_OUT_OF_ORDER");
    }

    @Test
    void anEarlierStepCanBeSavedAgainDuringTheQuiz() {
        TestUser user = newSubscriber("Jeanne");
        List<Map.Entry<String, Object>> steps = Quiz.defaults().steps();
        user.client().put(steps.get(0).getKey()).json(steps.get(0).getValue()).send();
        user.client().put(steps.get(1).getKey()).json(steps.get(1).getValue()).send();
        ApiResponse again = user.client().put(steps.get(0).getKey()).json(steps.get(0).getValue()).send();
        assertThat(again.status()).isEqualTo(200);
        assertThat(again.json().path("onboardingStep").asInt()).isEqualTo(2);
    }

    @Test
    void completionRequiresTheSevenSteps() {
        TestUser user = newSubscriber("Hugo");
        Map.Entry<String, Object> first = Quiz.defaults().steps().getFirst();
        user.client().put(first.getKey()).json(first.getValue()).send();
        ApiResponse completed = user.client().post("/api/v1/me/profile/onboarding-completion").send();
        assertThat(completed.status()).isEqualTo(409);
        assertThat(completed.problemCode()).isEqualTo("ONBOARDING_INCOMPLETE");
    }

    @Test
    void afterCompletionSectionsCanBeEditedInAnyOrder() {
        TestUser user = newOnboardedSubscriber("Leonie", Quiz.defaults());
        ApiResponse brands = user.client().put("/api/v1/me/profile/brands")
                .json(Map.of("liked", List.of("Arket"), "avoided", List.of(), "behavior", "RARELY"))
                .send();
        assertThat(brands.status()).isEqualTo(200);
        ApiResponse morphology = user.client().put("/api/v1/me/profile/morphology")
                .json(Map.of("gender", "FEMALE", "heightCm", 170, "weightKg", 61))
                .send();
        assertThat(morphology.status()).isEqualTo(200);
        assertThat(morphology.json().path("brands").path("mainFrustration").isNull()).isTrue();
    }

    @Test
    void tastesRequireFiveRatedOutfitsKnownAndDisjoint() {
        TestUser user = reachStep(newSubscriber("Yanis"), 3);
        assertInvalid(user.client().put("/api/v1/me/profile/tastes")
                .json(Map.of("likedOutfitIds", List.of("o01", "o02"), "dislikedOutfitIds", List.of("o03"), "neverWorn", List.of()))
                .send());
        assertInvalid(user.client().put("/api/v1/me/profile/tastes")
                .json(Map.of("likedOutfitIds", List.of("o01", "o02", "o03"), "dislikedOutfitIds", List.of("o03", "o04"), "neverWorn", List.of()))
                .send());
        assertInvalid(user.client().put("/api/v1/me/profile/tastes")
                .json(Map.of("likedOutfitIds", List.of("o01", "o02", "o03", "zz9"), "dislikedOutfitIds", List.of("o04"), "neverWorn", List.of()))
                .send());
    }

    @Test
    void lifestyleSharesAreTensSummingToAHundred() {
        TestUser user = reachStep(newSubscriber("Ambre"), 4);
        assertInvalid(user.client().put("/api/v1/me/profile/lifestyle")
                .json(Map.of("OFFICE", 50, "REMOTE", 30, "NIGHT_OUT", 10, "CASUAL_SPORT", 10, "STREETWEAR", 10)).send());
        assertInvalid(user.client().put("/api/v1/me/profile/lifestyle")
                .json(Map.of("OFFICE", 45, "REMOTE", 35, "NIGHT_OUT", 10, "CASUAL_SPORT", 10, "STREETWEAR", 0)).send());
    }

    @Test
    void budgetRejectsCategoriesHiddenForTheProfile() {
        TestUser user = newSubscriber("Lucas");
        List<Map.Entry<String, Object>> steps = Quiz.defaults().gender("MALE").steps();
        for (int i = 0; i < 5; i++) {
            user.client().put(steps.get(i).getKey()).json(steps.get(i).getValue()).send();
        }
        assertInvalid(user.client().put("/api/v1/me/profile/budget")
                .json(Map.of("barriers", List.of(), "monthlyByCategory", Map.of("TOPS", 5000, "DRESSES", 4000))).send());
        assertThat(user.client().put("/api/v1/me/profile/budget")
                .json(Map.of("barriers", List.of(), "monthlyByCategory", Map.of("TOPS", 5000))).send().status()).isEqualTo(200);
    }

    @Test
    void sizesAreValidated() {
        TestUser user = reachStep(newSubscriber("Sarah"), 1);
        assertInvalid(user.client().put("/api/v1/me/profile/sizes")
                .json(Map.of("tops", List.of(), "bottoms", List.of("S"), "shoes", List.of(38))).send());
        assertInvalid(user.client().put("/api/v1/me/profile/sizes")
                .json(Map.of("tops", List.of("S"), "bottoms", List.of("S"), "shoes", List.of(50))).send());
    }

    @Test
    void brandsAreDeduplicatedWithoutRegardToCase() {
        TestUser user = reachStep(newSubscriber("Lina"), 6);
        ApiResponse saved = user.client().put("/api/v1/me/profile/brands")
                .json(Map.of("liked", List.of("COS", " cos ", "Arket"), "avoided", List.of("Zara")))
                .send();
        assertThat(saved.status()).isEqualTo(200);
        assertThat(saved.json().path("brands").path("liked").valueStream().map(n -> n.asString())).containsExactly("COS", "Arket");
    }

    @Test
    void shippingAddress() {
        TestUser user = newSubscriber("Theo");
        assertThat(user.client().get("/api/v1/me/shipping-address").send().status()).isEqualTo(204);
        Map<String, Object> address = Map.of("fullName", "Théo Martin", "line1", "12 rue des Lilas", "postalCode", "75011", "city", "Paris");
        ApiResponse saved = user.client().put("/api/v1/me/shipping-address").json(address).send();
        assertThat(saved.status()).isEqualTo(200);
        assertThat(saved.json().path("line2").isNull()).isTrue();
        ApiResponse read = user.client().get("/api/v1/me/shipping-address").send();
        assertThat(read.json().path("city").asString()).isEqualTo("Paris");
        assertInvalid(user.client().put("/api/v1/me/shipping-address")
                .json(Map.of("fullName", "Théo", "line1", "12 rue", "postalCode", "7501", "city", "Paris")).send());
    }

    @Test
    void preferencesChangeTheLanguageForAnyRole() {
        ApiResponse subscriber = newSubscriber("Manon").client().put("/api/v1/me/preferences").json(Map.of("language", "en")).send();
        assertThat(subscriber.json().path("language").asString()).isEqualTo("en");
        ApiResponse curator = newStaff(UserRole.CURATOR, "Lea").client().put("/api/v1/me/preferences").json(Map.of("language", "en")).send();
        assertThat(curator.status()).isEqualTo(200);
        assertThat(curator.json().path("role").asString()).isEqualTo("CURATOR");
    }

    @Test
    void quizReferenceData() {
        TestUser user = newSubscriber("Adam");
        ApiResponse outfits = user.client().get("/api/v1/quiz/outfits").send();
        assertThat(outfits.json().size()).isEqualTo(20);
        assertThat(outfits.json().get(0).path("imageUrl").asString()).isEqualTo("/mock/outfits/o01.svg");
        ApiResponse brands = user.client().get("/api/v1/quiz/brand-suggestions").send();
        assertThat(brands.json().valueStream().map(n -> n.asString())).contains("Zara", "Uniqlo", "Kiabi");
    }

    // ───── Sécurité ─────

    @Test
    void eachSubscriberOnlyEverSeesTheirOwnProfile() {
        TestUser ines = newOnboardedSubscriber("Ines", Quiz.defaults().avoidedBrands("Bershka"));
        TestUser other = newSubscriber("Chloe");
        ApiResponse otherProfile = other.client().get("/api/v1/me/profile?userId=" + ines.id())
                .header("X-User-Id", ines.id().toString()).send();
        assertThat(otherProfile.json().path("onboardingStep").asInt()).isZero();
        assertThat(otherProfile.body()).doesNotContain("Bershka");
    }

    @Test
    void staffCannotUseSubscriberProfileRoutes() {
        TestUser curator = newStaff(UserRole.CURATOR, "Sacha");
        ApiResponse profile = curator.client().get("/api/v1/me/profile").send();
        assertThat(profile.status()).isEqualTo(403);
        assertThat(profile.problemCode()).isEqualTo("FORBIDDEN");
        assertThat(curator.client().get("/api/v1/me/shipping-address").send().status()).isEqualTo(403);
    }

    @Test
    void routesRequireASessionAndCsrf() {
        assertThat(newClient().get("/api/v1/me/profile").send().status()).isEqualTo(401);
        assertThat(newClient().get("/api/v1/quiz/outfits").send().status()).isEqualTo(401);
        TestUser user = newSubscriber("Rayan");
        ApiResponse noCsrf = user.client().put("/api/v1/me/profile/morphology")
                .json(Map.of("gender", "MALE", "heightCm", 180, "weightKg", 75)).withoutCsrf().send();
        assertThat(noCsrf.status()).isEqualTo(403);
        assertThat(noCsrf.problemCode()).isEqualTo("CSRF_INVALID");
    }

    private TestUser reachStep(TestUser user, int step) {
        List<Map.Entry<String, Object>> steps = Quiz.defaults().steps();
        for (int i = 0; i < step; i++) {
            assertThat(user.client().put(steps.get(i).getKey()).json(steps.get(i).getValue()).send().status()).isEqualTo(200);
        }
        return user;
    }

    private static void assertInvalid(ApiResponse response) {
        assertThat(response.status()).as(response.body()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("INVALID_INPUT");
    }
}
