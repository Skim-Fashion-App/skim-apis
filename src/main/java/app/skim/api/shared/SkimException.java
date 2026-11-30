package app.skim.api.shared;

import app.skim.contract.model.ErrorCode;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;

/**
 * Erreur métier traduite en Problem Details (RFC 9457) avec un {@code code} stable du contrat (ADR 0003).
 * Les propriétés supplémentaires (par exemple {@code issues}) sont ajoutées au corps de la réponse.
 */
public class SkimException extends RuntimeException {

    private final ErrorCode code;
    private final HttpStatus status;
    private final Map<String, Object> properties;
    private final Map<String, String> headers;

    public SkimException(ErrorCode code, HttpStatus status, String detail) {
        this(code, status, detail, Map.of());
    }

    public SkimException(ErrorCode code, HttpStatus status, String detail, Map<String, Object> properties) {
        this(code, status, detail, properties, Map.of());
    }

    public SkimException(
            ErrorCode code, HttpStatus status, String detail, Map<String, Object> properties, Map<String, String> headers) {
        super(detail);
        this.code = code;
        this.status = status;
        this.properties = Map.copyOf(new LinkedHashMap<>(properties));
        this.headers = Map.copyOf(headers);
    }

    /** Ressource inexistante ou hors du périmètre de l'utilisateur : la réponse ne distingue pas les deux cas. */
    public static SkimException notFound() {
        return new SkimException(ErrorCode.NOT_FOUND, HttpStatus.NOT_FOUND, "Ressource introuvable.");
    }

    public static SkimException invalidInput(String detail) {
        return new SkimException(ErrorCode.INVALID_INPUT, HttpStatus.BAD_REQUEST, detail);
    }

    /** Refus d'une règle métier portant sur un champ : même format que les erreurs de validation. */
    public static SkimException invalidField(String field, String message) {
        return new SkimException(ErrorCode.INVALID_INPUT, HttpStatus.BAD_REQUEST, "Requête invalide.",
                Map.of("fieldErrors", java.util.List.of(Map.of("field", field, "message", message))));
    }

    public ErrorCode code() {
        return code;
    }

    public HttpStatus status() {
        return status;
    }

    public Map<String, Object> properties() {
        return properties;
    }

    /** En-têtes de réponse (par exemple {@code Retry-After}). */
    public Map<String, String> headers() {
        return headers;
    }
}
