package app.skim.api.team.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/** Administration : administrateurs seulement (ADR 0010) ; demande de Premium et codes promo : abonnés (ADR 0019, 0029). */
@Component
class TeamSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/admin/**").hasRole("ADMIN");
        // Demande de Premium : abonnés seulement (ADR 0019).
        routes.requestMatchers("/api/v1/me/premium-request").hasRole("USER");
        // Utilisation d'un code promo : abonnés seulement (ADR 0029).
        routes.requestMatchers("/api/v1/me/promo-code-redemptions").hasRole("USER");
    }
}
