package app.skim.api.identity.internal;

import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.SessionUser;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
class SessionCurrentUserProvider implements CurrentUserProvider {

    @Override
    public SessionUser require() {
        return find().orElseThrow(() ->
                new SkimException(ErrorCode.UNAUTHENTICATED, HttpStatus.UNAUTHORIZED, "Authentification requise."));
    }

    @Override
    public Optional<SessionUser> find() {
        return SecurityContextHolder.getContext().getAuthentication() instanceof AccountAuthentication account
                ? Optional.of(account.user())
                : Optional.empty();
    }
}
