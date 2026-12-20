package app.skim.api.team.internal;

import app.skim.api.drops.DropQueries;
import app.skim.api.drops.WeekStatus;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.Feature;
import app.skim.api.identity.Language;
import app.skim.api.identity.Plan;
import app.skim.api.identity.SessionUser;
import app.skim.api.identity.UserRole;
import app.skim.api.identity.admin.AccountAdministration;
import app.skim.api.identity.admin.PlanFilter;
import app.skim.api.identity.admin.StaffAccount;
import app.skim.api.identity.admin.SubscriberAccount;
import app.skim.api.identity.admin.SubscriberCriteria;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.shared.Weeks;
import app.skim.api.team.CuratorScope;
import app.skim.contract.model.ErrorCode;
import app.skim.contract.model.Profile;
import java.time.Clock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Équipe (ADR 0009, 0010) : attributions, forfait attribué par l'administrateur, comptes de l'équipe, périmètre. */
@Service
public class TeamService implements CuratorScope {

    /**
     * Abonné vu par l'administration, avec son curateur et le drop de la semaine.
     *
     * @param week drop de la semaine courante ; {@code null} pour un compte gratuit, qui n'a pas de curation
     */
    public record AdminSubscriber(SubscriberAccount account, UUID curatorId, String curatorName, WeekStatus week) {}

    /** Fiche d'administration : la ligne de la liste et le profil de style (vue du contrat, ADR 0017). */
    public record AdminSubscriberDetail(AdminSubscriber subscriber, Profile profile) {}

    /** Curateur, sa charge et l'avancement des drops de la semaine de ses abonnés. */
    public record CuratorLoad(StaffAccount curator, int subscriberCount, int todo, int draft, int published) {}

    /** Demande de Premium vue par l'administration : la demande et le compte qui l'a envoyée (avec l'e-mail). */
    public record AdminPremiumRequest(PremiumRequest request, SubscriberAccount account) {}

    private final AssignmentStore assignments;
    private final PremiumRequestStore premiumRequests;
    private final AccountDirectory directory;
    private final AccountAdministration administration;
    private final DropQueries drops;
    private final ProfileQueries profiles;
    private final Clock clock;

    TeamService(AssignmentStore assignments, PremiumRequestStore premiumRequests, AccountDirectory directory, AccountAdministration administration,
            DropQueries drops, ProfileQueries profiles, Clock clock) {
        this.assignments = assignments;
        this.premiumRequests = premiumRequests;
        this.directory = directory;
        this.administration = administration;
        this.drops = drops;
        this.profiles = profiles;
        this.clock = clock;
    }

    // ───── Périmètre ─────

    @Override
    @Transactional(readOnly = true)
    public void requireAccessible(SessionUser actor, UUID subscriberId, Feature feature) {
        boolean entitled = directory.find(subscriberId).map(a -> a.has(feature)).orElse(false);
        boolean inScope = actor.role() == UserRole.ADMIN
                || (actor.role() == UserRole.CURATOR && assignments.curatorOf(subscriberId).filter(actor.id()::equals).isPresent());
        if (!entitled || !inScope) {
            throw SkimException.notFound();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<UUID> accessibleSubscribers(SessionUser actor, Feature feature) {
        return switch (actor.role()) {
            case ADMIN -> directory.subscriberIdsWithAny(Set.of(feature));
            case CURATOR -> {
                List<UUID> assigned = assignments.subscribersOf(actor.id());
                Map<UUID, AccountSummary> accounts = directory.findAll(assigned);
                yield assigned.stream().filter(id -> accounts.containsKey(id) && accounts.get(id).has(feature)).toList();
            }
            case USER -> List.of();
        };
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UUID> curatorOf(UUID subscriberId) {
        return assignments.curatorOf(subscriberId);
    }

    // ───── Demande de Premium (ADR 0019) ─────

    @Transactional(readOnly = true)
    public Optional<PremiumRequest> latestPremiumRequest(SessionUser subscriber) {
        return premiumRequests.latestOf(subscriber.id());
    }

    /** Demande en attente de l'abonné, créée si besoin (idempotent). */
    @Transactional
    public PremiumRequest requestPremium(SessionUser subscriber) {
        if (subscriber.isPremium()) {
            throw new SkimException(ErrorCode.ALREADY_PREMIUM, HttpStatus.CONFLICT, "Ce compte est déjà Premium.");
        }
        return premiumRequests.pendingOf(subscriber.id(), clock.instant());
    }

    @Transactional(readOnly = true)
    public PageResult<AdminPremiumRequest> pendingPremiumRequests(int page, int size) {
        PageResult<PremiumRequest> requests = premiumRequests.pending(page, size);
        Set<UUID> ids = new HashSet<>(requests.items().stream().map(PremiumRequest::subscriberId).toList());
        Map<UUID, SubscriberAccount> accounts = new HashMap<>();
        if (!ids.isEmpty()) {
            administration.searchSubscribers(new SubscriberCriteria(null, null, ids, Set.of()), 0, ids.size())
                    .items().forEach(a -> accounts.put(a.id(), a));
        }
        return requests.map(r -> new AdminPremiumRequest(r, accounts.get(r.subscriberId())));
    }

    /** Refuse une demande ; idempotent, mais une demande acceptée ne peut plus être refusée. */
    @Transactional
    public AdminPremiumRequest refusePremiumRequest(SessionUser admin, UUID requestId) {
        PremiumRequest request = premiumRequests.find(requestId).orElseThrow(SkimException::notFound);
        switch (request.status()) {
            case GRANTED -> throw new SkimException(ErrorCode.PREMIUM_REQUEST_CLOSED, HttpStatus.CONFLICT,
                    "Cette demande a déjà été acceptée.");
            case PENDING -> premiumRequests.decidePendingOf(request.subscriberId(), PremiumRequest.Status.REFUSED, admin.id(),
                    clock.instant());
            case REFUSED -> { }
        }
        return new AdminPremiumRequest(premiumRequests.find(requestId).orElseThrow(),
                administration.subscriber(request.subscriberId()).orElseThrow());
    }

    // ───── Administration ─────

    @Transactional(readOnly = true)
    public PageResult<AdminSubscriber> subscribers(String q, PlanFilter plan, UUID curatorId, Boolean unassigned,
            WeekStatus.State weekState, int page, int size) {
        Set<UUID> only = null;
        Set<UUID> excluded = Set.of();
        if (curatorId != null) {
            only = new HashSet<>(assignments.subscribersOf(curatorId));
        }
        if (Boolean.TRUE.equals(unassigned)) {
            excluded = new HashSet<>(assignments.assignedSubscribers());
            if (plan == null) {
                // « Non attribués » ne concerne que les abonnés suivis par l'équipe (Premium, drops ou occasions offerts).
                only = only == null ? new HashSet<>(directory.subscriberIdsWithAny(Feature.CURATED)) : only;
            }
        }
        if (weekState != null) {
            // Seuls les abonnés qui ont les drops ont un drop de la semaine : les autres ne correspondent à aucun état.
            only = intersection(only, subscribersWithDropsInState(weekState));
        }
        PageResult<SubscriberAccount> accounts = administration.searchSubscribers(
                new SubscriberCriteria(q, plan, only, excluded), page, size);
        return withCurators(accounts);
    }

    @Transactional(readOnly = true)
    public AdminSubscriberDetail subscriber(UUID subscriberId) {
        SubscriberAccount account = administration.subscriber(subscriberId).orElseThrow(SkimException::notFound);
        return new AdminSubscriberDetail(adminSubscriber(account), profiles.contractView(subscriberId));
    }

    @Transactional
    public AdminSubscriber changeSubscription(SessionUser admin, UUID subscriberId, Plan plan, boolean tester) {
        if (tester && plan != Plan.PREMIUM) {
            throw SkimException.invalidField("isTester", "Le statut de testeur suppose le forfait Premium.");
        }
        SubscriberAccount account = administration.changeSubscription(subscriberId, plan, tester);
        if (plan == Plan.PREMIUM) {
            // Attribuer le Premium accepte la demande en attente, s'il y en a une (ADR 0019).
            premiumRequests.decidePendingOf(subscriberId, PremiumRequest.Status.GRANTED, admin.id(), clock.instant());
        }
        if (plan == Plan.FREE) {
            // Un abonné gratuit n'a pas de curateur, sauf drops ou occasions offerts par un code (ADR 0005, 0029) ;
            // son brouillon éventuel est conservé.
            unassignIfNotCurated(subscriberId, admin.id());
        }
        return adminSubscriber(account);
    }

    /** Retire le curateur d'un abonné qui n'a plus ni drops ni occasions (ADR 0029) ; {@code by} nul : expiration. */
    void unassignIfNotCurated(UUID subscriberId, UUID by) {
        if (!isCurated(subscriberId)) {
            assignments.unassign(subscriberId, by, clock.instant());
        }
    }

    /** Abonné suivi par l'équipe : il a les drops ou les occasions, par le Premium ou un code promo. */
    private boolean isCurated(UUID subscriberId) {
        return directory.find(subscriberId).map(a -> Feature.CURATED.stream().anyMatch(a::has)).orElse(false);
    }

    @Transactional
    public AdminSubscriber assignCurator(SessionUser admin, UUID subscriberId, UUID curatorId) {
        SubscriberAccount account = administration.subscriber(subscriberId)
                .filter(a -> isCurated(subscriberId))
                .orElseThrow(SkimException::notFound);
        if (curatorId == null) {
            assignments.unassign(subscriberId, admin.id(), clock.instant());
        } else {
            boolean isCurator = directory.find(curatorId).map(a -> a.role() == UserRole.CURATOR).orElse(false);
            if (!isCurator) {
                throw new SkimException(ErrorCode.INVALID_CURATOR, HttpStatus.BAD_REQUEST, "Ce compte n'est pas un curateur.");
            }
            assignments.assign(subscriberId, curatorId, admin.id(), clock.instant());
        }
        return adminSubscriber(account);
    }

    @Transactional(readOnly = true)
    public PageResult<CuratorLoad> curators(int page, int size) {
        PageResult<StaffAccount> curators = administration.staff(UserRole.CURATOR, page, size);
        return curators.map(curator -> {
            List<UUID> subscribers = accessibleSubscribers(
                    new SessionUser(curator.id(), UserRole.CURATOR, null, Language.FR, false, Set.of()), Feature.DROPS);
            Map<UUID, WeekStatus> week = drops.weekStatus(subscribers, Weeks.weekOf(clock.instant()));
            int todo = 0, draft = 0, published = 0;
            for (WeekStatus status : week.values()) {
                switch (status.state()) {
                    case TODO -> todo++;
                    case DRAFT -> draft++;
                    case PUBLISHED -> published++;
                }
            }
            return new CuratorLoad(curator, subscribers.size(), todo, draft, published);
        });
    }

    public StaffAccount createStaffMember(String email, String firstName, UserRole role, Language language) {
        return administration.createStaffMember(email, firstName, role, language);
    }

    private AdminSubscriber adminSubscriber(SubscriberAccount account) {
        return withCurators(new PageResult<>(List.of(administration.subscriber(account.id()).orElseThrow()), 1, 0, 1))
                .items().getFirst();
    }

    private PageResult<AdminSubscriber> withCurators(PageResult<SubscriberAccount> accounts) {
        Map<UUID, UUID> curators = assignments.curatorsOf(accounts.items().stream().map(SubscriberAccount::id).toList());
        Map<UUID, AccountSummary> names = directory.findAll(new HashSet<>(curators.values()));
        Map<UUID, AccountSummary> summaries = directory.findAll(accounts.items().stream().map(SubscriberAccount::id).toList());
        List<UUID> withDrops = summaries.values().stream().filter(a -> a.has(Feature.DROPS)).map(AccountSummary::id).toList();
        Map<UUID, WeekStatus> week = drops.weekStatus(withDrops, Weeks.weekOf(clock.instant()));
        return accounts.map(a -> {
            UUID curatorId = curators.get(a.id());
            return new AdminSubscriber(a, curatorId, curatorId == null ? null : names.get(curatorId).firstName(), week.get(a.id()));
        });
    }

    private Set<UUID> subscribersWithDropsInState(WeekStatus.State state) {
        Map<UUID, WeekStatus> week = drops.weekStatus(directory.subscriberIdsWithAny(Set.of(Feature.DROPS)),
                Weeks.weekOf(clock.instant()));
        Set<UUID> matching = new HashSet<>();
        week.forEach((id, status) -> {
            if (status.state() == state) {
                matching.add(id);
            }
        });
        return matching;
    }

    /** Intersection de deux restrictions ; {@code null} signifie « aucune restriction ». */
    private static Set<UUID> intersection(Set<UUID> restriction, Set<UUID> other) {
        if (restriction == null) {
            return other;
        }
        Set<UUID> both = new HashSet<>(restriction);
        both.retainAll(other);
        return both;
    }
}
