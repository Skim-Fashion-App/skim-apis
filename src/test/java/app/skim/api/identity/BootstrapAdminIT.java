package app.skim.api.identity;

import static app.skim.api.identity.IdentityTestSupport.signIn;
import static app.skim.api.support.RecordingEmailSender.linkIn;
import static app.skim.api.support.RecordingEmailSender.tokenIn;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.shared.EmailSender.OutgoingEmail;
import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;

/** Premier administrateur créé au démarrage, sans mot de passe, avec une invitation (ADR 0009). */
@TestPropertySource(properties = {
        "SKIM_BOOTSTRAP_ADMIN_EMAIL=Boss@Example.com",
        "SKIM_BOOTSTRAP_ADMIN_FIRST_NAME=Cédric"})
class BootstrapAdminIT extends IntegrationTest {

    private static final String ADMIN = "boss@example.com";

    @Autowired
    JdbcTemplate jdbc;

    @Autowired
    ApplicationRunner bootstrapAdmin;

    @Test
    void adminIsCreatedWithoutPasswordAndInvited() throws Exception {
        assertThat(jdbc.queryForObject(
                "select count(*) from app_user where role = 'ADMIN' and email = ? and password_hash is null",
                Integer.class, ADMIN)).isEqualTo(1);

        OutgoingEmail invitation = emails.awaitEmail(ADMIN, 1);
        assertThat(linkIn(invitation).toString()).startsWith("http://admin.skim.test/auth/reset?token=");

        // Sans mot de passe, aucune connexion n'est possible avant l'acceptation de l'invitation.
        assertThat(signIn(newClient(), ADMIN, "anything-at-all").status()).isEqualTo(401);

        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        ApiResponse accepted = client.post("/api/v1/auth/password-reset/confirmation")
                .json(Map.of("token", tokenIn(invitation), "newPassword", "admin-passphrase-42"))
                .send();
        assertThat(accepted.status()).isEqualTo(204);

        ApiClient admin = newClient();
        ApiResponse me = signIn(admin, ADMIN, "admin-passphrase-42");
        assertThat(me.status()).isEqualTo(200);
        assertThat(me.json().path("role").asString()).isEqualTo("ADMIN");
        assertThat(me.json().path("firstName").asString()).isEqualTo("Cédric");
        assertThat(me.json().path("plan").isNull()).isTrue();
        assertThat(me.json().path("onboardingCompleted").isNull()).isTrue();

        // Un second démarrage ne crée ni second administrateur ni seconde invitation.
        bootstrapAdmin.run(null);
        Thread.sleep(300);
        assertThat(jdbc.queryForObject("select count(*) from app_user where role = 'ADMIN'", Integer.class)).isEqualTo(1);
        assertThat(emails.sentTo(ADMIN)).hasSize(1);
    }
}
