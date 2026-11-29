package app.skim.api.shared.security;

import app.skim.api.shared.HttpSecurityContributor;
import app.skim.api.shared.SkimProperties;
import java.time.Duration;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter.ReferrerPolicy;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Sécurité HTTP (ADR 0006 et 0010) : session côté serveur, CSRF pour SPA, CORS explicite,
 * en-têtes de sécurité, erreurs au format Problem Details. Chaque module déclare l'accès à ses routes
 * par un {@link HttpSecurityContributor} ; tout ce qui n'est déclaré par aucun module est refusé.
 */
@Configuration(proxyBeanMethods = false)
class SecurityConfiguration {

    static final String CSRF_HEADER = "X-XSRF-TOKEN";
    static final String CSRF_COOKIE = "XSRF-TOKEN";

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            SkimProperties properties,
            ProblemSecurityHandlers problems,
            CsrfTokenRepository csrfTokenRepository,
            SecurityContextRepository securityContextRepository,
            List<HttpSecurityContributor> contributors) throws Exception {
        http
                .authorizeHttpRequests(routes -> {
                    routes.requestMatchers(HttpMethod.GET, "/actuator/health", "/actuator/health/**", "/openapi.yaml")
                            .permitAll();
                    routes.requestMatchers("/error").permitAll();
                    contributors.forEach(contributor -> contributor.authorize(routes));
                    routes.anyRequest().denyAll();
                })
                .securityContext(context -> context.securityContextRepository(securityContextRepository))
                .csrf(csrf -> csrf
                        .csrfTokenRepository(csrfTokenRepository)
                        .csrfTokenRequestHandler(new SpaCsrfTokenRequestHandler()))
                .cors(Customizer.withDefaults())
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint(problems)
                        .accessDeniedHandler(problems))
                .headers(headers -> headers
                        .contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'none'; frame-ancestors 'none'"))
                        .frameOptions(frame -> frame.deny())
                        .referrerPolicy(referrer -> referrer.policy(ReferrerPolicy.NO_REFERRER)))
                .requestCache(cache -> cache.disable())
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .anonymous(Customizer.withDefaults());
        for (HttpSecurityContributor contributor : contributors) {
            contributor.configure(http);
        }
        return http.build();
    }

    /** Contexte de sécurité enregistré dans la session (Spring Session JDBC). */
    @Bean
    SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    /** Cookie {@code XSRF-TOKEN} lisible par le front, même domaine et mêmes attributs que la session. */
    @Bean
    CsrfTokenRepository csrfTokenRepository(SkimProperties properties) {
        SkimProperties.Cookie cookie = properties.cookie();
        CookieCsrfTokenRepository repository = CookieCsrfTokenRepository.withHttpOnlyFalse();
        repository.setCookieName(CSRF_COOKIE);
        repository.setHeaderName(CSRF_HEADER);
        repository.setCookieCustomizer(builder -> {
            builder.path("/").secure(cookie.secure()).sameSite("Lax");
            if (StringUtils.hasText(cookie.domain())) {
                builder.domain(cookie.domain());
            }
        });
        return repository;
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource(SkimProperties properties) {
        CorsConfiguration cors = new CorsConfiguration();
        cors.setAllowedOrigins(properties.allowedOrigins());
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        cors.setAllowedHeaders(List.of("Content-Type", "Accept", "Accept-Language", CSRF_HEADER));
        cors.setExposedHeaders(List.of("Retry-After"));
        cors.setAllowCredentials(true);
        cors.setMaxAge(Duration.ofHours(1));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", cors);
        return source;
    }
}
