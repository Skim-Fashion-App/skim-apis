package app.skim.api.curation.internal;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.ProductSearch;
import app.skim.api.catalog.ProductViews;
import app.skim.api.drops.DraftCommands;
import app.skim.api.drops.DraftItem;
import app.skim.api.drops.DropQueries;
import app.skim.api.drops.DropStatus;
import app.skim.api.drops.DropView;
import app.skim.api.drops.Removal;
import app.skim.api.drops.WeekStatus;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.shared.Weeks;
import app.skim.api.team.CuratorScope;
import app.skim.contract.model.CatalogItemForSubscriber;
import app.skim.contract.model.Category;
import app.skim.contract.model.CategoryBudgetWarning;
import app.skim.contract.model.CuratedDrop;
import app.skim.contract.model.CuratedDropItem;
import app.skim.contract.model.CuratedDropStatus;
import app.skim.contract.model.CuratedDropSummary;
import app.skim.contract.model.ErrorCode;
import app.skim.contract.model.ProductForUser;
import app.skim.contract.model.PublishIssue;
import app.skim.contract.model.PublishIssueCode;
import app.skim.contract.model.RemovedSignal;
import app.skim.contract.model.SizeAvailability;
import app.skim.contract.model.SubscriberDetailForCurator;
import app.skim.contract.model.SubscriberForCurator;
import app.skim.contract.model.WeekDropInfo;
import app.skim.contract.model.WeekDropState;
import java.text.Normalizer;
import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Composition des drops par l'équipe (ADR 0014). Chaque méthode qui reçoit un abonné vérifie d'abord le
 * périmètre de l'appelant (404 sinon). Les vues renvoyées ne contiennent ni e-mail ni donnée de livraison :
 * les schémas du contrat n'en ont pas (ADR 0010).
 */
@Service
public class CurationService {

    private final CuratorScope scope;
    private final AccountDirectory directory;
    private final ProfileQueries profiles;
    private final ProductCatalog catalog;
    private final ProductViews views;
    private final DropQueries drops;
    private final DraftCommands drafts;
    private final Conflicts conflicts;
    private final Clock clock;

    CurationService(CuratorScope scope, AccountDirectory directory, ProfileQueries profiles, ProductCatalog catalog,
            ProductViews views, DropQueries drops, DraftCommands drafts, Conflicts conflicts, Clock clock) {
        this.scope = scope;
        this.directory = directory;
        this.profiles = profiles;
        this.catalog = catalog;
        this.views = views;
        this.drops = drops;
        this.drafts = drafts;
        this.conflicts = conflicts;
        this.clock = clock;
    }

    // ───── Abonnés ─────

    @Transactional(readOnly = true)
    public PageResult<SubscriberForCurator> subscribers(SessionUser actor, String q, WeekDropState weekState, int page, int size) {
        List<UUID> ids = scope.accessibleSubscribers(actor, Feature.DROPS);
        Map<UUID, AccountSummary> accounts = directory.findAll(ids);
        Map<UUID, WeekStatus> week = drops.weekStatus(ids, Weeks.weekOf(clock.instant()));
        String needle = q == null || q.isBlank() ? null : fold(q.trim());
        List<SubscriberForCurator> all = ids.stream()
                .filter(accounts::containsKey)
                .filter(id -> needle == null || fold(accounts.get(id).firstName()).contains(needle))
                .filter(id -> weekState == null || week.get(id).state().name().equals(weekState.getValue()))
                .sorted(Comparator.comparing((UUID id) -> fold(accounts.get(id).firstName())).thenComparing(UUID::toString))
                .map(id -> summary(accounts.get(id), week.get(id)))
                .toList();
        return PageResult.of(all, page, size);
    }

    @Transactional(readOnly = true)
    public SubscriberDetailForCurator subscriber(SessionUser actor, UUID subscriberId) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        AccountSummary account = directory.find(subscriberId).orElseThrow(SkimException::notFound);
        StyleProfile profile = profiles.styleProfile(subscriberId);
        SubscriberForCurator summary = summary(account,
                drops.weekStatus(List.of(subscriberId), Weeks.weekOf(clock.instant())).get(subscriberId));
        List<Removal> removals = drops.removals(subscriberId);
        Map<UUID, Product> products = catalog.findAll(removals.stream().map(Removal::productId).toList());
        List<RemovedSignal> removed = removals.stream()
                .map(r -> new RemovedSignal(views.toContract(products.get(r.productId()), profile), r.dropId(), r.weekOf(),
                        utc(r.removedAt())))
                .toList();
        int total = profile.monthlyBudget().values().stream().mapToInt(Integer::intValue).sum();
        List<Category> favorites = profile.monthlyBudget().entrySet().stream()
                .sorted(Map.Entry.<app.skim.api.shared.Category, Integer>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(2)
                .map(e -> Category.fromValue(e.getKey().name()))
                .toList();
        return new SubscriberDetailForCurator(summary.getId(), summary.getFirstName(), summary.getCuratorId(),
                summary.getCuratorName(), summary.getWeekDrop(), profiles.contractView(subscriberId), removed, total, favorites);
    }

    @Transactional(readOnly = true)
    public PageResult<CatalogItemForSubscriber> catalog(SessionUser actor, UUID subscriberId, ProductSearch search) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        StyleProfile profile = profiles.styleProfile(subscriberId);
        List<Removal> removals = drops.removals(subscriberId);
        return catalog.search(search, profile).map(product -> catalogItem(product, profile, removals));
    }

    // ───── Drops ─────

    @Transactional(readOnly = true)
    public PageResult<CuratedDropSummary> publishedDrops(SessionUser actor, UUID subscriberId, int page, int size) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        PageResult<DropView> published = drops.published(subscriberId, false, page, size);
        Map<UUID, Product> products = products(published.items());
        return published.map(d -> new CuratedDropSummary(d.id(), d.weekOf(), utc(d.publishedAt()), d.curatorName(),
                d.items().size(), (int) d.items().stream().filter(DropView.Item::removed).count(),
                d.items().stream().filter(i -> !i.removed()).limit(4).map(i -> products.get(i.productId()).imageUrl()).toList()));
    }

    @Transactional(readOnly = true)
    public CuratedDrop publishedDrop(SessionUser actor, UUID subscriberId, UUID dropId) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        return view(drops.published(subscriberId, dropId).orElseThrow(SkimException::notFound));
    }

    @Transactional(readOnly = true)
    public CuratedDrop draft(SessionUser actor, UUID subscriberId) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        return view(drops.draft(subscriberId).orElseThrow(CurationService::noDraft));
    }

    @Transactional
    public CuratedDrop saveDraft(SessionUser actor, UUID subscriberId, String intro, List<DraftItem> items, Long expectedVersion) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        return view(drafts.saveDraft(subscriberId, intro, items, expectedVersion));
    }

    /** Publie le brouillon s'il ne reste aucun problème bloquant ; sinon {@code 422} avec la liste complète. */
    @Transactional
    public CuratedDrop publish(SessionUser actor, UUID subscriberId, long expectedVersion) {
        scope.requireAccessible(actor, subscriberId, Feature.DROPS);
        DropView draft = drops.draft(subscriberId).orElseThrow(CurationService::noDraft);
        if (draft.version() != expectedVersion) {
            throw new SkimException(ErrorCode.DRAFT_VERSION_CONFLICT, HttpStatus.CONFLICT,
                    "Le brouillon a été modifié entre-temps : rechargez-le.");
        }
        List<PublishIssue> issues = view(draft).getIssues();
        if (!issues.isEmpty()) {
            throw new SkimException(ErrorCode.DROP_NOT_PUBLISHABLE, HttpStatus.UNPROCESSABLE_CONTENT,
                    "Le drop ne peut pas être publié : " + issues.size() + " problème(s).", Map.of("issues", issues));
        }
        // Le prénom affiché à l'abonné est celui de son curateur attitré, même si un administrateur publie (ADR 0013).
        String curatorName = scope.curatorOf(subscriberId)
                .flatMap(directory::find)
                .or(() -> directory.find(actor.id()))
                .map(AccountSummary::firstName)
                .orElseThrow();
        return view(drafts.publish(subscriberId, expectedVersion, curatorName, actor.id(), Weeks.weekOf(clock.instant())));
    }

    // ───── Vues ─────

    private CuratedDrop view(DropView drop) {
        StyleProfile profile = profiles.styleProfile(drop.subscriberId());
        List<Removal> removals = drops.removals(drop.subscriberId());
        Map<UUID, Product> products = products(List.of(drop));
        boolean published = drop.status() == DropStatus.PUBLISHED;
        List<CuratedDropItem> items = new ArrayList<>();
        List<PublishIssue> issues = new ArrayList<>();
        if (drop.items().isEmpty() && !published) {
            issues.add(new PublishIssue(PublishIssueCode.EMPTY, null, null, null));
        }
        Map<app.skim.api.shared.Category, Integer> totals = new EnumMap<>(app.skim.api.shared.Category.class);
        for (DropView.Item item : drop.items()) {
            Product product = products.get(item.productId());
            Availability availability = views.availabilityInProfileSizes(product, profile);
            items.add(new CuratedDropItem(item.id(), item.position(), views.toContract(product, profile), item.explanation(),
                    new SizeAvailability(app.skim.contract.model.Availability.fromValue(availability.name()),
                            views.profileVariants(product, profile).stream().map(ProductViews::variant).toList()),
                    conflicts.of(product, profile, removals, drop.id()), item.removed(), utc(item.removedAt())));
            totals.merge(product.category(), product.price(), Integer::sum);
            if (!published) {
                if (item.explanation().isBlank()) {
                    issues.add(issue(PublishIssueCode.MISSING_EXPLANATION, item, product));
                }
                if (availability == Availability.UNAVAILABLE) {
                    issues.add(issue(PublishIssueCode.SIZE_UNAVAILABLE, item, product));
                } else if (availability == Availability.UNKNOWN) {
                    issues.add(issue(PublishIssueCode.SIZE_UNKNOWN, item, product));
                }
            }
        }
        List<CategoryBudgetWarning> warnings = totals.entrySet().stream()
                .filter(e -> profile.monthlyBudget().containsKey(e.getKey()) && e.getValue() > profile.monthlyBudget().get(e.getKey()))
                .map(e -> new CategoryBudgetWarning(Category.fromValue(e.getKey().name()), e.getValue(),
                        profile.monthlyBudget().get(e.getKey())))
                .toList();
        String firstName = directory.find(drop.subscriberId()).map(AccountSummary::firstName).orElse("");
        String curatorName = published ? drop.curatorName()
                : scope.curatorOf(drop.subscriberId()).flatMap(directory::find).map(AccountSummary::firstName).orElse("");
        return new CuratedDrop(drop.id(), drop.subscriberId(), firstName, CuratedDropStatus.fromValue(drop.status().name()),
                drop.weekOf(), curatorName, drop.intro(), items, DraftCommands.MAX_ITEMS, drop.version(), utc(drop.createdAt()),
                utc(drop.updatedAt()), utc(drop.publishedAt()), issues, warnings);
    }

    private CatalogItemForSubscriber catalogItem(Product product, StyleProfile profile, List<Removal> removals) {
        ProductForUser p = views.toContract(product, profile);
        return new CatalogItemForSubscriber(p.getId(), p.getRetailer(), p.getBrand(), p.getName(), p.getCategory(), p.getGender(),
                p.getGarmentTypes(), p.getPrice(), p.getImageUrl(), p.getRetailerUrl(), p.getVariants(), p.getTryOnEligible(),
                p.getPublishedAt(), p.getProfileSizes(), p.getAvailableInProfileSizes(), conflicts.of(product, profile, removals, null));
    }

    private SubscriberForCurator summary(AccountSummary account, WeekStatus week) {
        UUID curatorId = scope.curatorOf(account.id()).orElse(null);
        String curatorName = curatorId == null ? null : directory.find(curatorId).map(AccountSummary::firstName).orElse(null);
        return new SubscriberForCurator(account.id(), account.firstName(), curatorId, curatorName,
                new WeekDropInfo(week.weekOf(), WeekDropState.fromValue(week.state().name()), week.draftItemCount()));
    }

    private Map<UUID, Product> products(List<DropView> dropViews) {
        HashSet<UUID> ids = new HashSet<>();
        dropViews.forEach(d -> d.items().forEach(i -> ids.add(i.productId())));
        return catalog.findAll(ids);
    }

    private static PublishIssue issue(PublishIssueCode code, DropView.Item item, Product product) {
        return new PublishIssue(code, item.id(), product.id(), product.name());
    }

    private static SkimException noDraft() {
        return new SkimException(ErrorCode.NO_DRAFT, HttpStatus.NOT_FOUND, "Aucun brouillon en cours.");
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }

    /** Comparaison sans casse ni accents (recherche sur le prénom). */
    private static String fold(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }
}
