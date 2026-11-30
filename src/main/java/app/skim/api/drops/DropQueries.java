package app.skim.api.drops;

import app.skim.api.shared.PageResult;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/** Lecture des drops d'un abonné. Aucune méthode ne renvoie le drop d'un autre abonné que celui demandé. */
public interface DropQueries {

    Optional<DropView> draft(UUID subscriberId);

    /** Drop en cours : le dernier publié (ADR 0013). */
    Optional<DropView> current(UUID subscriberId);

    /** Drops publiés, du plus récent au plus ancien, le drop en cours exclu si demandé. */
    PageResult<DropView> published(UUID subscriberId, boolean excludeCurrent, int page, int size);

    Optional<DropView> published(UUID subscriberId, UUID dropId);

    /** Articles retirés dans les drops publiés, du plus récent au plus ancien. */
    List<Removal> removals(UUID subscriberId);

    Map<UUID, WeekStatus> weekStatus(Collection<UUID> subscriberIds, LocalDate weekOf);
}
