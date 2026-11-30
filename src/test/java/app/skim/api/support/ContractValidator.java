package app.skim.api.support;

import static org.assertj.core.api.Assertions.fail;

import com.atlassian.oai.validator.OpenApiInteractionValidator;
import com.atlassian.oai.validator.model.Request;
import com.atlassian.oai.validator.model.SimpleResponse;
import com.atlassian.oai.validator.report.ValidationReport;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/** Vérifie qu'une réponse de l'API respecte {@code openapi.yaml} : statut documenté, en-têtes, corps. */
public final class ContractValidator {

    private static final OpenApiInteractionValidator VALIDATOR = OpenApiInteractionValidator
            .createForSpecificationUrl(Path.of("openapi.yaml").toAbsolutePath().toUri().toString())
            // Fusionne les allOf avant validation : sinon chaque branche est jugée seule et refuse les
            // propriétés des autres (réponses paginées, CatalogItemForSubscriber…).
            .withResolveCombinators(true)
            .build();

    private ContractValidator() {}

    public static void assertConforms(String method, String path, ApiResponse response) {
        SimpleResponse.Builder builder = SimpleResponse.Builder.status(response.status());
        for (Map.Entry<String, List<String>> header : response.headers().entrySet()) {
            if (!header.getKey().startsWith(":")) {
                builder.withHeader(header.getKey(), header.getValue());
            }
        }
        if (!response.body().isEmpty()) {
            builder.withBody(response.body());
        }
        String pathOnly = path.contains("?") ? path.substring(0, path.indexOf('?')) : path;
        ValidationReport report = VALIDATOR.validateResponse(pathOnly, Request.Method.valueOf(method), builder.build());
        if (report.hasErrors()) {
            fail("Réponse non conforme au contrat pour %s %s (%d) :%n%s%nCorps : %s",
                    method, pathOnly, response.status(), report, response.body());
        }
    }
}
