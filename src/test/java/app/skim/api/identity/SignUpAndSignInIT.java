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

/** Inscription, connexion, déconnexion (ADR 0005, 0006, 0007). */
class SignUpAndSignInIT extends IntegrationTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void signUpCreatesAFreeSubscriberAndOpensASession() {
        ApiClient client = newClient();
        String email = uniqueEmail("ines");
        ApiResponse created = signUp(client, email);

        assertThat(created.json().path("email").asString()).isEqualTo(email);
        assertThat(created.json().path("role").asString()).isEqualTo("USER");
        assertThat(created.json().path("plan").asString()).isEqualTo("FREE");
        assertThat(created.json().path("onboardingCompleted").asBoolean()).isFalse();
        assertThat(created.json().path("language").asString()).isEqualTo("fr");

        ApiResponse me = client.get("/api/v1/me").send();
        assertThat(me.status()).isEqualTo(200);
        assertThat(me.json().path("id").asString()).isEqualTo(created.json().path("id").asString());
    }

    @Test
    void sessionCookieIsHttpOnlyAndLax() {
        ApiResponse created = signUp(newClient(), uniqueEmail("cookie"));
        assertThat(created.setCookie("SKIM_SESSION")).hasValueSatisfying(cookie -> assertThat(cookie)
                .containsIgnoringCase("HttpOnly")
                .containsIgnoringCase("SameSite=Lax")
                .contains("Path=/"));
    }

    @Test
    void signUpHonoursTheChosenLanguage() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        ApiResponse created = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Sam", "email", uniqueEmail("sam"), "password", PASSWORD, "language", "en"))
                .send();
        assertThat(created.json().path("language").asString()).isEqualTo("en");
    }

    @Test
    void emailIsNormalisedAndUniqueRegardlessOfCase() {
        String email = uniqueEmail("case");
        signUp(newClient(), email);
        ApiClient other = newClient();
        other.get("/api/v1/auth/csrf").send();
        ApiResponse duplicateTrimmed = other.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Autre", "email", email.toUpperCase(), "password", PASSWORD))
                .send();
        assertThat(duplicateTrimmed.status()).isEqualTo(409);
        assertThat(duplicateTrimmed.problemCode()).isEqualTo("EMAIL_ALREADY_USED");
        assertThat(signIn(newClient(), email.toUpperCase(), PASSWORD).status()).isEqualTo(200);
    }

    @Test
    void signUpRejectsInvalidInputWithFieldErrors() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        ApiResponse response = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "", "email", "not-an-email", "password", "short"))
                .send();
        assertThat(response.status()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("INVALID_INPUT");
        assertThat(response.json().path("fieldErrors").valueStream().map(e -> e.path("field").asString()))
                .contains("firstName", "email", "password");
    }

    @Test
    void blankFirstNameIsRejected() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        ApiResponse response = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "   ", "email", uniqueEmail("blank"), "password", PASSWORD))
                .send();
        assertThat(response.status()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("INVALID_INPUT");
    }

    @Test
    void passwordsAreStoredWithTheDelegatingEncoder() {
        String email = uniqueEmail("hash");
        signUp(newClient(), email);
        String hash = jdbc.queryForObject("select password_hash from app_user where email = ?", String.class, email);
        assertThat(hash).startsWith("{bcrypt}$2").doesNotContain(PASSWORD);
    }

    @Test
    void signInWithValidCredentials() {
        String email = uniqueEmail("signin");
        signUp(newClient(), email);
        ApiClient client = newClient();
        ApiResponse response = signIn(client, email, PASSWORD);
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.json().path("email").asString()).isEqualTo(email);
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(200);
    }

    @Test
    void wrongPasswordAndUnknownEmailGetTheSameAnswer() {
        String email = uniqueEmail("wrong");
        signUp(newClient(), email);
        ApiResponse wrongPassword = signIn(newClient(), email, "not-the-password");
        ApiResponse unknownEmail = signIn(newClient(), uniqueEmail("nobody"), "not-the-password");
        assertThat(wrongPassword.status()).isEqualTo(401);
        assertThat(wrongPassword.problemCode()).isEqualTo("INVALID_CREDENTIALS");
        assertThat(unknownEmail.body()).isEqualTo(wrongPassword.body());
    }

    @Test
    void signOutEndsTheSession() {
        ApiClient client = newClient();
        signUp(client, uniqueEmail("signout"));
        assertThat(client.post("/api/v1/auth/sign-out").send().status()).isEqualTo(204);
        assertThat(client.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void signUpIsLimitedPerIp() {
        ApiClient client = newClient().fromIp("203.0.113.10");
        client.get("/api/v1/auth/csrf").send();
        int lastStatus = 0;
        ApiResponse last = null;
        for (int i = 0; i < 11; i++) {
            last = client.post("/api/v1/auth/sign-up")
                    .json(Map.of("firstName", "Spam", "email", uniqueEmail("spam"), "password", PASSWORD))
                    .send();
            lastStatus = last.status();
        }
        assertThat(lastStatus).isEqualTo(429);
        assertThat(last.problemCode()).isEqualTo("TOO_MANY_ATTEMPTS");
        assertThat(last.header("Retry-After")).isPresent();
    }

    @Test
    void signInIsLimitedPerEmailEvenWithTheRightPasswordAfterwards() {
        String email = uniqueEmail("brute");
        signUp(newClient(), email);
        for (int i = 0; i < 5; i++) {
            // Une adresse IP différente à chaque essai : seule la limite par e-mail s'applique.
            assertThat(signIn(newClient(), email, "guess-" + i).status()).isEqualTo(401);
        }
        ApiResponse blocked = signIn(newClient(), email, PASSWORD);
        assertThat(blocked.status()).isEqualTo(429);
        assertThat(blocked.problemCode()).isEqualTo("TOO_MANY_ATTEMPTS");
        assertThat(blocked.header("Retry-After")).hasValueSatisfying(v -> assertThat(Long.parseLong(v)).isPositive());
    }

    @Test
    void signInIsLimitedPerIp() {
        ApiClient client = newClient().fromIp("203.0.113.20");
        ApiResponse last = null;
        for (int i = 0; i < 31; i++) {
            last = signIn(client, uniqueEmail("ip"), "whatever-password");
        }
        assertThat(last.status()).isEqualTo(429);
    }
}
