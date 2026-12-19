package app.skim.api.tryon.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Essayage : abonnés seulement, chacun son quota (ADR 0025). */
@Component
class TryOnSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/try-on/**").hasRole("USER");
    }
}
