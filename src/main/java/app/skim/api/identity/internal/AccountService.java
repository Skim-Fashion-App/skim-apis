package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import app.skim.api.identity.PromoCodeEnteredAtSignUp;
import app.skim.api.identity.UserRole;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/** Règles des comptes : inscription, authentification, jetons, comptes de l'équipe, Google (ADR 0005 à 0009). */
@Service
public class AccountService {

    private final AccountRepository accounts;
    private final OAuthIdentityRepository identities;
    private final AccountTokenRepository tokens;
    private final PasswordEncoder passwordEncoder;
    private final AccountEmails emails;
    private final ApplicationEventPublisher events;
    private final IdentityProperties properties;
    private final Clock clock;
    /** Empreinte factice : vérifiée quand le compte n'existe pas, pour que la durée ne le révèle pas. */
    private final String dummyHash;

    AccountService(
            AccountRepository accounts,
            OAuthIdentityRepository identities,
            AccountTokenRepository tokens,
            PasswordEncoder passwordEncoder,
            AccountEmails emails,
            ApplicationEventPublisher events,
            IdentityProperties properties,
            Clock clock) {
        this.accounts = accounts;
        this.identities = identities;
        this.tokens = tokens;
        this.passwordEncoder = passwordEncoder;
        this.emails = emails;
        this.events = events;
        this.properties = properties;
        this.clock = clock;
        this.dummyHash = passwordEncoder.encode(SecretTokens.generate());
    }

    @Transactional(readOnly = true)
    public Optional<AccountEntity> find(UUID id) {
        return accounts.findById(id);
    }

    /**
     * Inscription par e-mail. Un code promo éventuel est appliqué dans la même transaction : s'il est refusé,
     * le compte n'est pas créé (ADR 0029).
     */
    @Transactional
    public AccountEntity signUp(String firstName, String email, String password, Language language, String promoCode) {
        String name = requireFirstName(firstName);
        String normalized = EmailAddresses.normalize(email);
        if (accounts.existsByEmail(normalized)) {
            throw emailAlreadyUsed();
        }
        AccountEntity account = AccountEntity.newSubscriber(normalized, name, language, clock.instant());
        account.changePassword(passwordEncoder.encode(password), clock.instant());
        try {
            accounts.saveAndFlush(account);
        } catch (DataIntegrityViolationException e) {
            throw emailAlreadyUsed(); // inscription simultanée avec la même adresse
        }
        applyPromoCode(account, promoCode);
        return account;
    }

    /** Compte correspondant aux identifiants, ou vide ; durée comparable dans tous les cas. */
    @Transactional(readOnly = true)
    public Optional<AccountEntity> authenticate(String email, String password) {
        Optional<AccountEntity> account = accounts.findByEmail(EmailAddresses.normalize(email));
        String hash = account.flatMap(AccountEntity::passwordHash).orElse(dummyHash);
        boolean matches = passwordEncoder.matches(password, hash);
        return matches && account.flatMap(AccountEntity::passwordHash).isPresent() ? account : Optional.empty();
    }

    /** Envoie un lien de réinitialisation si le compte existe ; sans effet visible sinon. */
    @Transactional
    public void requestPasswordReset(String email) {
        accounts.findByEmail(EmailAddresses.normalize(email)).ifPresent(account -> {
            String token = issueToken(account, TokenPurpose.PASSWORD_RESET, properties.resetTokenTtl());
            events.publishEvent(new AccountEmailRequested(
                    emails.passwordReset(account, token, properties.resetTokenTtl())));
        });
    }

    /**
     * Définit un nouveau mot de passe à partir d'un jeton de réinitialisation ou d'invitation, puis
     * invalide tous les jetons du compte. Renvoie le compte, dont l'appelant ferme toutes les sessions.
     */
    @Transactional
    public UUID confirmPasswordReset(String token, String newPassword) {
        Instant now = clock.instant();
        AccountTokenEntity stored = tokens.findByTokenHash(SecretTokens.hash(token))
                .filter(t -> t.isUsable(now))
                .orElseThrow(() -> new SkimException(ErrorCode.RESET_TOKEN_INVALID, HttpStatus.BAD_REQUEST,
                        "Lien de réinitialisation inconnu, expiré ou déjà utilisé."));
        AccountEntity account = accounts.findById(stored.userId()).orElseThrow(SkimException::notFound);
        account.changePassword(passwordEncoder.encode(newPassword), now);
        stored.markUsed(now);
        tokens.invalidateAll(account.id(), now);
        return account.id();
    }

    /** Crée un compte de l'équipe sans mot de passe et lui envoie une invitation (ADR 0009). */
    @Transactional
    public AccountEntity createStaffMember(String email, String firstName, UserRole role, Language language) {
        String normalized = EmailAddresses.normalize(email);
        if (accounts.existsByEmail(normalized)) {
            throw emailAlreadyUsed();
        }
        AccountEntity account = accounts.saveAndFlush(
                AccountEntity.newStaffMember(normalized, requireFirstName(firstName), role, language, clock.instant()));
        String token = issueToken(account, TokenPurpose.INVITATION, properties.invitationTtl());
        events.publishEvent(new AccountEmailRequested(emails.invitation(account, token, properties.invitationTtl())));
        return account;
    }

    @Transactional(readOnly = true)
    public boolean adminExists() {
        return accounts.existsByRole(UserRole.ADMIN);
    }

    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return accounts.existsByEmail(EmailAddresses.normalize(email));
    }

    /**
     * Connexion Google (ADR 0008) : compte déjà lié, sinon rattachement par e-mail vérifié à un compte
     * abonné, sinon création d'un compte abonné. Jamais pour un compte de l'équipe.
     *
     * @param requestedLanguage langue de l'application client, appliquée au seul compte créé ; {@code null} :
     *     langue de la locale Google
     * @param promoCode code promo appliqué au seul compte créé, dans la même transaction (ADR 0029)
     */
    @Transactional
    public AccountEntity signInWithGoogle(GoogleProfile google, Language requestedLanguage, String promoCode) {
        if (!StringUtils.hasText(google.subject())) {
            throw new GoogleSignInRefused(GoogleSignInRefused.Reason.GOOGLE_SIGN_IN_FAILED);
        }
        Optional<AccountEntity> linked = identities.findByProviderAndSubject(OAuthIdentityEntity.GOOGLE, google.subject())
                .flatMap(identity -> accounts.findById(identity.userId()));
        if (linked.isPresent()) {
            return refuseStaff(linked.get());
        }
        if (!google.emailVerified() || !StringUtils.hasText(google.email())) {
            throw new GoogleSignInRefused(GoogleSignInRefused.Reason.GOOGLE_EMAIL_NOT_VERIFIED);
        }
        String email = EmailAddresses.normalize(google.email());
        Instant now = clock.instant();
        AccountEntity account = accounts.findByEmail(email)
                .map(this::refuseStaff)
                .orElseGet(() -> {
                    AccountEntity created = accounts.saveAndFlush(AccountEntity.newSubscriber(
                            email, firstNameFrom(google),
                            requestedLanguage != null ? requestedLanguage : Language.closestTo(google.locale()), now));
                    applyPromoCode(created, promoCode);
                    return created;
                });
        if (!identities.existsByUserIdAndProvider(account.id(), OAuthIdentityEntity.GOOGLE)) {
            identities.save(new OAuthIdentityEntity(account.id(), OAuthIdentityEntity.GOOGLE, google.subject(), now));
        }
        return account;
    }

    /** Publié dans la transaction : le module des codes promo l'applique tout de suite, ou annule l'inscription. */
    private void applyPromoCode(AccountEntity account, String promoCode) {
        if (StringUtils.hasText(promoCode)) {
            events.publishEvent(new PromoCodeEnteredAtSignUp(account.id(), promoCode.trim()));
        }
    }

    private AccountEntity refuseStaff(AccountEntity account) {
        if (account.role().isStaff()) {
            throw new GoogleSignInRefused(GoogleSignInRefused.Reason.GOOGLE_NOT_ALLOWED_FOR_STAFF);
        }
        return account;
    }

    private String issueToken(AccountEntity account, TokenPurpose purpose, Duration ttl) {
        Instant now = clock.instant();
        tokens.invalidateAll(account.id(), now); // une nouvelle demande invalide les précédentes
        String token = SecretTokens.generate();
        tokens.save(new AccountTokenEntity(account.id(), purpose, SecretTokens.hash(token), now, now.plus(ttl)));
        return token;
    }

    private static String firstNameFrom(GoogleProfile google) {
        String name = StringUtils.hasText(google.givenName())
                ? google.givenName().trim()
                : google.email().substring(0, google.email().indexOf('@'));
        return name.length() > 60 ? name.substring(0, 60) : name;
    }

    private static String requireFirstName(String firstName) {
        if (!StringUtils.hasText(firstName)) {
            throw SkimException.invalidInput("Le prénom est obligatoire.");
        }
        return firstName.trim();
    }

    private static SkimException emailAlreadyUsed() {
        return new SkimException(ErrorCode.EMAIL_ALREADY_USED, HttpStatus.CONFLICT, "Cette adresse est déjà utilisée.");
    }
}
