package app.skim.api.support;

import org.springframework.boot.test.context.SpringBootTest;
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

    /** Adresse unique par test : les tests ne dépendent pas des données des autres. */
    protected static String uniqueEmail(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }
}
