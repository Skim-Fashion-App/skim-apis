package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.Serializable;
import java.util.Arrays;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.util.StringUtils;

/**
 * Options demandées au démarrage de la connexion Google ({@code ?language=en&promoCode=BIENVENUE}), gardées dans
 * la session le temps de l'aller-retour chez Google, puis appliquées si la connexion crée un compte
 * (ADR 0020 pour la langue, ADR 0029 pour le code promo).
 *
 * @param language {@code null} si aucune langue connue n'a été demandée
 * @param promoCode {@code null} si aucun code n'a été saisi
 */
record GoogleSignUpOptions(Language language, String promoCode) implements Serializable {

    private static final String ATTRIBUTE = GoogleSignUpOptions.class.getName();
    private static final GoogleSignUpOptions NONE = new GoogleSignUpOptions(null, null);

    /** Enveloppe le résolveur de Spring : chaque départ vers Google enregistre les options demandées. */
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

    /** Options demandées au départ, retirées de la session. */
    static GoogleSignUpOptions consume(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return NONE;
        }
        Object options = session.getAttribute(ATTRIBUTE);
        session.removeAttribute(ATTRIBUTE);
        return options instanceof GoogleSignUpOptions known ? known : NONE;
    }

    private static OAuth2AuthorizationRequest remember(HttpServletRequest request, OAuth2AuthorizationRequest authorization) {
        if (authorization == null) {
            return null;
        }
        String code = request.getParameter("language");
        Language language = Arrays.stream(Language.values()).filter(l -> l.code().equals(code)).findFirst().orElse(null);
        String promoCode = request.getParameter("promoCode");
        // Un nouveau départ remplace toujours les options d'une tentative précédente.
        request.getSession().setAttribute(ATTRIBUTE,
                new GoogleSignUpOptions(language, StringUtils.hasText(promoCode) ? promoCode.trim() : null));
        return authorization;
    }
}
