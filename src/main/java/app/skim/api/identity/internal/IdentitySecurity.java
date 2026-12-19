package app.skim.api.identity.internal;

import app.skim.api.shared.HttpSecurityContributor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestCustomizers;
import org.springframework.security.web.context.SecurityContextHolderFilter;
import org.springframework.stereotype.Component;

/** Routes du module identity et connexion Google (ADR 0008, 0010). */
@Component
class IdentitySecurity implements HttpSecurityContributor {

    private final AccountService accounts;
    private final ObjectProvider<ClientRegistrationRepository> googleRegistrations;
    private final GoogleSignInHandlers googleHandlers;

    IdentitySecurity(
            AccountService accounts,
            ObjectProvider<ClientRegistrationRepository> googleRegistrations,
            GoogleSignInHandlers googleHandlers) {
        this.accounts = accounts;
        this.googleRegistrations = googleRegistrations;
        this.googleHandlers = googleHandlers;
    }

    @Override
    public void authorize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry routes) {
        routes.requestMatchers(HttpMethod.GET, "/api/v1/auth/csrf").permitAll();
        routes.requestMatchers(HttpMethod.POST,
                "/api/v1/auth/sign-up",
                "/api/v1/auth/sign-in",
                "/api/v1/auth/password-reset",
                "/api/v1/auth/password-reset/confirmation").permitAll();
        routes.requestMatchers(HttpMethod.GET,
                GoogleSignInConfiguration.AUTHORIZATION_BASE_URI + "/*",
                GoogleSignInConfiguration.CALLBACK_BASE_URI + "/*").permitAll();
        routes.requestMatchers(HttpMethod.POST, "/api/v1/auth/sign-out").authenticated();
        routes.requestMatchers(HttpMethod.GET, "/api/v1/me").authenticated();
    }

    @Override
    public void configure(HttpSecurity http) throws Exception {
        http.addFilterAfter(new SessionAccountFilter(accounts), SecurityContextHolderFilter.class);
        ClientRegistrationRepository registrations = googleRegistrations.getIfAvailable();
        if (registrations == null) {
            return;
        }
        DefaultOAuth2AuthorizationRequestResolver resolver = new DefaultOAuth2AuthorizationRequestResolver(
                registrations, GoogleSignInConfiguration.AUTHORIZATION_BASE_URI);
        resolver.setAuthorizationRequestCustomizer(OAuth2AuthorizationRequestCustomizers.withPkce());
        http.oauth2Login(oauth -> oauth
                .clientRegistrationRepository(registrations)
                // Page de connexion explicite : désactive la page générée par défaut sur /login.
                .loginPage(GoogleSignInConfiguration.AUTHORIZATION_BASE_URI + "/" + GoogleSignInConfiguration.REGISTRATION_ID)
                .authorizationEndpoint(endpoint -> endpoint
                        .baseUri(GoogleSignInConfiguration.AUTHORIZATION_BASE_URI)
                        .authorizationRequestResolver(GoogleSignUpLanguage.remembering(resolver)))
                .redirectionEndpoint(endpoint -> endpoint.baseUri(GoogleSignInConfiguration.CALLBACK_BASE_URI + "/*"))
                .successHandler(googleHandlers)
                .failureHandler(googleHandlers));
    }
}
