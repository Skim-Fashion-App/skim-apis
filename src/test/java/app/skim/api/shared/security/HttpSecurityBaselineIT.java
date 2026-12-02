package app.skim.api.shared.security;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.support.ApiClient;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

/** Socle de sécurité HTTP (ADR 0006, 0010) et format des erreurs (ADR 0003). */
class HttpSecurityBaselineIT extends IntegrationTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void healthIsPublicAndUp() {
        ApiResponse response = newClient().get("/actuator/health").outsideContract().send();
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.json().path("status").asString()).isEqualTo("UP");
    }

    @Test
    void contractIsServedAsIs() throws Exception {
        ApiResponse response = newClient().get("/openapi.yaml").outsideContract().send();
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.body()).isEqualTo(Files.readString(Path.of("openapi.yaml")));
    }

    @Test
    void protectedRouteWithoutSessionIsRejectedWithAProblem() {
        ApiResponse response = newClient().get("/api/v1/me").send();
        assertThat(response.status()).isEqualTo(401);
        assertThat(response.header("Content-Type")).hasValueSatisfying(ct -> assertThat(ct).startsWith("application/problem+json"));
        assertThat(response.problemCode()).isEqualTo("UNAUTHENTICATED");
    }

    @Test
    void writeWithoutCsrfTokenIsRejected() {
        ApiClient client = newClient();
        client.get("/api/v1/me").send();
        ApiResponse response = client.post("/api/v1/auth/sign-out").withoutCsrf().send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(response.problemCode()).isEqualTo("CSRF_INVALID");
    }

    @Test
    void writeWithCsrfTokenPassesCsrfAndThenRequiresASession() {
        ApiClient client = newClient();
        client.get("/api/v1/me").send();
        assertThat(client.cookie("XSRF-TOKEN")).isPresent();
        ApiResponse response = client.post("/api/v1/auth/sign-out").send();
        assertThat(response.status()).isEqualTo(401);
        assertThat(response.problemCode()).isEqualTo("UNAUTHENTICATED");
    }

    @Test
    void forgedCsrfTokenIsRejected() {
        ApiClient client = newClient();
        client.get("/api/v1/me").send();
        ApiResponse response = client.post("/api/v1/auth/sign-out").withoutCsrf().header("X-XSRF-TOKEN", "forged").send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(response.problemCode()).isEqualTo("CSRF_INVALID");
    }

    @Test
    void csrfCookieIsReadableBySpaAndLax() {
        ApiResponse response = newClient().get("/api/v1/me").send();
        assertThat(response.setCookie("XSRF-TOKEN")).hasValueSatisfying(cookie -> assertThat(cookie)
                .containsIgnoringCase("SameSite=Lax")
                .contains("Path=/")
                .doesNotContainIgnoringCase("HttpOnly"));
    }

    @Test
    void everythingElseIsDeniedByDefault() {
        assertThat(newClient().get("/api/v1/not-a-route").outsideContract().send().status()).isEqualTo(401);
        assertThat(newClient().get("/actuator/env").outsideContract().send().status()).isEqualTo(401);
        assertThat(newClient().get("/index.html").outsideContract().send().status()).isEqualTo(401);
    }

    @Test
    void corsAllowsConfiguredOriginsWithCredentials() {
        ApiResponse response = newClient().options("/api/v1/me")
                .header("Origin", "http://app.skim.test")
                .header("Access-Control-Request-Method", "PUT")
                .header("Access-Control-Request-Headers", "content-type, x-xsrf-token")
                .send();
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.header("Access-Control-Allow-Origin")).contains("http://app.skim.test");
        assertThat(response.header("Access-Control-Allow-Credentials")).contains("true");
    }

    @Test
    void corsRejectsOtherOrigins() {
        ApiResponse response = newClient().options("/api/v1/me")
                .header("Origin", "https://evil.example")
                .header("Access-Control-Request-Method", "GET")
                .send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(response.header("Access-Control-Allow-Origin")).isEmpty();
    }

    @Test
    void responsesCarrySecurityHeaders() {
        ApiResponse response = newClient().get("/api/v1/me").send();
        assertThat(response.header("Content-Security-Policy")).contains("default-src 'none'; frame-ancestors 'none'");
        assertThat(response.header("X-Frame-Options")).contains("DENY");
        assertThat(response.header("X-Content-Type-Options")).contains("nosniff");
        assertThat(response.header("Referrer-Policy")).contains("no-referrer");
    }

    @Test
    void flywayCreatedTheSessionTables() {
        Integer count = jdbc.queryForObject("select count(*) from spring_session", Integer.class);
        assertThat(count).isNotNull();
        assertThat(jdbc.queryForObject("select count(*) from flyway_schema_history where not success", Integer.class))
                .isZero();
    }
}
