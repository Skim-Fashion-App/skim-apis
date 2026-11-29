package app.skim.api.identity.internal;

import app.skim.api.shared.AttemptLimiter.Limit;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/** Réglages du module identity ({@code skim.identity.*}, ADR 0007 et 0009). */
@Validated
@ConfigurationProperties(prefix = "skim.identity")
public record IdentityProperties(
        @NotNull Duration resetTokenTtl,
        @NotNull Duration invitationTtl,
        @Valid @NotNull BootstrapAdmin bootstrapAdmin,
        @Valid @NotNull Limits limits,
        Google google) {

    public record BootstrapAdmin(String email, String firstName) {}

    public record Limits(
            @NotNull Limit signInPerEmail,
            @NotNull Limit signInPerIp,
            @NotNull Limit signUpPerIp,
            @NotNull Limit resetRequestPerEmail,
            @NotNull Limit resetRequestPerIp,
            @NotNull Limit resetConfirmationPerIp) {}

    /**
     * Points d'accès du fournisseur ; vides en production (ceux de Google sont utilisés), renseignés
     * par les tests pour simuler le fournisseur sans appeler Google.
     */
    public record Google(String authorizationUri, String tokenUri, String jwkSetUri, String userInfoUri) {}

    public IdentityProperties {
        google = google == null ? new Google(null, null, null, null) : google;
    }
}
