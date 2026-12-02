package app.skim.api.profile.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Profil, adresse et quiz : abonnés seulement ; préférences : tout compte connecté (ADR 0010, 0011). */
@Component
class ProfileSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers(HttpMethod.PUT, "/api/v1/me/preferences").authenticated();
        routes.requestMatchers("/api/v1/me/profile", "/api/v1/me/profile/**", "/api/v1/me/shipping-address",
                "/api/v1/quiz/**").hasRole("USER");
    }
}
