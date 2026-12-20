package app.skim.api.identity.internal;

import app.skim.api.shared.SkimException;
import app.skim.api.shared.SkimProperties;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

/**
 * Fin du flux Google (ADR 0008) : l'authentification OAuth2 est remplacée par une session Skim, puis
 * redirection vers l'application client à une adresse fixée par configuration (jamais par la requête).
 */
@Component
class GoogleSignInHandlers implements AuthenticationSuccessHandler, AuthenticationFailureHandler {

    private static final Logger log = LoggerFactory.getLogger(GoogleSignInHandlers.class);

    private final AccountService accounts;
    private final SessionService sessions;
    private final SecurityContextRepository contextRepository;
    private final SkimProperties properties;

    GoogleSignInHandlers(
            AccountService accounts,
            SessionService sessions,
            SecurityContextRepository contextRepository,
            SkimProperties properties) {
        this.accounts = accounts;
        this.sessions = sessions;
        this.contextRepository = contextRepository;
        this.properties = properties;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException {
        try {
            if (!(authentication.getPrincipal() instanceof OidcUser oidc)) {
                throw new GoogleSignInRefused(GoogleSignInRefused.Reason.GOOGLE_SIGN_IN_FAILED);
            }
            GoogleSignUpOptions options = GoogleSignUpOptions.consume(request);
            AccountEntity account = accounts.signInWithGoogle(new GoogleProfile(
                    oidc.getSubject(),
                    oidc.getEmail(),
                    Boolean.TRUE.equals(oidc.getEmailVerified()),
                    oidc.getGivenName(),
                    oidc.getLocale()),
                    options.language(), options.promoCode());
            sessions.open(account, request, response);
            response.sendRedirect(callback("status=success"));
        } catch (GoogleSignInRefused refused) {
            refuse(request, response, refused.reason().name());
        } catch (SkimException promoCodeRefused) {
            // Code promo refusé à la création du compte (ADR 0029) : le compte n'a pas été créé.
            refuse(request, response, promoCodeRefused.code().getValue());
        }
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException ex)
            throws IOException {
        log.warn("Échec de la connexion Google : {}", ex.getClass().getSimpleName());
        refuse(request, response, GoogleSignInRefused.Reason.GOOGLE_SIGN_IN_FAILED.name());
    }

    /** Aucune authentification ne doit subsister dans la session après un refus. */
    private void refuse(HttpServletRequest request, HttpServletResponse response, String code) throws IOException {
        SecurityContextHolder.clearContext();
        contextRepository.saveContext(SecurityContextHolder.createEmptyContext(), request, response);
        response.sendRedirect(callback("status=error&code=" + URLEncoder.encode(code, StandardCharsets.UTF_8)));
    }

    private String callback(String query) {
        return properties.clientAppUrl().toString().replaceAll("/+$", "") + "/auth/callback?" + query;
    }
}
