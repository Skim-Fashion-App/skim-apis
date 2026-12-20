package app.skim.api.team;

import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Périmètre d'un membre de l'équipe (ADR 0010), pour une fonctionnalité suivie par l'équipe ({@link Feature#DROPS}
 * ou {@link Feature#OCCASIONS}) : un curateur n'accède qu'aux abonnés qui lui sont attribués et qui ont cette
 * fonctionnalité, par le Premium ou un code promo (ADR 0029) ; un administrateur, à tous ceux qui l'ont.
 * Hors périmètre : 404, que l'abonné existe ou non.
 */
public interface CuratorScope {

    /** Lève {@code 404 NOT_FOUND} si l'abonné est hors du périmètre de l'appelant pour cette fonctionnalité. */
    void requireAccessible(SessionUser actor, UUID subscriberId, Feature feature);

    /** Abonnés du périmètre pour cette fonctionnalité, sans ordre particulier. */
    List<UUID> accessibleSubscribers(SessionUser actor, Feature feature);

    Optional<UUID> curatorOf(UUID subscriberId);
}
