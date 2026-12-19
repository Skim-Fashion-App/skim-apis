package app.skim.api.occasions.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/**
 * Demandes sur occasion : envoyées par les abonnés (forfait Premium vérifié dans le service, erreur explicite),
 * traitées par l'équipe dans son périmètre (ADR 0022).
 */
@Component
class OccasionsSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/occasions", "/api/v1/occasions/**").hasRole("USER");
        routes.requestMatchers("/api/v1/curation/occasions", "/api/v1/curation/occasions/**").hasAnyRole("CURATOR", "ADMIN");
    }
}
