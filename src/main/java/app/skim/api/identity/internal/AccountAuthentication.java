package app.skim.api.identity.internal;

import app.skim.api.identity.SessionUser;
import java.util.List;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

/**
 * Authentification Skim enregistrée dans la session. Son nom est l'identifiant du compte, ce qui permet
 * à Spring Session de retrouver (et fermer) toutes les sessions d'un compte. Le rôle et le forfait sont
 * relus en base à chaque requête par {@link SessionAccountFilter}.
 */
final class AccountAuthentication extends AbstractAuthenticationToken {

    private final SessionUser user;

    AccountAuthentication(SessionUser user) {
        super(List.of(new SimpleGrantedAuthority("ROLE_" + user.role().name())));
        this.user = user;
        setAuthenticated(true);
    }

    SessionUser user() {
        return user;
    }

    @Override
    public Object getCredentials() {
        return "";
    }

    @Override
    public Object getPrincipal() {
        return user;
    }

    @Override
    public String getName() {
        return user.id().toString();
    }
}
