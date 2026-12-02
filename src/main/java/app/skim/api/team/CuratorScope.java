package app.skim.api.team;

import app.skim.api.identity.SessionUser;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Périmètre d'un membre de l'équipe (ADR 0010) : un curateur n'accède qu'aux abonnés Premium qui lui sont
 * attribués ; un administrateur, à tous les abonnés Premium. Hors périmètre : 404, que l'abonné existe ou non.
 */
public interface CuratorScope {

    /** Lève {@code 404 NOT_FOUND} si l'abonné est hors du périmètre de l'appelant. */
    void requireAccessible(SessionUser actor, UUID subscriberId);

    /** Abonnés du périmètre, sans ordre particulier. */
    List<UUID> accessibleSubscribers(SessionUser actor);

    Optional<UUID> curatorOf(UUID subscriberId);
}
