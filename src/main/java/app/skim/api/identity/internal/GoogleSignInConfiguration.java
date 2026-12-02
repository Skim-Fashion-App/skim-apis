package app.skim.api.identity.internal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.util.StringUtils;

/**
 * Enregistrement Google (ADR 0008), créé seulement si {@code GOOGLE_CLIENT_ID} et {@code GOOGLE_CLIENT_SECRET}
 * sont définis. Sans eux, l'API démarre et la route de connexion Google renvoie 404.
 */
@Configuration(proxyBeanMethods = false)
@Conditional(GoogleSignInConfiguration.GoogleConfigured.class)
class GoogleSignInConfiguration {

    static final String REGISTRATION_ID = "google";
    static final String AUTHORIZATION_BASE_URI = "/api/v1/auth/oauth2/authorization";
    static final String CALLBACK_BASE_URI = "/api/v1/auth/oauth2/callback";

    @Bean
    ClientRegistrationRepository clientRegistrationRepository(Environment environment, IdentityProperties properties) {
        IdentityProperties.Google endpoints = properties.google();
        ClientRegistration.Builder google = CommonOAuth2Provider.GOOGLE.getBuilder(REGISTRATION_ID)
                .clientId(environment.getRequiredProperty("GOOGLE_CLIENT_ID"))
                .clientSecret(environment.getRequiredProperty("GOOGLE_CLIENT_SECRET"))
                .redirectUri("{baseUrl}" + CALLBACK_BASE_URI + "/{registrationId}")
                .scope("openid", "profile", "email");
        if (StringUtils.hasText(endpoints.authorizationUri())) {
            google.authorizationUri(endpoints.authorizationUri());
        }
        if (StringUtils.hasText(endpoints.tokenUri())) {
            google.tokenUri(endpoints.tokenUri());
        }
        if (StringUtils.hasText(endpoints.jwkSetUri())) {
            google.jwkSetUri(endpoints.jwkSetUri());
        }
        if (StringUtils.hasText(endpoints.userInfoUri())) {
            google.userInfoUri(endpoints.userInfoUri());
        }
        return new InMemoryClientRegistrationRepository(google.build());
    }

    static class GoogleConfigured implements Condition {
        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            Environment environment = context.getEnvironment();
            return StringUtils.hasText(environment.getProperty("GOOGLE_CLIENT_ID"))
                    && StringUtils.hasText(environment.getProperty("GOOGLE_CLIENT_SECRET"));
        }
    }
}
