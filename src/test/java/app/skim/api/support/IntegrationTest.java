package app.skim.api.support;

import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.Language;
import app.skim.api.identity.UserRole;
import app.skim.api.identity.internal.AccountService;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

/**
 * Base des tests d'intégration HTTP : API démarrée sur un port aléatoire, PostgreSQL réel.
 * Chaque appel de {@link ApiClient} est validé contre {@code openapi.yaml}.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Import({TestcontainersConfiguration.class, IntegrationTest.TestBeans.class})
public abstract class IntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    protected RecordingEmailSender emails;

    @Autowired
    private AccountService accountService;

    @Autowired
    private app.skim.api.catalog.CatalogImport catalogImport;

    /** Nouveau lot d'articles de test, isolé par un mot unique. */
    protected Products products() {
        return new Products(catalogImport);
    }

    protected static final String PASSWORD = "correct-horse-battery";

    @TestConfiguration(proxyBeanMethods = false)
    static class TestBeans {
        @Bean
        RecordingEmailSender recordingEmailSender() {
            return new RecordingEmailSender();
        }
    }

    /** Nouveau client, avec ses propres cookies : chaque client est un navigateur distinct. */
    protected ApiClient newClient() {
        return new ApiClient("http://localhost:" + port);
    }

    /** Abonné gratuit inscrit par l'API, connecté. */
    protected TestUser newSubscriber(String firstName) {
        ApiClient client = newClient();
        String email = uniqueEmail(firstName.toLowerCase(java.util.Locale.ROOT));
        client.get("/api/v1/auth/csrf").send();
        ApiResponse created = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", firstName, "email", email, "password", PASSWORD))
                .send();
        assertThat(created.status()).as(created.body()).isEqualTo(201);
        return new TestUser(client, UUID.fromString(created.json().path("id").asString()), email, firstName);
    }

    /** Abonné qui a terminé le quiz avec ces réponses. */
    protected TestUser newOnboardedSubscriber(String firstName, Quiz quiz) {
        TestUser user = newSubscriber(firstName);
        completeQuiz(user, quiz);
        return user;
    }

    protected void completeQuiz(TestUser user, Quiz quiz) {
        for (Map.Entry<String, Object> step : quiz.steps()) {
            ApiResponse saved = user.client().put(step.getKey()).json(step.getValue()).send();
            assertThat(saved.status()).as(step.getKey() + " " + saved.body()).isEqualTo(200);
        }
        ApiResponse completed = user.client().post("/api/v1/me/profile/onboarding-completion").send();
        assertThat(completed.status()).as(completed.body()).isEqualTo(200);
    }

    /**
     * Membre de l'équipe : créé comme le ferait l'amorçage ou un administrateur, puis l'invitation est
     * acceptée par l'API et le compte se connecte.
     */
    protected TestUser newStaff(UserRole role, String firstName) {
        String email = uniqueEmail(firstName.toLowerCase(java.util.Locale.ROOT));
        UUID id = accountService.createStaffMember(email, firstName, role, Language.FR).id();
        String token = RecordingEmailSender.tokenIn(emails.awaitEmail(email, 1));
        ApiClient client = newClient();
        client.get("/api/v1/auth/csrf").send();
        assertThat(client.post("/api/v1/auth/password-reset/confirmation")
                .json(Map.of("token", token, "newPassword", PASSWORD)).send().status()).isEqualTo(204);
        ApiResponse signedIn = client.post("/api/v1/auth/sign-in").json(Map.of("email", email, "password", PASSWORD)).send();
        assertThat(signedIn.status()).as(signedIn.body()).isEqualTo(200);
        return new TestUser(client, id, email, firstName);
    }

    /** Passage en Premium par un administrateur, comme le prévoit cette itération (ADR 0005). */
    protected void makePremium(TestUser admin, TestUser subscriber) {
        ApiResponse response = admin.client().put("/api/v1/admin/subscribers/" + subscriber.id() + "/subscription")
                .json(Map.of("plan", "PREMIUM", "isTester", false)).send();
        assertThat(response.status()).as(response.body()).isEqualTo(200);
    }

    protected void assignCurator(TestUser admin, TestUser subscriber, TestUser curator) {
        Map<String, Object> body = new java.util.HashMap<>();
        body.put("curatorId", curator == null ? null : curator.id());
        ApiResponse response = admin.client().put("/api/v1/admin/subscribers/" + subscriber.id() + "/curator").json(body).send();
        assertThat(response.status()).as(response.body()).isEqualTo(200);
    }

    /** Situation de curation complète (voir {@link CurationWorld}). */
    protected CurationWorld curationWorld() {
        TestUser admin = newStaff(app.skim.api.identity.UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(app.skim.api.identity.UserRole.CURATOR, "Lea");
        TestUser sacha = newStaff(app.skim.api.identity.UserRole.CURATOR, "Sacha");
        TestUser ines = newOnboardedSubscriber("Ines", CurationWorld.inesQuiz());
        makePremium(admin, ines);
        assignCurator(admin, ines, lea);
        return new CurationWorld(admin, lea, sacha, ines, products());
    }

    /** Adresse unique par test : les tests ne dépendent pas des données des autres. */
    protected static String uniqueEmail(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }
}
