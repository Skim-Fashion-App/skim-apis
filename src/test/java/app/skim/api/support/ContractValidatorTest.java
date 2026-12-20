package app.skim.api.support;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** Le validateur doit réellement rejeter les réponses non conformes, sinon tous les tests passeraient à tort. */
class ContractValidatorTest {

    private static final Map<String, List<String>> JSON = Map.of("Content-Type", List.of("application/json"));

    @Test
    void acceptsAConformingResponse() {
        String user = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","email":"ines@example.com","firstName":"Inès",
                 "role":"USER","plan":"PREMIUM","onboardingCompleted":true,"language":"fr",
                 "createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[]}""";
        assertThatCode(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, user)))
                .doesNotThrowAnyException();
    }

    @Test
    void acceptsNullForANullableEnumeration() {
        String staff = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","email":"lea@example.com","firstName":"Léa",
                 "role":"CURATOR","plan":null,"onboardingCompleted":null,"language":"fr",
                 "createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[]}""";
        assertThatCode(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, staff)))
                .doesNotThrowAnyException();
    }

    @Test
    void rejectsAnUnknownValueForANullableEnumeration() {
        String user = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","email":"ines@example.com","firstName":"Inès",
                 "role":"USER","plan":"GOLD","onboardingCompleted":true,"language":"fr",
                 "createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[]}""";
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, user)))
                .hasMessageContaining("GOLD");
    }

    @Test
    void rejectsAPropertyAbsentFromTheContract() {
        String user = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","email":"ines@example.com","firstName":"Inès",
                 "role":"USER","plan":"FREE","onboardingCompleted":true,"language":"fr",
                 "createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[],"passwordHash":"{bcrypt}..."}""";
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, user)))
                .hasMessageContaining("passwordHash");
    }

    @Test
    void acceptsANullProfileSectionAndRejectsAnIncompleteOne() {
        String empty = """
                {"onboardingStep":0,"morphology":null,"sizes":null,"dealBreakers":null,"tastes":null,
                 "lifestyle":null,"budget":null,"brands":null}""";
        assertThatCode(() -> ContractValidator.assertConforms("GET", "/api/v1/me/profile", new ApiResponse(200, JSON, empty)))
                .doesNotThrowAnyException();
        String incomplete = empty.replace("\"morphology\":null", "\"morphology\":{\"gender\":\"FEMALE\"}");
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me/profile", new ApiResponse(200, JSON, incomplete)))
                .hasMessageContaining("heightCm");
    }

    @Test
    void rejectsAMissingRequiredField() {
        String user = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","firstName":"Inès","role":"USER","plan":"PREMIUM",
                 "onboardingCompleted":true,"language":"fr","createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[]}""";
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, user)))
                .hasMessageContaining("email");
    }

    @Test
    void rejectsAnUnknownEnumValue() {
        String user = """
                {"id":"6f1c1a52-58b5-4b4e-9d3f-0b0c4c1f8e11","email":"ines@example.com","firstName":"Inès",
                 "role":"SUPERUSER","plan":"PREMIUM","onboardingCompleted":true,"language":"fr",
                 "createdAt":"2026-11-29T10:00:00Z",
                 "features":[],"premiumEndsAt":null,"featureGrants":[]}""";
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(200, JSON, user)))
                .hasMessageContaining("SUPERUSER");
    }

    @Test
    void rejectsAnUndocumentedStatus() {
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(418, JSON, "{}")))
                .hasMessageContaining("418");
    }

    @Test
    void rejectsAProblemWithoutCode() {
        Map<String, List<String>> problem = Map.of("Content-Type", List.of("application/problem+json"));
        String body = "{\"type\":\"about:blank\",\"title\":\"Unauthorized\",\"status\":401}";
        assertThatThrownBy(() -> ContractValidator.assertConforms("GET", "/api/v1/me", new ApiResponse(401, problem, body)))
                .hasMessageContaining("code");
    }
}
