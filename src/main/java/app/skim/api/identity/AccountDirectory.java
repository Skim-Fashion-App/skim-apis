package app.skim.api.identity;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/** Annuaire des comptes, sans donnée de contact (ADR 0010). */
public interface AccountDirectory {

    Optional<AccountSummary> find(UUID id);

    Map<UUID, AccountSummary> findAll(Collection<UUID> ids);

    /** Identifiants de tous les abonnés Premium (testeurs compris). */
    List<UUID> premiumSubscriberIds();

    /** Abonnés par forfait, et inscriptions depuis {@code since} (tableau de bord). */
    SubscriberStats subscriberStats(Instant since);
}
