package app.skim.api.support;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

/**
 * Base des tests d'intégration HTTP : API démarrée sur un port aléatoire, PostgreSQL réel.
 * Chaque appel de {@link ApiClient} est validé contre {@code openapi.yaml}.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Import(TestcontainersConfiguration.class)
public abstract class IntegrationTest {

    @LocalServerPort
    private int port;

    /** Nouveau client, avec ses propres cookies : chaque client est un navigateur distinct. */
    protected ApiClient newClient() {
        return new ApiClient("http://localhost:" + port);
    }
}
