package app.skim.api.identity.internal;

import app.skim.api.identity.Feature;
import app.skim.api.identity.Language;
import app.skim.api.identity.Plan;
import app.skim.api.identity.SessionUser;
import app.skim.api.identity.UserRole;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapKeyEnumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.Instant;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

/** Compte (table {@code app_user}). Ne sort jamais du module identity. */
@Entity
@Table(name = "app_user")
public class AccountEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private Plan plan;

    @Column(name = "is_tester", nullable = false)
    private boolean tester;

    /** Fin du Premium offert par un code promo ; {@code null} sinon (ADR 0029). */
    @Column(name = "premium_ends_at")
    private Instant premiumEndsAt;

    /** Fonctionnalités offertes par un code promo, avec leur date de fin (ADR 0029). Lues avec le compte, à chaque requête. */
    @ElementCollection(fetch = FetchType.EAGER)
    @Fetch(FetchMode.SUBSELECT)
    @CollectionTable(name = "feature_grant", joinColumns = @JoinColumn(name = "user_id"))
    @MapKeyColumn(name = "feature")
    @MapKeyEnumerated(EnumType.STRING)
    @Column(name = "ends_at", nullable = false)
    private Map<Feature, Instant> featureGrants = new HashMap<>();

    @Convert(converter = LanguageConverter.class)
    @Column(nullable = false)
    private Language language;

    @Column(name = "onboarding_completed", nullable = false)
    private boolean onboardingCompleted;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Version
    private long version;

    protected AccountEntity() {}

    private AccountEntity(String email, String firstName, UserRole role, Plan plan, Language language, Instant now) {
        this.id = UUID.randomUUID();
        this.email = Objects.requireNonNull(email);
        this.firstName = Objects.requireNonNull(firstName);
        this.role = Objects.requireNonNull(role);
        this.plan = plan;
        this.language = Objects.requireNonNull(language);
        this.createdAt = now;
        this.updatedAt = now;
    }

    /** Nouvel abonné : rôle USER, forfait gratuit (ADR 0005). */
    static AccountEntity newSubscriber(String email, String firstName, Language language, Instant now) {
        return new AccountEntity(email, firstName, UserRole.USER, Plan.FREE, language, now);
    }

    /** Nouveau membre de l'équipe, sans mot de passe : il le définit par invitation (ADR 0009). */
    static AccountEntity newStaffMember(String email, String firstName, UserRole role, Language language, Instant now) {
        if (!role.isStaff()) {
            throw new IllegalArgumentException("Rôle de l'équipe attendu : " + role);
        }
        return new AccountEntity(email, firstName, role, null, language, now);
    }

    void changePassword(String newHash, Instant now) {
        this.passwordHash = Objects.requireNonNull(newHash);
        this.updatedAt = now;
    }

    void completeOnboarding(Instant now) {
        this.onboardingCompleted = true;
        this.updatedAt = now;
    }

    void changeLanguage(Language language, Instant now) {
        this.language = Objects.requireNonNull(language);
        this.updatedAt = now;
    }

    void changeSubscription(Plan plan, boolean tester, Instant now) {
        if (role.isStaff()) {
            throw new IllegalStateException("Un compte de l'équipe n'a pas de forfait");
        }
        this.plan = Objects.requireNonNull(plan);
        this.tester = tester && plan == Plan.PREMIUM;
        this.premiumEndsAt = null; // un forfait choisi par un administrateur n'a pas de fin
        this.updatedAt = now;
    }

    /** Premium offert par un code promo jusqu'à {@code endsAt} (ADR 0029). */
    void offerPremiumUntil(Instant endsAt, Instant now) {
        if (role.isStaff()) {
            throw new IllegalStateException("Un compte de l'équipe n'a pas de forfait");
        }
        this.plan = Plan.PREMIUM;
        this.tester = false;
        this.premiumEndsAt = Objects.requireNonNull(endsAt);
        this.updatedAt = now;
    }

    /** Fonctionnalité offerte par un code promo jusqu'à {@code endsAt} (ADR 0029). */
    void grantFeatureUntil(Feature feature, Instant endsAt, Instant now) {
        if (role.isStaff()) {
            throw new IllegalStateException("Un compte de l'équipe n'a pas de fonctionnalités");
        }
        featureGrants.put(feature, Objects.requireNonNull(endsAt));
        this.updatedAt = now;
    }

    /** Fonctionnalités accessibles : toutes pour un Premium, sinon celles offertes ; aucune pour l'équipe. */
    Set<Feature> features() {
        if (role.isStaff()) {
            return Set.of();
        }
        return plan == Plan.PREMIUM ? EnumSet.allOf(Feature.class) : Set.copyOf(featureGrants.keySet());
    }

    SessionUser toSessionUser() {
        return new SessionUser(id, role, plan, language, onboardingCompleted, features());
    }

    public UUID id() {
        return id;
    }

    public String email() {
        return email;
    }

    Optional<String> passwordHash() {
        return Optional.ofNullable(passwordHash);
    }

    public String firstName() {
        return firstName;
    }

    public UserRole role() {
        return role;
    }

    public Plan plan() {
        return plan;
    }

    public boolean tester() {
        return tester;
    }

    public Optional<Instant> premiumEndsAt() {
        return Optional.ofNullable(premiumEndsAt);
    }

    public Map<Feature, Instant> featureGrants() {
        return Map.copyOf(featureGrants);
    }

    public Language language() {
        return language;
    }

    public boolean onboardingCompleted() {
        return onboardingCompleted;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
