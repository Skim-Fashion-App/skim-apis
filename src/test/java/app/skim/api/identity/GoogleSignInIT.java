package app.skim.api.identity;

import static app.skim.api.identity.IdentityTestSupport.signUp;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.FakeOidcProvider.Identity;
import app.skim.api.identity.internal.AccountService;
import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

/** Connexion Google (ADR 0008), de bout en bout, contre un faux fournisseur OpenID Connect local. */
class GoogleSignInIT extends IntegrationTest {

    private static final FakeOidcProvider GOOGLE = new FakeOidcProvider();

    @DynamicPropertySource
    static void google(DynamicPropertyRegistry registry) {
        registry.add("GOOGLE_CLIENT_ID", () -> FakeOidcProvider.CLIENT_ID);
        registry.add("GOOGLE_CLIENT_SECRET", () -> "test-secret");
        registry.add("skim.identity.google.authorization-uri", () -> GOOGLE.baseUrl() + "/authorize");
        registry.add("skim.identity.google.token-uri", () -> GOOGLE.baseUrl() + "/token");
        registry.add("skim.identity.google.jwk-set-uri", () -> GOOGLE.baseUrl() + "/jwks");
        registry.add("skim.identity.google.user-info-uri", () -> GOOGLE.baseUrl() + "/userinfo");
    }

    @Autowired
    AccountService accounts;

    @Test
    void newGoogleUserGetsAFreeSubscriberAccount() {
        ApiClient client = newClient();
        String email = uniqueEmail("google");
        URI landing = signInWithGoogle(client, new Identity(subject(), email, true, "Camille"));

        assertThat(landing.toString()).isEqualTo("http://app.skim.test/auth/callback?status=success");
        ApiResponse me = client.get("/api/v1/me").send();
        assertThat(me.status()).isEqualTo(200);
        assertThat(me.json().path("email").asString()).isEqualTo(email);
        assertThat(me.json().path("firstName").asString()).isEqualTo("Camille");
        assertThat(me.json().path("role").asString()).isEqualTo("USER");
        assertThat(me.json().path("plan").asString()).isEqualTo("FREE");
    }

    @Test
    void verifiedEmailLinksToTheExistingAccount() {
        String email = uniqueEmail("existing");
        String existingId = signUp(newClient(), email).json().path("id").asString();
        String subject = subject();

        ApiClient client = newClient();
        signInWithGoogle(client, new Identity(subject, email.toUpperCase(), true, "Inès"));
        assertThat(client.get("/api/v1/me").send().json().path("id").asString()).isEqualTo(existingId);

        // Une fois lié, le compte est retrouvé par l'identifiant Google, même si l'adresse Google change.
        ApiClient again = newClient();
        signInWithGoogle(again, new Identity(subject, uniqueEmail("renamed"), true, "Inès"));
        assertThat(again.get("/api/v1/me").send().json().path("id").asString()).isEqualTo(existingId);
    }

    @Test
    void unverifiedEmailIsRefusedAndOpensNoSession() {
        String email = uniqueEmail("unverified");
        String existingId = signUp(newClient(), email).json().path("id").asString();

        ApiClient attacker = newClient();
        URI landing = signInWithGoogle(attacker, new Identity(subject(), email, false, "Mallory"));

        assertThat(landing.toString()).isEqualTo("http://app.skim.test/auth/callback?status=error&code=GOOGLE_EMAIL_NOT_VERIFIED");
        assertThat(attacker.get("/api/v1/me").send().status()).isEqualTo(401);
        assertThat(existingId).isNotBlank();
    }

    @Test
    void staffAccountsCannotUseGoogle() {
        String email = uniqueEmail("curator");
        accounts.createStaffMember(email, "Léa", UserRole.CURATOR, Language.FR);

        ApiClient client = newClient();
        URI landing = signInWithGoogle(client, new Identity(subject(), email, true, "Léa"));

        assertThat(landing.toString()).endsWith("status=error&code=GOOGLE_NOT_ALLOWED_FOR_STAFF");
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void authorizationRequestUsesPkceAndAFixedCallback() {
        ApiResponse start = newClient().get("/api/v1/auth/oauth2/authorization/google").send();
        Map<String, String> query = query(URI.create(start.header("Location").orElseThrow()));

        assertThat(start.status()).isEqualTo(302);
        assertThat(query).containsKeys("state", "nonce", "code_challenge");
        assertThat(query.get("code_challenge_method")).isEqualTo("S256");
        assertThat(query.get("redirect_uri")).endsWith("/api/v1/auth/oauth2/callback/google");
        assertThat(query.get("client_id")).isEqualTo(FakeOidcProvider.CLIENT_ID);
    }

    @Test
    void forgedCallbackWithoutAMatchingStateIsRefused() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/oauth2/authorization/google").send();
        ApiResponse callback = client.get("/api/v1/auth/oauth2/callback/google?code=stolen&state=forged")
                .outsideContract()
                .send();
        assertThat(callback.header("Location")).contains("http://app.skim.test/auth/callback?status=error&code=GOOGLE_SIGN_IN_FAILED");
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void newAccountTakesTheLanguageOfTheClientApp() {
        ApiClient english = newClient();
        signInWithGoogle(english, new Identity(subject(), uniqueEmail("english"), true, "Sam"), "?language=en");
        assertThat(english.get("/api/v1/me").send().json().path("language").asString()).isEqualTo("en");

        // Sans langue demandée (ni locale Google) : français.
        ApiClient french = newClient();
        signInWithGoogle(french, new Identity(subject(), uniqueEmail("french"), true, "Sam"));
        assertThat(french.get("/api/v1/me").send().json().path("language").asString()).isEqualTo("fr");
    }

    @Test
    void requestedLanguageDoesNotChangeAnExistingAccount() {
        String email = uniqueEmail("keeps-fr");
        signUp(newClient(), email);

        ApiClient client = newClient();
        signInWithGoogle(client, new Identity(subject(), email, true, "Inès"), "?language=en");
        assertThat(client.get("/api/v1/me").send().json().path("language").asString()).isEqualTo("fr");
    }

    @Test
    void aPromoCodeEnteredBeforeGoogleIsAppliedToTheNewAccount() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        String code = "G-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        assertThat(admin.client().post("/api/v1/admin/promo-codes")
                .json(Map.of("code", code, "kind", "PREMIUM", "durationMonths", 1, "signUpOnly", true)).send().status())
                .isEqualTo(201);

        ApiClient client = newClient();
        URI landing = signInWithGoogle(client, new Identity(subject(), uniqueEmail("promo"), true, "Sam"), "?promoCode=" + code);
        assertThat(landing.toString()).endsWith("status=success");
        ApiResponse me = client.get("/api/v1/me").send();
        assertThat(me.json().path("plan").asString()).isEqualTo("PREMIUM");
        assertThat(me.json().path("premiumEndsAt").isNull()).isFalse();
    }

    @Test
    void aRefusedPromoCodeCancelsTheGoogleSignUp() {
        String email = uniqueEmail("refused");
        ApiClient client = newClient();
        URI landing = signInWithGoogle(client, new Identity(subject(), email, true, "Sam"), "?promoCode=INCONNU");
        assertThat(landing.toString()).endsWith("status=error&code=PROMO_CODE_INVALID");
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(401);
        assertThat(accounts.emailExists(email)).isFalse();
    }

    private static URI signInWithGoogle(ApiClient client, Identity identity) {
        return signInWithGoogle(client, identity, "");
    }

    /** Joue le flux complet et renvoie l'adresse de retour vers l'application client. */
    private static URI signInWithGoogle(ApiClient client, Identity identity, String startQuery) {
        ApiResponse start = client.get("/api/v1/auth/oauth2/authorization/google" + startQuery).send();
        assertThat(start.status()).isEqualTo(302);
        Map<String, String> query = query(URI.create(start.header("Location").orElseThrow()));
        GOOGLE.willAuthenticate(identity, query.get("nonce"));

        ApiResponse callback = client
                .get("/api/v1/auth/oauth2/callback/google?code=code-" + UUID.randomUUID() + "&state=" + query.get("state"))
                .outsideContract()
                .send();
        assertThat(callback.status()).isEqualTo(302);
        return URI.create(callback.header("Location").orElseThrow());
    }

    private static Map<String, String> query(URI uri) {
        return Arrays.stream(uri.getRawQuery().split("&"))
                .map(pair -> pair.split("=", 2))
                .collect(Collectors.toMap(
                        p -> p[0],
                        p -> URLDecoder.decode(p.length > 1 ? p[1] : "", StandardCharsets.UTF_8),
                        (a, b) -> a));
    }

    private static String subject() {
        return "google-" + UUID.randomUUID();
    }
}
