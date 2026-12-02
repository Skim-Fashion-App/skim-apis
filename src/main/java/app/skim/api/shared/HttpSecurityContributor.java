package app.skim.api.shared;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

/**
 * Contribution d'un module à la chaîne de sécurité HTTP, rassemblée par la configuration de {@code shared}
 * (ADR 0010). Chaque module déclare l'accès à ses propres routes ; ce qui n'est déclaré par personne est refusé.
 */
public interface HttpSecurityContributor {

    /** Règles d'accès par rôle aux routes du module. */
    default void authorize(
            AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {}

    /** Réglages supplémentaires de la chaîne (filtres, connexion OAuth2…). */
    default void configure(HttpSecurity http) throws Exception {}
}
