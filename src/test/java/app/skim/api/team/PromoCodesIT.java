package app.skim.api.team;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import app.skim.api.catalog.Retailer;
import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import app.skim.api.team.internal.PromoCodeService;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import tools.jackson.databind.JsonNode;

/** Codes promo (ADR 0029) : création par un administrateur, utilisation par l'abonné, limites, fin des avantages. */
class PromoCodesIT extends IntegrationTest {

    private static final String ADMIN_CODES = "/api/v1/admin/promo-codes";
    private static final String REDEEM = "/api/v1/me/promo-code-redemptions";

    @Autowired
    private JdbcClient jdbc;

    @Autowired
    private PromoCodeService promoCodes;

    // ───── Administration ─────

    @Test
    void anAdminCreatesListsAndDeactivatesCodes() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        String code = uniqueCode();

        ApiResponse created = create(admin, Map.of("code", code.toLowerCase(), "kind", "FEATURES",
                "features", List.of("TRY_ON", "DROPS"), "durationMonths", 3, "maxRedemptions", 50, "signUpOnly", true));
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        JsonNode promo = created.json();
        assertThat(promo.path("code").asString()).isEqualTo(code);
        assertThat(texts(promo.path("features"))).containsExactly("DROPS", "TRY_ON");
        assertThat(promo.path("active").asBoolean()).isTrue();
        assertThat(promo.path("signUpOnly").asBoolean()).isTrue();
        assertThat(promo.path("maxRedemptions").asInt()).isEqualTo(50);
        assertThat(promo.path("expiresAt").isNull()).isTrue();
        assertThat(promo.path("redemptionCount").asInt()).isZero();

        // Unicité sans tenir compte de la casse.
        ApiResponse duplicate = create(admin, premiumCode(code.toLowerCase(), 1));
        assertThat(duplicate.status()).isEqualTo(409);
        assertThat(duplicate.problemCode()).isEqualTo("PROMO_CODE_ALREADY_EXISTS");

        String id = promo.path("id").asString();
        assertThat(ids(admin.client().get(ADMIN_CODES + "?size=100").send())).contains(id);

        ApiResponse deactivated = admin.client().put(ADMIN_CODES + "/" + id + "/status").json(Map.of("active", false)).send();
        assertThat(deactivated.status()).as(deactivated.body()).isEqualTo(200);
        assertThat(deactivated.json().path("active").asBoolean()).isFalse();
        assertThat(admin.client().put(ADMIN_CODES + "/" + UUID.randomUUID() + "/status").json(Map.of("active", false)).send()
                .status()).isEqualTo(404);
    }

    @Test
    void inconsistentCodesAreRefused() {
        TestUser admin = newStaff(UserRole.ADMIN, "Axel");
        assertInvalid(create(admin, Map.of("code", uniqueCode(), "kind", "FEATURES", "durationMonths", 1)), "features");
        assertInvalid(create(admin, Map.of("code", uniqueCode(), "kind", "PREMIUM", "features", List.of("DROPS"),
                "durationMonths", 1)), "features");
        assertInvalid(create(admin, Map.of("code", uniqueCode(), "kind", "PREMIUM", "durationMonths", 1,
                "expiresAt", "2020-01-01T00:00:00Z")), "expiresAt");
        assertThat(create(admin, Map.of("code", uniqueCode(), "kind", "PREMIUM", "durationMonths", 25)).status()).isEqualTo(400);
        assertThat(create(admin, Map.of("code", "un code", "kind", "PREMIUM", "durationMonths", 1)).status()).isEqualTo(400);
    }

    @Test
    void onlyAdminsManageCodesAndOnlySubscribersRedeemThem() {
        TestUser rose = newSubscriber("Rose");
        TestUser curator = newStaff(UserRole.CURATOR, "Lea");
        assertThat(rose.client().get(ADMIN_CODES).send().status()).isEqualTo(403);
        assertThat(curator.client().post(ADMIN_CODES).json(premiumCode(uniqueCode(), 1)).send().status()).isEqualTo(403);
        assertThat(curator.client().post(REDEEM).json(Map.of("code", "BIENVENUE")).send().status()).isEqualTo(403);
        assertThat(newClient().post(REDEEM).json(Map.of("code", "BIENVENUE")).withoutCsrf().send().status()).isEqualTo(403);
        ApiClient anonymous = newClient();
        anonymous.get("/api/v1/auth/csrf").send();
        assertThat(anonymous.post(REDEEM).json(Map.of("code", "BIENVENUE")).send().status()).isEqualTo(401);
        assertThat(rose.client().post(REDEEM).json(Map.of("code", "BIENVENUE")).withoutCsrf().send().status()).isEqualTo(403);
    }

    // ───── Utilisation ─────

    @Test
    void aPremiumCodeOffersPremiumAndIsExtendedByAnotherCode() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser rose = newSubscriber("Rose");
        String threeMonths = createdCode(admin, premiumCode(uniqueCode(), 3));
        String oneMonth = createdCode(admin, premiumCode(uniqueCode(), 1));
        assertThat(rose.client().get("/api/v1/drops/current").send().problemCode()).isEqualTo("PREMIUM_REQUIRED");

        ApiResponse redeemed = redeem(rose, threeMonths.toLowerCase());
        assertThat(redeemed.status()).as(redeemed.body()).isEqualTo(200);
        assertThat(redeemed.json().path("plan").asString()).isEqualTo("PREMIUM");
        assertThat(texts(redeemed.json().path("features"))).containsExactly("DROPS", "OCCASIONS", "TRY_ON", "NO_SERVICE_FEE");
        OffsetDateTime end = OffsetDateTime.parse(redeemed.json().path("premiumEndsAt").asString());
        assertThat(end).isCloseTo(OffsetDateTime.now(ZoneOffset.UTC).plusMonths(3), within(1, ChronoUnit.MINUTES));
        assertThat(rose.client().get("/api/v1/drops/current").send().problemCode()).isEqualTo("NO_PUBLISHED_DROP");

        // Un même code ne sert qu'une fois par compte.
        ApiResponse again = redeem(rose, threeMonths);
        assertThat(again.status()).isEqualTo(409);
        assertThat(again.problemCode()).isEqualTo("PROMO_CODE_ALREADY_USED");

        // Un second code prolonge à partir de la fin en cours.
        ApiResponse extended = redeem(rose, oneMonth);
        assertThat(OffsetDateTime.parse(extended.json().path("premiumEndsAt").asString())).isEqualTo(end.plusMonths(1));

        // L'administration voit un Premium offert, avec sa fin ; il n'est pas compté parmi les Premium payants.
        JsonNode adminView = admin.client().get("/api/v1/admin/subscribers/" + rose.id()).send().json();
        assertThat(adminView.path("plan").asString()).isEqualTo("PREMIUM");
        assertThat(OffsetDateTime.parse(adminView.path("premiumEndsAt").asString())).isEqualTo(end.plusMonths(1));

        // Un Premium attribué par un administrateur n'a pas de fin : un code ne s'y ajoute pas.
        makePremium(admin, rose);
        assertThat(rose.client().get("/api/v1/me").send().json().path("premiumEndsAt").isNull()).isTrue();
        ApiResponse alreadyPremium = redeem(rose, createdCode(admin, premiumCode(uniqueCode(), 1)));
        assertThat(alreadyPremium.status()).isEqualTo(409);
        assertThat(alreadyPremium.problemCode()).isEqualTo("ALREADY_PREMIUM");
        ApiResponse featuresToo = redeem(rose, createdCode(admin, featuresCode(List.of("TRY_ON"), 1)));
        assertThat(featuresToo.problemCode()).isEqualTo("ALREADY_PREMIUM");
    }

    @Test
    void aFeatureCodeUnlocksOnlyItsFeatures() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser theo = newOnboardedSubscriber("Theo", Quiz.defaults());
        String code = createdCode(admin, featuresCode(List.of("TRY_ON", "NO_SERVICE_FEE"), 2));
        assertThat(theo.client().get("/api/v1/try-on/quota").send().json().path("period").asString()).isEqualTo("LIFETIME");

        JsonNode me = redeem(theo, code).json();
        assertThat(me.path("plan").asString()).isEqualTo("FREE");
        assertThat(me.path("premiumEndsAt").isNull()).isTrue();
        assertThat(texts(me.path("features"))).containsExactly("TRY_ON", "NO_SERVICE_FEE");
        assertThat(me.path("featureGrants")).hasSize(2);
        OffsetDateTime end = OffsetDateTime.parse(me.path("featureGrants").get(0).path("endsAt").asString());
        assertThat(end).isCloseTo(OffsetDateTime.now(ZoneOffset.UTC).plusMonths(2), within(1, ChronoUnit.MINUTES));

        JsonNode quota = theo.client().get("/api/v1/try-on/quota").send().json();
        assertThat(quota.path("period").asString()).isEqualTo("MONTH");
        assertThat(quota.path("limit").asInt()).isEqualTo(15);

        UUID shirt = products().product("Chemise").retailer(Retailer.ZARA).price(1999).create();
        JsonNode cart = theo.client().post("/api/v1/cart/lines")
                .json(Map.of("productId", shirt, "size", "M", "source", "CATALOG")).send().json();
        assertThat(cart.path("serviceFee").asInt()).isZero();
        assertThat(cart.path("serviceFeeWaived").asBoolean()).isTrue();

        // Les autres fonctionnalités restent fermées.
        assertThat(theo.client().get("/api/v1/drops/current").send().problemCode()).isEqualTo("PREMIUM_REQUIRED");
        assertThat(theo.client().get("/api/v1/occasions").send().problemCode()).isEqualTo("PREMIUM_REQUIRED");

        // Le même avantage, par un autre code, est prolongé.
        JsonNode extended = redeem(theo, createdCode(admin, featuresCode(List.of("TRY_ON"), 1))).json();
        assertThat(grantEnd(extended, "TRY_ON")).isEqualTo(end.plusMonths(1));
        assertThat(grantEnd(extended, "NO_SERVICE_FEE")).isEqualTo(end);
    }

    @Test
    void dropsAndOccasionsCodesBringTheSubscriberIntoTheTeamScope() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser drops = newOnboardedSubscriber("Nina", Quiz.defaults());
        TestUser occasions = newOnboardedSubscriber("Omar", Quiz.defaults());
        TestUser free = newSubscriber("Fanny");

        // Un compte gratuit ne reçoit pas de curateur.
        assertThat(admin.client().put("/api/v1/admin/subscribers/" + free.id() + "/curator")
                .json(Map.of("curatorId", lea.id())).send().status()).isEqualTo(404);

        redeem(drops, createdCode(admin, featuresCode(List.of("DROPS"), 1)));
        redeem(occasions, createdCode(admin, featuresCode(List.of("OCCASIONS"), 1)));
        assignCurator(admin, drops, lea);
        assignCurator(admin, occasions, lea);

        assertThat(drops.client().get("/api/v1/drops/current").send().problemCode()).isEqualTo("NO_PUBLISHED_DROP");
        assertThat(occasions.client().get("/api/v1/occasions").send().status()).isEqualTo(200);

        // Curation des drops : l'abonné aux drops seulement.
        assertThat(lea.client().get("/api/v1/curation/subscribers/" + drops.id()).send().status()).isEqualTo(200);
        assertThat(lea.client().get("/api/v1/curation/subscribers/" + occasions.id()).send().status()).isEqualTo(404);
        List<String> curated = ids(lea.client().get("/api/v1/curation/subscribers?size=100").send());
        assertThat(curated).contains(drops.id().toString()).doesNotContain(occasions.id().toString());

        // Le drop de la semaine apparaît dans l'administration pour les drops seulement.
        assertThat(admin.client().get("/api/v1/admin/subscribers/" + drops.id()).send().json().path("weekDrop").isNull()).isFalse();
        assertThat(admin.client().get("/api/v1/admin/subscribers/" + occasions.id()).send().json().path("weekDrop").isNull())
                .isTrue();
    }

    @Test
    void codeLimitsAreEnforced() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser first = newSubscriber("Alice");
        TestUser second = newSubscriber("Bruno");

        // Nombre maximal d'utilisations.
        Map<String, Object> single = new HashMap<>(premiumCode(uniqueCode(), 1));
        single.put("maxRedemptions", 1);
        String once = createdCode(admin, single);
        assertThat(redeem(first, once).status()).isEqualTo(200);
        assertInvalidCode(redeem(second, once));

        // Désactivation, puis réactivation.
        JsonNode toggled = create(admin, featuresCode(List.of("TRY_ON"), 1)).json();
        String id = toggled.path("id").asString();
        admin.client().put(ADMIN_CODES + "/" + id + "/status").json(Map.of("active", false)).send();
        assertInvalidCode(redeem(second, toggled.path("code").asString()));
        admin.client().put(ADMIN_CODES + "/" + id + "/status").json(Map.of("active", true)).send();
        assertThat(redeem(second, toggled.path("code").asString()).status()).isEqualTo(200);

        // Date d'expiration dépassée.
        JsonNode expiring = create(admin, Map.of("code", uniqueCode(), "kind", "FEATURES", "features", List.of("OCCASIONS"),
                "durationMonths", 1, "expiresAt", OffsetDateTime.now(ZoneOffset.UTC).plusDays(1).toString())).json();
        jdbc.sql("update promo_code set expires_at = now() - interval '1 minute' where id = ?")
                .param(UUID.fromString(expiring.path("id").asString())).update();
        assertInvalidCode(redeem(second, expiring.path("code").asString()));

        // Code inconnu ; un refus ne compte pas d'utilisation.
        assertInvalidCode(redeem(second, "INCONNU-" + UUID.randomUUID().toString().substring(0, 8)));
        assertThat(find(admin, once).path("redemptionCount").asInt()).isEqualTo(1);

        // Code réservé à l'inscription : refusé depuis les paramètres.
        Map<String, Object> signUpOnly = new HashMap<>(premiumCode(uniqueCode(), 1));
        signUpOnly.put("signUpOnly", true);
        ApiResponse refused = redeem(second, createdCode(admin, signUpOnly));
        assertThat(refused.status()).isEqualTo(400);
        assertThat(refused.problemCode()).isEqualTo("PROMO_CODE_SIGN_UP_ONLY");
    }

    @Test
    void aCodeEnteredAtSignUpIsAppliedOrTheAccountIsNotCreated() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        Map<String, Object> signUpOnly = new HashMap<>(premiumCode(uniqueCode(), 1));
        signUpOnly.put("signUpOnly", true);
        String code = createdCode(admin, signUpOnly);

        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        String email = uniqueEmail("promo");
        ApiResponse refused = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Iris", "email", email, "password", PASSWORD, "promoCode", "FAUX-CODE")).send();
        assertThat(refused.status()).isEqualTo(400);
        assertThat(refused.problemCode()).isEqualTo("PROMO_CODE_INVALID");

        // Le compte n'a pas été créé : la même adresse s'inscrit, cette fois avec un bon code.
        ApiResponse created = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Iris", "email", email, "password", PASSWORD, "promoCode", code)).send();
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        assertThat(created.json().path("plan").asString()).isEqualTo("PREMIUM");
        assertThat(created.json().path("premiumEndsAt").isNull()).isFalse();
        assertThat(find(admin, code).path("redemptionCount").asInt()).isEqualTo(1);
    }

    @Test
    void repeatedWrongCodesAreLimited() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser guesser = newSubscriber("Mallory");
        String valid = createdCode(admin, premiumCode(uniqueCode(), 1));
        for (int i = 0; i < 10; i++) {
            assertInvalidCode(redeem(guesser, "ESSAI-" + i + "-" + UUID.randomUUID().toString().substring(0, 4)));
        }
        ApiResponse blocked = redeem(guesser, valid);
        assertThat(blocked.status()).isEqualTo(429);
        assertThat(blocked.problemCode()).isEqualTo("TOO_MANY_ATTEMPTS");
        assertThat(blocked.header("Retry-After")).isPresent();
    }

    // ───── Fin des avantages ─────

    @Test
    void offeredBenefitsEndAndTheCuratorIsRemoved() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser premium = newOnboardedSubscriber("Paul", Quiz.defaults());
        TestUser dropsOnly = newOnboardedSubscriber("Dora", Quiz.defaults());
        TestUser both = newOnboardedSubscriber("Basile", Quiz.defaults());
        redeem(premium, createdCode(admin, premiumCode(uniqueCode(), 1)));
        redeem(dropsOnly, createdCode(admin, featuresCode(List.of("DROPS"), 1)));
        redeem(both, createdCode(admin, premiumCode(uniqueCode(), 1)));
        redeem(both, createdCode(admin, featuresCode(List.of("OCCASIONS"), 6)));
        assignCurator(admin, premium, lea);
        assignCurator(admin, dropsOnly, lea);
        assignCurator(admin, both, lea);

        jdbc.sql("update app_user set premium_ends_at = now() - interval '1 second' where id in (?, ?)")
                .params(premium.id(), both.id()).update();
        jdbc.sql("update feature_grant set ends_at = now() - interval '1 second' where user_id = ?")
                .param(dropsOnly.id()).update();
        promoCodes.expireOfferedBenefits();

        JsonNode paul = premium.client().get("/api/v1/me").send().json();
        assertThat(paul.path("plan").asString()).isEqualTo("FREE");
        assertThat(paul.path("premiumEndsAt").isNull()).isTrue();
        assertThat(paul.path("features")).isEmpty();
        assertThat(premium.client().get("/api/v1/drops/current").send().problemCode()).isEqualTo("PREMIUM_REQUIRED");
        assertThat(curatorOf(admin, premium).isNull()).isTrue();

        assertThat(dropsOnly.client().get("/api/v1/me").send().json().path("featureGrants")).isEmpty();
        assertThat(curatorOf(admin, dropsOnly).isNull()).isTrue();

        // Les occasions offertes restent : l'abonné garde son curateur.
        JsonNode basile = both.client().get("/api/v1/me").send().json();
        assertThat(basile.path("plan").asString()).isEqualTo("FREE");
        assertThat(texts(basile.path("features"))).containsExactly("OCCASIONS");
        assertThat(curatorOf(admin, both).asString()).isEqualTo(lea.id().toString());
    }

    // ───── Outils ─────

    private static ApiResponse create(TestUser admin, Map<String, Object> body) {
        return admin.client().post(ADMIN_CODES).json(body).send();
    }

    private static String createdCode(TestUser admin, Map<String, Object> body) {
        ApiResponse created = create(admin, body);
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        return created.json().path("code").asString();
    }

    private static ApiResponse redeem(TestUser subscriber, String code) {
        return subscriber.client().post(REDEEM).json(Map.of("code", code)).send();
    }

    private static Map<String, Object> premiumCode(String code, int months) {
        return Map.of("code", code, "kind", "PREMIUM", "durationMonths", months);
    }

    private static Map<String, Object> featuresCode(List<String> features, int months) {
        return Map.of("code", uniqueCode(), "kind", "FEATURES", "features", features, "durationMonths", months);
    }

    private static String uniqueCode() {
        return "T-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private static JsonNode find(TestUser admin, String code) {
        return StreamSupport.stream(admin.client().get(ADMIN_CODES + "?size=100").send().json().path("items").spliterator(), false)
                .filter(c -> c.path("code").asString().equals(code))
                .findFirst().orElseThrow();
    }

    private static JsonNode curatorOf(TestUser admin, TestUser subscriber) {
        return admin.client().get("/api/v1/admin/subscribers/" + subscriber.id()).send().json().path("curatorId");
    }

    private static OffsetDateTime grantEnd(JsonNode me, String feature) {
        return StreamSupport.stream(me.path("featureGrants").spliterator(), false)
                .filter(g -> g.path("feature").asString().equals(feature))
                .map(g -> OffsetDateTime.parse(g.path("endsAt").asString()))
                .findFirst().orElseThrow();
    }

    private static List<String> ids(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return StreamSupport.stream(page.json().path("items").spliterator(), false).map(n -> n.path("id").asString()).toList();
    }

    private static List<String> texts(JsonNode array) {
        return StreamSupport.stream(array.spliterator(), false).map(JsonNode::asString).toList();
    }

    private static void assertInvalid(ApiResponse response, String field) {
        assertThat(response.status()).as(response.body()).isEqualTo(400);
        assertThat(response.body()).contains("\"" + field + "\"");
    }

    private static void assertInvalidCode(ApiResponse response) {
        assertThat(response.status()).as(response.body()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("PROMO_CODE_INVALID");
    }
}
