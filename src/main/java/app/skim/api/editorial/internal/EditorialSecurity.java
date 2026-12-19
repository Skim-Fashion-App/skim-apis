package app.skim.api.editorial.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Inspirations : lues par les abonnés, rédigées par toute l'équipe (ADR 0021). */
@Component
class EditorialSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/inspirations/**", "/api/v1/inspirations").hasRole("USER");
        routes.requestMatchers("/api/v1/editorial/**").hasAnyRole("CURATOR", "ADMIN");
    }
}
