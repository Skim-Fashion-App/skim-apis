package app.skim.api.catalog.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Le catalogue n'a de sens qu'à travers un profil : abonnés seulement (ADR 0012). */
@Component
class CatalogSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers(HttpMethod.GET, "/api/v1/catalog/**").hasRole("USER");
    }
}
