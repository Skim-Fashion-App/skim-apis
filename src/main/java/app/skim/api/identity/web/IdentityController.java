package app.skim.api.identity.web;

import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.Language;
import app.skim.api.identity.internal.AccountEntity;
import app.skim.api.identity.internal.AccountService;
import app.skim.api.identity.internal.IdentityProperties;
import app.skim.api.identity.internal.SessionService;
import app.skim.api.shared.AttemptLimiter;
import app.skim.api.shared.SkimException;
import app.skim.contract.api.IdentityApi;
import app.skim.contract.model.CurrentUser;
import app.skim.contract.model.ErrorCode;
import app.skim.contract.model.PasswordResetConfirmation;
import app.skim.contract.model.PasswordResetRequest;
import app.skim.contract.model.NullablePlan;
import app.skim.contract.model.Role;
import app.skim.contract.model.SignInRequest;
import app.skim.contract.model.SignUpRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.ZoneOffset;
import java.util.Locale;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * Routes d'identité (tag {@code Identity}). La route de connexion Google n'atteint ce contrôleur que si
 * Google n'est pas configuré : sinon, le filtre OAuth2 de Spring Security la traite avant lui.
 */
@RestController
class IdentityController implements IdentityApi {

    private final AccountService accounts;
    private final SessionService sessions;
    private final CurrentUserProvider currentUser;
    private final AttemptLimiter limiter;
    private final IdentityProperties.Limits limits;
    private final HttpServletRequest request;
    private final HttpServletResponse response;

    IdentityController(
            AccountService accounts,
            SessionService sessions,
            CurrentUserProvider currentUser,
            AttemptLimiter limiter,
            IdentityProperties properties,
            HttpServletRequest request,
            HttpServletResponse response) {
        this.accounts = accounts;
        this.sessions = sessions;
        this.currentUser = currentUser;
        this.limiter = limiter;
        this.limits = properties.limits();
        this.request = request;
        this.response = response;
    }

    /** Le cookie XSRF-TOKEN est déposé par la chaîne de sécurité sur toute réponse qui n'en a pas. */
    @Override
    public ResponseEntity<Void> getCsrfToken() {
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<CurrentUser> signUp(SignUpRequest body) {
        limiter.consume("sign-up:ip:" + clientIp(), limits.signUpPerIp());
        Language language = body.getLanguage() == null ? Language.FR : Language.fromCode(body.getLanguage().getValue());
        AccountEntity account = accounts.signUp(body.getFirstName(), body.getEmail(), body.getPassword(), language);
        sessions.open(account, request, response);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(account));
    }

    @Override
    public ResponseEntity<CurrentUser> signIn(SignInRequest body) {
        limiter.consume("sign-in:ip:" + clientIp(), limits.signInPerIp());
        String emailKey = "sign-in:email:" + body.getEmail().trim().toLowerCase(Locale.ROOT);
        limiter.check(emailKey, limits.signInPerEmail());
        AccountEntity account = accounts.authenticate(body.getEmail(), body.getPassword()).orElseGet(() -> {
            limiter.recordFailure(emailKey, limits.signInPerEmail());
            throw new SkimException(ErrorCode.INVALID_CREDENTIALS, HttpStatus.UNAUTHORIZED,
                    "E-mail ou mot de passe incorrect.");
        });
        sessions.open(account, request, response);
        return ResponseEntity.ok(toDto(account));
    }

    @Override
    public ResponseEntity<Void> signOut() {
        sessions.close(request, response);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> startGoogleSignIn() {
        throw SkimException.notFound();
    }

    @Override
    public ResponseEntity<Void> requestPasswordReset(PasswordResetRequest body) {
        limiter.consume("reset-request:ip:" + clientIp(), limits.resetRequestPerIp());
        limiter.consume("reset-request:email:" + body.getEmail().trim().toLowerCase(Locale.ROOT),
                limits.resetRequestPerEmail());
        accounts.requestPasswordReset(body.getEmail());
        return ResponseEntity.accepted().build();
    }

    @Override
    public ResponseEntity<Void> confirmPasswordReset(PasswordResetConfirmation body) {
        limiter.consume("reset-confirmation:ip:" + clientIp(), limits.resetConfirmationPerIp());
        UUID accountId = accounts.confirmPasswordReset(body.getToken(), body.getNewPassword());
        sessions.closeAll(accountId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<CurrentUser> getCurrentUser() {
        AccountEntity account = accounts.find(currentUser.require().id()).orElseThrow(SkimException::notFound);
        return ResponseEntity.ok(toDto(account));
    }

    /** Adresse du client, telle que Tomcat l'a établie derrière un proxy de confiance (ADR 0007). */
    private String clientIp() {
        return request.getRemoteAddr();
    }

    static CurrentUser toDto(AccountEntity account) {
        boolean subscriber = !account.role().isStaff();
        return new CurrentUser(
                account.id(),
                account.email(),
                account.firstName(),
                Role.fromValue(account.role().name()),
                subscriber ? NullablePlan.fromValue(account.plan().name()) : null,
                subscriber ? account.onboardingCompleted() : null,
                app.skim.contract.model.Language.fromValue(account.language().code()),
                account.createdAt().atOffset(ZoneOffset.UTC));
    }
}
