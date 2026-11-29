package app.skim.api.identity;

import static app.skim.api.identity.IdentityTestSupport.PASSWORD;
import static app.skim.api.identity.IdentityTestSupport.signIn;
import static app.skim.api.identity.IdentityTestSupport.signUp;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Sécurité des sessions (ADR 0005, 0006, 0010) : l'identité vient de la session et d'elle seule,
 * l'identifiant change à la connexion, une session fermée ne peut pas être rejouée.
 */
class SessionSecurityIT extends IntegrationTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void identityNeverComesFromTheClient() {
        ApiClient ines = newClient();
        String inesId = signUp(ines, uniqueEmail("ines")).json().path("id").asString();
        String otherId = signUp(newClient(), uniqueEmail("other")).json().path("id").asString();

        // Un identifiant ou un e-mail fourni par le client est ignoré : on obtient toujours son propre compte.
        ApiResponse me = ines.get("/api/v1/me?userId=" + otherId)
                .header("X-User-Id", otherId)
                .header("X-User-Email", "other@example.com")
                .send();
        assertThat(me.json().path("id").asString()).isEqualTo(inesId);
    }

    @Test
    void sessionIdChangesAtSignIn() {
        String email = uniqueEmail("fixation");
        signUp(newClient(), email);
        ApiClient client = newClient();
        String first = signIn(client, email, PASSWORD).setCookie("SKIM_SESSION").orElseThrow();
        String second = signIn(client, email, PASSWORD).setCookie("SKIM_SESSION").orElseThrow();
        assertThat(cookieValue(second)).isNotEqualTo(cookieValue(first));
    }

    @Test
    void aSessionIdPlantedByAnAttackerIsNotAdopted() {
        String email = uniqueEmail("planted");
        signUp(newClient(), email);
        ApiClient victim = newClient().withCookie("SKIM_SESSION", "attacker-chosen-session-id");
        ApiResponse signedIn = signIn(victim, email, PASSWORD);
        assertThat(cookieValue(signedIn.setCookie("SKIM_SESSION").orElseThrow())).isNotEqualTo("attacker-chosen-session-id");
        ApiClient attacker = newClient().withCookie("SKIM_SESSION", "attacker-chosen-session-id");
        assertThat(attacker.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void aClosedSessionCannotBeReplayed() {
        ApiClient client = newClient();
        signUp(client, uniqueEmail("replay"));
        String sessionId = client.cookie("SKIM_SESSION").orElseThrow();
        client.post("/api/v1/auth/sign-out").send();

        ApiClient thief = newClient().withCookie("SKIM_SESSION", sessionId);
        assertThat(thief.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void csrfTokenIsRenewedAtSignInAndSignOut() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        String before = client.cookie("XSRF-TOKEN").orElseThrow();
        signUp(client, uniqueEmail("csrf"));
        String afterSignIn = client.cookie("XSRF-TOKEN").orElseThrow();
        client.post("/api/v1/auth/sign-out").send();
        String afterSignOut = client.cookie("XSRF-TOKEN").orElseThrow();
        assertThat(afterSignIn).isNotEqualTo(before);
        assertThat(afterSignOut).isNotEqualTo(afterSignIn);
    }

    @Test
    void signInWithoutCsrfIsRejected() {
        String email = uniqueEmail("logincsrf");
        signUp(newClient(), email);
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        ApiResponse response = client.post("/api/v1/auth/sign-in")
                .json(Map.of("email", email, "password", PASSWORD))
                .withoutCsrf()
                .send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(response.problemCode()).isEqualTo("CSRF_INVALID");
    }

    @Test
    void signOutWithoutCsrfIsRejectedAndKeepsTheSession() {
        ApiClient client = newClient();
        signUp(client, uniqueEmail("logoutcsrf"));
        ApiResponse response = client.post("/api/v1/auth/sign-out").withoutCsrf().send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(200);
    }

    @Test
    void planChangesTakeEffectOnTheNextRequest() {
        ApiClient client = newClient();
        String id = signUp(client, uniqueEmail("plan")).json().path("id").asString();
        jdbc.update("update app_user set plan = 'PREMIUM' where id = ?::uuid", id);
        assertThat(client.get("/api/v1/me").send().json().path("plan").asString()).isEqualTo("PREMIUM");
    }

    @Test
    void aDeletedAccountLosesAccessImmediately() {
        ApiClient client = newClient();
        String id = signUp(client, uniqueEmail("deleted")).json().path("id").asString();
        jdbc.update("delete from app_user where id = ?::uuid", id);
        ApiResponse response = client.get("/api/v1/me").send();
        assertThat(response.status()).isEqualTo(401);
        assertThat(response.problemCode()).isEqualTo("UNAUTHENTICATED");
    }

    @Test
    void googleSignInIsUnavailableWhenNotConfigured() {
        ApiResponse response = newClient().get("/api/v1/auth/oauth2/authorization/google").send();
        assertThat(response.status()).isEqualTo(404);
        assertThat(response.problemCode()).isEqualTo("NOT_FOUND");
    }

    private static String cookieValue(String setCookie) {
        return java.net.HttpCookie.parse(setCookie).getFirst().getValue();
    }
}
