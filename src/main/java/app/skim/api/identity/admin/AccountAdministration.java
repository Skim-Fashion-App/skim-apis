package app.skim.api.identity.admin;

import app.skim.api.identity.Language;
import app.skim.api.identity.Plan;
import app.skim.api.identity.UserRole;
import app.skim.api.shared.PageResult;
import java.util.Optional;
import java.util.UUID;

/** Administration des comptes (module team) : liste des abonnés, forfait, comptes de l'équipe. */
public interface AccountAdministration {

    PageResult<SubscriberAccount> searchSubscribers(SubscriberCriteria criteria, int page, int size);

    Optional<SubscriberAccount> subscriber(UUID id);

    /** Change le forfait d'un abonné (en attendant Stripe) ; 404 si le compte n'est pas un abonné. */
    SubscriberAccount changeSubscription(UUID subscriberId, Plan plan, boolean tester);

    PageResult<StaffAccount> staff(UserRole role, int page, int size);

    /** Crée un compte de l'équipe sans mot de passe et l'invite (ADR 0009). */
    StaffAccount createStaffMember(String email, String firstName, UserRole role, Language language);
}
