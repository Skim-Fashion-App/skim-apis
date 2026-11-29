package app.skim.api.shared;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.time.Duration;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Configuration propre à Skim, lue dans l'environnement (variables {@code SKIM_*}).
 *
 * @param allowedOrigins origines autorisées par CORS, explicites (jamais {@code *}, ADR 0006)
 * @param clientAppUrl URL de l'application client (liens des e-mails, retour de la connexion Google)
 * @param backofficeAppUrl URL du back office (liens des e-mails destinés à l'équipe)
 * @param cookie réglages des cookies de session et CSRF
 */
@Validated
@ConfigurationProperties(prefix = "skim")
public record SkimProperties(
        @NotEmpty List<String> allowedOrigins,
        @NotNull URI clientAppUrl,
        @NotNull URI backofficeAppUrl,
        @Valid @NotNull Cookie cookie) {

    public SkimProperties {
        allowedOrigins = List.copyOf(allowedOrigins == null ? List.of() : allowedOrigins);
        for (String origin : allowedOrigins) {
            if (origin.contains("*")) {
                throw new IllegalArgumentException("skim.allowed-origins ne doit contenir aucun joker : " + origin);
            }
            URI uri = URI.create(origin);
            if (uri.getScheme() == null || uri.getHost() == null || (uri.getPath() != null && !uri.getPath().isEmpty())) {
                throw new IllegalArgumentException("Origine invalide (schéma://hôte[:port] attendu) : " + origin);
            }
        }
    }

    /**
     * @param domain domaine parent commun aux trois applications (par exemple {@code skim.app}) ; vide = hôte de l'API
     * @param secure attribut {@code Secure} ; seul le profil {@code dev} le désactive, pour {@code http://localhost}
     * @param sessionIdleTimeout durée d'inactivité au-delà de laquelle la session expire
     */
    public record Cookie(String domain, boolean secure, @NotNull Duration sessionIdleTimeout) {}
}
