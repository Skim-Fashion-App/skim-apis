package app.skim.api.identity;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import java.util.Map;

/** Gestes répétés des tests du module identity. */
final class IdentityTestSupport {

    static final String PASSWORD = "correct-horse-battery";

    private IdentityTestSupport() {}

    /** Inscrit un abonné ; le client reste connecté. Le premier GET dépose le cookie CSRF. */
    static ApiResponse signUp(ApiClient client, String email) {
        client.get("/api/v1/auth/csrf").send();
        ApiResponse response = client.post("/api/v1/auth/sign-up")
                .json(Map.of("firstName", "Inès", "email", email, "password", PASSWORD))
                .send();
        assertThat(response.status()).as(response.body()).isEqualTo(201);
        return response;
    }

    static ApiResponse signIn(ApiClient client, String email, String password) {
        client.get("/api/v1/auth/csrf").send();
        return client.post("/api/v1/auth/sign-in").json(Map.of("email", email, "password", password)).send();
    }
}
