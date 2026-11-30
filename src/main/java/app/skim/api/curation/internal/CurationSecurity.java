package app.skim.api.curation.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Curation : curateurs et administrateurs ; le périmètre par abonné est vérifié dans le service (ADR 0010). */
@Component
class CurationSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/curation/**").hasAnyRole("CURATOR", "ADMIN");
    }
}
