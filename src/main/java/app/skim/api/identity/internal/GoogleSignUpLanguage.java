package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Arrays;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;

/**
 * Langue demandée au démarrage de la connexion Google ({@code ?language=en}), gardée dans la session le temps
 * de l'aller-retour chez Google, puis appliquée si la connexion crée un compte (ADR 0008).
 */
final class GoogleSignUpLanguage {

    private static final String ATTRIBUTE = GoogleSignUpLanguage.class.getName();

    private GoogleSignUpLanguage() {}

    /** Enveloppe le résolveur de Spring : chaque départ vers Google enregistre (ou efface) la langue demandée. */
    static OAuth2AuthorizationRequestResolver remembering(OAuth2AuthorizationRequestResolver delegate) {
        return new OAuth2AuthorizationRequestResolver() {
            @Override
            public OAuth2AuthorizationRequest resolve(HttpServletRequest request) {
                return remember(request, delegate.resolve(request));
            }

            @Override
            public OAuth2AuthorizationRequest resolve(HttpServletRequest request, String clientRegistrationId) {
                return remember(request, delegate.resolve(request, clientRegistrationId));
            }
        };
    }

    /** Langue demandée au départ, retirée de la session ; {@code null} si aucune langue connue n'a été demandée. */
    static Language consume(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        Object language = session.getAttribute(ATTRIBUTE);
        session.removeAttribute(ATTRIBUTE);
        return language instanceof Language known ? known : null;
    }

    private static OAuth2AuthorizationRequest remember(HttpServletRequest request, OAuth2AuthorizationRequest authorization) {
        if (authorization == null) {
            return null;
        }
        String code = request.getParameter("language");
        Language requested = Arrays.stream(Language.values()).filter(l -> l.code().equals(code)).findFirst().orElse(null);
        HttpSession session = request.getSession();
        if (requested == null) {
            session.removeAttribute(ATTRIBUTE); // pas de langue d'une tentative précédente
        } else {
            session.setAttribute(ATTRIBUTE, requested);
        }
        return authorization;
    }
}
