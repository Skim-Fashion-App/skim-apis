package app.skim.api.identity.admin;

import app.skim.api.identity.Language;
import app.skim.api.identity.OfferedBenefit;
import app.skim.api.identity.Plan;
import app.skim.api.identity.UserRole;
import app.skim.api.shared.PageResult;
import java.time.Instant;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Administration des comptes (module team) : liste des abonnés, forfait, comptes de l'équipe. */
public interface AccountAdministration {

    PageResult<SubscriberAccount> searchSubscribers(SubscriberCriteria criteria, int page, int size);

    Optional<SubscriberAccount> subscriber(UUID id);

    /** Change le forfait d'un abonné (en attendant Stripe) ; 404 si le compte n'est pas un abonné. */
    SubscriberAccount changeSubscription(UUID subscriberId, Plan plan, boolean tester);

    /**
     * Accorde l'avantage d'un code promo (ADR 0029). La durée part de la fin en cours de l'avantage s'il vient
     * déjà d'un code, sinon de maintenant. {@code 409 ALREADY_PREMIUM} si le compte a un Premium sans fin ;
     * 404 si le compte n'est pas un abonné.
     */
    void offer(UUID subscriberId, OfferedBenefit benefit);

    /**
     * Retire les avantages offerts arrivés à leur fin : le Premium offert repasse au gratuit, les fonctionnalités
     * offertes sont retirées. Renvoie les abonnés concernés.
     */
    Set<UUID> expireOfferedBenefits(Instant now);

    PageResult<StaffAccount> staff(UserRole role, int page, int size);

    /** Crée un compte de l'équipe sans mot de passe et l'invite (ADR 0009). */
    StaffAccount createStaffMember(String email, String firstName, UserRole role, Language language);
}
