package app.skim.api.shared.web;

import app.skim.contract.model.ErrorCode;
import java.net.URI;
import java.util.Locale;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;

/** Fabrique des corps Problem Details de l'API (ADR 0003). */
public final class Problems {

    private Problems() {}

    public static ProblemDetail of(HttpStatusCode status, ErrorCode code, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setType(typeOf(code));
        problem.setTitle(titleOf(code));
        problem.setProperty("code", code.getValue());
        return problem;
    }

    /** Type stable et propre à chaque code : {@code urn:skim:problem:not-found}. */
    static URI typeOf(ErrorCode code) {
        return URI.create("urn:skim:problem:" + code.getValue().toLowerCase(Locale.ROOT).replace('_', '-'));
    }

    static String titleOf(ErrorCode code) {
        String words = code.getValue().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(words.charAt(0)) + words.substring(1);
    }

    /** Code par défaut d'une erreur technique (route inconnue, corps illisible…), selon son statut. */
    public static ErrorCode defaultCode(HttpStatusCode status) {
        return switch (status.value()) {
            case 401 -> ErrorCode.UNAUTHENTICATED;
            case 403 -> ErrorCode.FORBIDDEN;
            case 404 -> ErrorCode.NOT_FOUND;
            case 429 -> ErrorCode.TOO_MANY_ATTEMPTS;
            default -> status.is5xxServerError() ? ErrorCode.INTERNAL_ERROR : ErrorCode.INVALID_INPUT;
        };
    }
}
