package app.skim.api.identity;

import static app.skim.api.identity.IdentityTestSupport.PASSWORD;
import static app.skim.api.identity.IdentityTestSupport.signIn;
import static app.skim.api.identity.IdentityTestSupport.signUp;
import static app.skim.api.support.RecordingEmailSender.linkIn;
import static app.skim.api.support.RecordingEmailSender.tokenIn;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.shared.EmailSender.OutgoingEmail;
import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

/** Réinitialisation du mot de passe (ADR 0007). */
class PasswordResetIT extends IntegrationTest {

    private static final String NEW_PASSWORD = "a-brand-new-passphrase";

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void fullResetFlow() {
        String email = uniqueEmail("reset");
        signUp(newClient(), email);

        assertThat(requestReset(newClient(), email).status()).isEqualTo(202);
        OutgoingEmail mail = emails.awaitEmail(email, 1);
        assertThat(linkIn(mail).toString()).startsWith("http://app.skim.test/auth/reset?token=");

        assertThat(confirm(newClient(), tokenIn(mail), NEW_PASSWORD).status()).isEqualTo(204);
        assertThat(signIn(newClient(), email, PASSWORD).status()).isEqualTo(401);
        assertThat(signIn(newClient(), email, NEW_PASSWORD).status()).isEqualTo(200);
    }

    @Test
    void responseIsTheSameWhetherTheAccountExistsOrNot() throws Exception {
        String unknown = uniqueEmail("unknown");
        ApiResponse response = requestReset(newClient(), unknown);
        assertThat(response.status()).isEqualTo(202);
        assertThat(response.body()).isEmpty();
        Thread.sleep(500);
        assertThat(emails.sentTo(unknown)).isEmpty();
    }

    @Test
    void tokenIsSingleUse() {
        String email = uniqueEmail("single");
        signUp(newClient(), email);
        requestReset(newClient(), email);
        String token = tokenIn(emails.awaitEmail(email, 1));
        assertThat(confirm(newClient(), token, NEW_PASSWORD).status()).isEqualTo(204);

        ApiResponse reused = confirm(newClient(), token, "yet-another-password");
        assertThat(reused.status()).isEqualTo(400);
        assertThat(reused.problemCode()).isEqualTo("RESET_TOKEN_INVALID");
    }

    @Test
    void aNewRequestInvalidatesThePreviousToken() {
        String email = uniqueEmail("twice");
        signUp(newClient(), email);
        requestReset(newClient(), email);
        String first = tokenIn(emails.awaitEmail(email, 1));
        requestReset(newClient(), email);
        String second = tokenIn(emails.awaitEmail(email, 2));

        assertThat(confirm(newClient(), first, NEW_PASSWORD).problemCode()).isEqualTo("RESET_TOKEN_INVALID");
        assertThat(confirm(newClient(), second, NEW_PASSWORD).status()).isEqualTo(204);
    }

    @Test
    void expiredTokenIsRejected() {
        String email = uniqueEmail("expired");
        String id = signUp(newClient(), email).json().path("id").asString();
        requestReset(newClient(), email);
        String token = tokenIn(emails.awaitEmail(email, 1));
        jdbc.update("update account_token set expires_at = now() - interval '1 minute' where user_id = ?::uuid", id);

        assertThat(confirm(newClient(), token, NEW_PASSWORD).problemCode()).isEqualTo("RESET_TOKEN_INVALID");
    }

    @Test
    void unknownTokenIsRejected() {
        ApiResponse response = confirm(newClient(), "made-up-token", NEW_PASSWORD);
        assertThat(response.status()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("RESET_TOKEN_INVALID");
    }

    @Test
    void onlyTheTokenHashIsStored() throws Exception {
        String email = uniqueEmail("hashed");
        String id = signUp(newClient(), email).json().path("id").asString();
        requestReset(newClient(), email);
        String token = tokenIn(emails.awaitEmail(email, 1));

        String stored = jdbc.queryForObject(
                "select token_hash from account_token where user_id = ?::uuid and used_at is null", String.class, id);
        String expected = HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8)));
        assertThat(stored).isEqualTo(expected).isNotEqualTo(token);
    }

    @Test
    void resetClosesEverySessionOfTheAccount() {
        String email = uniqueEmail("sessions");
        ApiClient laptop = newClient();
        signUp(laptop, email);
        ApiClient phone = newClient();
        signIn(phone, email, PASSWORD);

        requestReset(newClient(), email);
        confirm(newClient(), tokenIn(emails.awaitEmail(email, 1)), NEW_PASSWORD);

        assertThat(laptop.get("/api/v1/me").send().status()).isEqualTo(401);
        assertThat(phone.get("/api/v1/me").send().status()).isEqualTo(401);
    }

    @Test
    void resetRequestsAreLimitedPerEmail() {
        String email = uniqueEmail("flood");
        for (int i = 0; i < 3; i++) {
            assertThat(requestReset(newClient(), email).status()).isEqualTo(202);
        }
        ApiResponse blocked = requestReset(newClient(), email);
        assertThat(blocked.status()).isEqualTo(429);
        assertThat(blocked.problemCode()).isEqualTo("TOO_MANY_ATTEMPTS");
    }

    @Test
    void resetConfirmationsAreLimitedPerIp() {
        ApiClient client = newClient().fromIp("203.0.113.30");
        ApiResponse last = null;
        for (int i = 0; i < 11; i++) {
            last = confirm(client, "guess-" + i, NEW_PASSWORD);
        }
        assertThat(last.status()).isEqualTo(429);
    }

    @Test
    void resetEmailFollowsTheAccountLanguage() {
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        String email = uniqueEmail("english");
        client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Sam", "email", email, "password", PASSWORD, "language", "en"))
                .send();
        requestReset(newClient(), email);
        assertThat(emails.awaitEmail(email, 1).subject()).isEqualTo("Reset your Skim password");
    }

    private static ApiResponse requestReset(ApiClient client, String email) {
        client.get("/api/v1/auth/csrf").send();
        return client.post("/api/v1/auth/password-reset").json(Map.of("email", email)).send();
    }

    private static ApiResponse confirm(ApiClient client, String token, String newPassword) {
        client.get("/api/v1/auth/csrf").send();
        return client.post("/api/v1/auth/password-reset/confirmation")
                .json(Map.of("token", token, "newPassword", newPassword))
                .send();
    }
}
