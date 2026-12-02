package app.skim.api.identity.internal;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Relit le compte en base à chaque requête (ADR 0005) : un changement de rôle ou de forfait prend effet
 * à la requête suivante, et un compte supprimé perd immédiatement l'accès. Toute authentification
 * qui n'est pas une {@link AccountAuthentication} (par exemple un reste de connexion OAuth2) est ignorée.
 * N'est pas un composant Spring, pour ne pas être enregistré aussi comme filtre de servlet global.
 */
final class SessionAccountFilter extends OncePerRequestFilter {

    private final AccountService accounts;

    SessionAccountFilter(AccountService accounts) {
        this.accounts = accounts;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        Authentication current = SecurityContextHolder.getContext().getAuthentication();
        if (current instanceof AccountAuthentication stored) {
            SecurityContext refreshed = SecurityContextHolder.createEmptyContext();
            accounts.find(stored.user().id())
                    .map(account -> new AccountAuthentication(account.toSessionUser()))
                    .ifPresent(refreshed::setAuthentication);
            SecurityContextHolder.setContext(refreshed);
        } else if (current != null && current.isAuthenticated() && !isAnonymous(current)) {
            SecurityContextHolder.clearContext();
        }
        chain.doFilter(request, response);
    }

    private static boolean isAnonymous(Authentication authentication) {
        return authentication instanceof org.springframework.security.authentication.AnonymousAuthenticationToken;
    }
}
