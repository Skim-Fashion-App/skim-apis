package app.skim.api.drops.internal;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.ProductViews;
import app.skim.api.drops.DropView;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.Drop;
import app.skim.contract.model.DropItem;
import app.skim.contract.model.DropItemStatus;
import app.skim.contract.model.DropSummary;
import app.skim.contract.model.ErrorCode;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Drops vus par l'abonné connecté (ADR 0013) : Premium seulement, ses propres drops seulement. */
@Service
public class SubscriberDrops {

    private final DropService drops;
    private final ProductCatalog catalog;
    private final ProductViews views;
    private final ProfileQueries profiles;

    SubscriberDrops(DropService drops, ProductCatalog catalog, ProductViews views, ProfileQueries profiles) {
        this.drops = drops;
        this.catalog = catalog;
        this.views = views;
        this.profiles = profiles;
    }

    @Transactional(readOnly = true)
    public Drop current(SessionUser user) {
        requirePremium(user);
        DropView current = drops.current(user.id()).orElseThrow(() ->
                new SkimException(ErrorCode.NO_PUBLISHED_DROP, HttpStatus.NOT_FOUND, "Aucun drop publié pour le moment."));
        return toContract(user, current);
    }

    @Transactional(readOnly = true)
    public PageResult<DropSummary> history(SessionUser user, int page, int size) {
        requirePremium(user);
        PageResult<DropView> past = drops.published(user.id(), true, page, size);
        Map<UUID, Product> products = products(past.items());
        return past.map(d -> new DropSummary(d.id(), d.weekOf(), utc(d.publishedAt()), d.items().size(),
                (int) d.items().stream().filter(DropView.Item::removed).count(),
                d.items().stream().filter(i -> !i.removed()).limit(4).map(i -> products.get(i.productId()).imageUrl()).toList()));
    }

    @Transactional(readOnly = true)
    public Drop drop(SessionUser user, UUID dropId) {
        requirePremium(user);
        return toContract(user, drops.published(user.id(), dropId).orElseThrow(SkimException::notFound));
    }

    @Transactional
    public Drop remove(SessionUser user, UUID dropId, UUID itemId) {
        requirePremium(user);
        return toContract(user, drops.remove(user.id(), dropId, itemId));
    }

    @Transactional
    public Drop restore(SessionUser user, UUID dropId, UUID itemId) {
        requirePremium(user);
        return toContract(user, drops.restore(user.id(), dropId, itemId));
    }

    /** Un compte gratuit n'a pas de drops : erreur explicite, que le front traduit en invitation à passer Premium. */
    private static void requirePremium(SessionUser user) {
        if (!user.has(Feature.DROPS)) {
            throw new SkimException(ErrorCode.PREMIUM_REQUIRED, HttpStatus.FORBIDDEN, "Les drops sont réservés aux abonnés Premium.");
        }
    }

    private Drop toContract(SessionUser user, DropView drop) {
        StyleProfile profile = profiles.styleProfile(user.id());
        Map<UUID, Product> products = products(List.of(drop));
        boolean isCurrent = drops.current(user.id()).map(c -> c.id().equals(drop.id())).orElse(false);
        List<DropItem> items = drop.items().stream()
                .map(i -> new DropItem(i.id(), i.position(), views.toContract(products.get(i.productId()), profile), i.explanation(),
                        i.removed() ? DropItemStatus.REMOVED : DropItemStatus.ACTIVE, utc(i.removedAt())))
                .toList();
        return new Drop(drop.id(), drop.weekOf(), utc(drop.publishedAt()), isCurrent, drop.curatorName(), drop.intro(), items);
    }

    private Map<UUID, Product> products(List<DropView> dropViews) {
        HashSet<UUID> ids = new HashSet<>();
        dropViews.forEach(d -> d.items().forEach(i -> ids.add(i.productId())));
        return catalog.findAll(ids);
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }
}
