package app.skim.api.commerce.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

/**
 * Panier et commandes : abonnés seulement, chacun les siens (ADR 0023, 0024). Les routes d'administration des
 * commandes relèvent de la règle des routes d'administration du module {@code team} (administrateurs).
 */
@Component
class CommerceSecurity implements HttpSecurityContributor {

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers("/api/v1/cart", "/api/v1/cart/**", "/api/v1/orders", "/api/v1/orders/**").hasRole("USER");
    }
}
