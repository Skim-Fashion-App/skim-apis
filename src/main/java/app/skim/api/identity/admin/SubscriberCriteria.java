package app.skim.api.identity.admin;

import java.util.Set;
import java.util.UUID;

/**
 * Critères de la liste d'administration des abonnés.
 *
 * @param onlyIds si non nul, seulement ces comptes (par exemple les abonnés d'un curateur)
 * @param excludedIds comptes exclus (par exemple les abonnés déjà attribués)
 */
public record SubscriberCriteria(String query, PlanFilter plan, Set<UUID> onlyIds, Set<UUID> excludedIds) {

    public SubscriberCriteria {
        onlyIds = onlyIds == null ? null : Set.copyOf(onlyIds);
        excludedIds = excludedIds == null ? Set.of() : Set.copyOf(excludedIds);
    }
}
