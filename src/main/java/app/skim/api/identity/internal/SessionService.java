package app.skim.api.identity.internal;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.UUID;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.session.FindByIndexNameSessionRepository;
import org.springframework.stereotype.Service;

/** Ouverture et fermeture des sessions (ADR 0006). */
@Service
public class SessionService {

    private final SecurityContextRepository contextRepository;
    private final CsrfTokenRepository csrfTokens;
    private final FindByIndexNameSessionRepository<?> sessions;

    SessionService(
            SecurityContextRepository contextRepository,
            CsrfTokenRepository csrfTokens,
            FindByIndexNameSessionRepository<?> sessions) {
        this.contextRepository = contextRepository;
        this.csrfTokens = csrfTokens;
        this.sessions = sessions;
    }

    /**
     * Ouvre une session pour le compte : nouvel identifiant de session (contre la fixation de session),
     * contexte de sécurité enregistré, nouveau jeton CSRF.
     */
    public void open(AccountEntity account, HttpServletRequest request, HttpServletResponse response) {
        HttpSession existing = request.getSession(false);
        if (existing != null) {
            request.changeSessionId();
        } else {
            request.getSession(true);
        }
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(new AccountAuthentication(account.toSessionUser()));
        SecurityContextHolder.setContext(context);
        contextRepository.saveContext(context, request, response);
        rotateCsrfToken(request, response);
    }

    /** Ferme la session courante et renouvelle le jeton CSRF. */
    public void close(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        rotateCsrfToken(request, response);
    }

    /** Ferme toutes les sessions d'un compte, sur tous ses appareils (réinitialisation du mot de passe). */
    public void closeAll(UUID accountId) {
        sessions.findByPrincipalName(accountId.toString()).keySet().forEach(sessions::deleteById);
    }

    private void rotateCsrfToken(HttpServletRequest request, HttpServletResponse response) {
        csrfTokens.saveToken(csrfTokens.generateToken(request), request, response);
    }
}
