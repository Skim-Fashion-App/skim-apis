package app.skim.api.drops.internal;

import app.skim.api.catalog.ProductCatalog;
import app.skim.api.drops.DraftCommands;
import app.skim.api.drops.DraftItem;
import app.skim.api.drops.DropQueries;
import app.skim.api.drops.DropView;
import app.skim.api.drops.Removal;
import app.skim.api.drops.RemovalCommands;
import app.skim.api.drops.WeekStatus;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Règles des drops (ADR 0013, 0014) : brouillon unique, version, publication définitive, retraits. */
@Service
class DropService implements DropQueries, DraftCommands, RemovalCommands {

    private final DropStore store;
    private final ProductCatalog catalog;
    private final Clock clock;

    DropService(DropStore store, ProductCatalog catalog, Clock clock) {
        this.store = store;
        this.catalog = catalog;
        this.clock = clock;
    }

    // ───── Lecture ─────

    @Override
    @Transactional(readOnly = true)
    public Optional<DropView> draft(UUID subscriberId) {
        return store.draft(subscriberId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DropView> current(UUID subscriberId) {
        return store.current(subscriberId);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<DropView> published(UUID subscriberId, boolean excludeCurrent, int page, int size) {
        int skip = excludeCurrent ? 1 : 0;
        long total = Math.max(0, store.countPublished(subscriberId) - skip);
        List<DropView> items = store.publishedPage(subscriberId, page * size + skip, size);
        return new PageResult<>(items, total, page, size);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DropView> published(UUID subscriberId, UUID dropId) {
        return store.published(subscriberId, dropId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Removal> removals(UUID subscriberId) {
        return store.removals(subscriberId);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<UUID, WeekStatus> weekStatus(Collection<UUID> subscriberIds, LocalDate weekOf) {
        Map<UUID, int[]> snapshot = store.weekSnapshot(subscriberIds, weekOf);
        Map<UUID, WeekStatus> result = new HashMap<>();
        for (UUID id : subscriberIds) {
            int[] s = snapshot.getOrDefault(id, new int[] {0, 0, 0});
            // Un brouillon ouvert prime : le curateur y travaille, même après une publication dans la semaine.
            WeekStatus.State state = s[1] == 1 ? WeekStatus.State.DRAFT
                    : s[0] == 1 ? WeekStatus.State.PUBLISHED : WeekStatus.State.TODO;
            result.put(id, new WeekStatus(weekOf, state, s[1] == 1 ? s[2] : 0));
        }
        return result;
    }

    // ───── Composition ─────

    @Override
    @Transactional
    public DropView saveDraft(UUID subscriberId, String intro, List<DraftItem> items, Long expectedVersion) {
        if (items.size() > MAX_ITEMS) {
            throw new SkimException(ErrorCode.DROP_FULL, HttpStatus.CONFLICT, "Un drop contient au plus " + MAX_ITEMS + " articles.");
        }
        List<UUID> productIds = items.stream().map(DraftItem::productId).toList();
        if (new HashSet<>(productIds).size() != productIds.size()) {
            throw SkimException.invalidField("items", "Un article ne peut figurer qu'une fois dans un drop.");
        }
        if (catalog.findAll(productIds).size() != productIds.size()) {
            throw SkimException.invalidField("items", "Article inconnu.");
        }
        Instant now = clock.instant();
        Optional<DropView> existing = store.draft(subscriberId);
        UUID dropId;
        if (existing.isEmpty()) {
            if (expectedVersion != null) {
                throw versionConflict(); // le brouillon a été publié ou n'existe plus
            }
            dropId = store.createDraft(subscriberId, intro.trim(), now);
        } else {
            if (expectedVersion == null || !store.updateDraft(existing.get().id(), expectedVersion, intro.trim(), now)) {
                throw versionConflict();
            }
            dropId = existing.get().id();
        }
        Map<UUID, UUID> itemIds = new HashMap<>(); // un article garde son identifiant d'un enregistrement à l'autre
        existing.ifPresent(d -> d.items().forEach(i -> itemIds.put(i.productId(), i.id())));
        List<DropView.Item> replacement = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            DraftItem item = items.get(i);
            UUID id = itemIds.getOrDefault(item.productId(), UUID.randomUUID());
            replacement.add(new DropView.Item(id, i + 1, item.productId(), item.explanation() == null ? "" : item.explanation().trim(), null));
        }
        store.replaceItems(dropId, replacement);
        return store.draft(subscriberId).orElseThrow();
    }

    @Override
    @Transactional
    public DropView publish(UUID subscriberId, long expectedVersion, String curatorName, UUID publishedBy, LocalDate weekOf) {
        DropView draft = store.draft(subscriberId).orElseThrow(DropService::noDraft);
        if (draft.items().isEmpty() || draft.items().stream().anyMatch(i -> i.explanation().isBlank())) {
            // Vérifié avant par la curation, qui liste les problèmes ; garde-fou si elle ne l'a pas fait.
            throw new IllegalStateException("Brouillon non publiable : articles manquants ou sans explication");
        }
        if (!store.publish(draft.id(), expectedVersion, weekOf, curatorName, publishedBy, clock.instant())) {
            throw versionConflict();
        }
        return store.published(subscriberId, draft.id()).orElseThrow();
    }

    // ───── Retraits ─────

    @Override
    @Transactional
    public DropView remove(UUID subscriberId, UUID dropId, UUID itemId) {
        store.addRemoval(editableItem(subscriberId, dropId, itemId), clock.instant());
        return store.published(subscriberId, dropId).orElseThrow();
    }

    @Override
    @Transactional
    public DropView restore(UUID subscriberId, UUID dropId, UUID itemId) {
        store.deleteRemoval(editableItem(subscriberId, dropId, itemId));
        return store.published(subscriberId, dropId).orElseThrow();
    }

    /** Article d'un drop publié de l'abonné (sinon 404), à condition que ce drop soit le drop en cours (sinon 409). */
    private UUID editableItem(UUID subscriberId, UUID dropId, UUID itemId) {
        DropView drop = store.published(subscriberId, dropId).orElseThrow(SkimException::notFound);
        DropView.Item item = drop.items().stream().filter(i -> i.id().equals(itemId)).findFirst()
                .orElseThrow(SkimException::notFound);
        boolean isCurrent = store.current(subscriberId).map(c -> c.id().equals(drop.id())).orElse(false);
        if (!isCurrent) {
            throw new SkimException(ErrorCode.DROP_LOCKED, HttpStatus.CONFLICT,
                    "Seul le drop en cours accepte les retraits.");
        }
        return item.id();
    }

    static SkimException noDraft() {
        return new SkimException(ErrorCode.NO_DRAFT, HttpStatus.NOT_FOUND, "Aucun brouillon en cours.");
    }

    private static SkimException versionConflict() {
        return new SkimException(ErrorCode.DRAFT_VERSION_CONFLICT, HttpStatus.CONFLICT,
                "Le brouillon a été modifié entre-temps : rechargez-le.");
    }
}
