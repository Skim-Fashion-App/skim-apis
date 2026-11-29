package app.skim.api.shared.security;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestPropertySource;

/** Hors du profil dev, les cookies portent Secure et le domaine parent commun aux trois applications (ADR 0006). */
@TestPropertySource(properties = {"skim.cookie.secure=true", "skim.cookie.domain=skim.test"})
class SecureCookiesIT extends IntegrationTest {

    @Test
    void csrfCookieIsSecureAndScopedToTheParentDomain() {
        ApiResponse response = newClient().get("/api/v1/me").send();
        assertThat(response.setCookie("XSRF-TOKEN")).hasValueSatisfying(cookie -> assertThat(cookie)
                .contains("Secure")
                .containsIgnoringCase("Domain=skim.test")
                .containsIgnoringCase("SameSite=Lax"));
    }
}
