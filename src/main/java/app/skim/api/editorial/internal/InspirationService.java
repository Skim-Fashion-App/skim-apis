package app.skim.api.editorial.internal;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.ProductSearch;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.Category;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.shared.StoredImage;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Inspirations (ADR 0021) : rédaction et publication par l'équipe, lecture par les abonnés. */
@Service
public class InspirationService {

    private final InspirationStore store;
    private final ProductCatalog catalog;
    private final Clock clock;

    InspirationService(InspirationStore store, ProductCatalog catalog, Clock clock) {
        this.store = store;
        this.catalog = catalog;
        this.clock = clock;
    }

    /** Inspiration et ses articles, dans l'ordre choisi par l'équipe. */
    public record Details(Inspiration inspiration, List<Product> products) {}

    // ───── Abonnés ─────

    @Transactional(readOnly = true)
    public PageResult<Inspiration> published(int page, int size) {
        return store.page(true, page, size);
    }

    /** Inspiration publiée ; seuls les articles visibles avec le profil (genre) sont gardés. */
    @Transactional(readOnly = true)
    public Details published(UUID id, StyleProfile profile) {
        Inspiration inspiration = store.find(id, true).orElseThrow(SkimException::notFound);
        List<Product> products = inspiration.text().productIds().stream()
                .map(productId -> catalog.findVisible(productId, profile))
                .flatMap(java.util.Optional::stream)
                .toList();
        return new Details(inspiration, products);
    }

    @Transactional(readOnly = true)
    public StoredImage publishedImage(UUID id) {
        return store.image(id, true).orElseThrow(SkimException::notFound);
    }

    // ───── Équipe ─────

    @Transactional(readOnly = true)
    public PageResult<Details> all(int page, int size) {
        PageResult<Inspiration> inspirations = store.page(false, page, size);
        Map<UUID, Product> products = catalog.findAll(
                inspirations.items().stream().flatMap(i -> i.text().productIds().stream()).toList());
        return inspirations.map(i -> withProducts(i, products));
    }

    @Transactional(readOnly = true)
    public Details get(UUID id) {
        Inspiration inspiration = store.find(id, false).orElseThrow(SkimException::notFound);
        return withProducts(inspiration, catalog.findAll(inspiration.text().productIds()));
    }

    @Transactional(readOnly = true)
    public StoredImage image(UUID id) {
        return store.image(id, false).orElseThrow(SkimException::notFound);
    }

    @Transactional
    public Details create(InspirationText text, UUID by) {
        UUID id = UUID.randomUUID();
        store.create(id, validated(text), by, clock.instant());
        return get(id);
    }

    @Transactional
    public Details update(UUID id, InspirationText text) {
        if (!store.update(id, validated(text), clock.instant())) {
            throw SkimException.notFound();
        }
        return get(id);
    }

    @Transactional
    public Details replaceImage(UUID id, StoredImage image) {
        if (!store.replaceImage(id, image, clock.instant())) {
            throw SkimException.notFound();
        }
        return get(id);
    }

    /** Idempotent ; la date de publication d'une inspiration déjà publiée est conservée. */
    @Transactional
    public Details publish(UUID id) {
        Inspiration inspiration = store.find(id, false).orElseThrow(SkimException::notFound);
        if (inspiration.imageUpdatedAt() == null) {
            throw new SkimException(ErrorCode.INSPIRATION_IMAGE_MISSING, HttpStatus.CONFLICT,
                    "Une inspiration ne se publie qu'avec une image.");
        }
        store.publish(id, clock.instant());
        return get(id);
    }

    @Transactional
    public Details unpublish(UUID id) {
        store.find(id, false).orElseThrow(SkimException::notFound);
        store.unpublish(id, clock.instant());
        return get(id);
    }

    /** Tout le catalogue, sans profil : une inspiration ne s'adresse pas à un abonné en particulier. */
    @Transactional(readOnly = true)
    public PageResult<Product> searchCatalog(String query, Category category, UUID staffId, int page, int size) {
        ProductSearch search = new ProductSearch(query, category, List.of(), null, null, null,
                ProductSearch.SizeFilter.PROFILE_SIZES_FIRST, ProductSearch.Sort.NEWEST, page, size);
        return catalog.search(search, StyleProfile.empty(staffId));
    }

    /** Textes sans blanc autour, titre et chapô non vides, articles connus et sans doublon. */
    private InspirationText validated(InspirationText text) {
        String title = text.title().strip();
        String excerpt = text.excerpt().strip();
        if (title.isEmpty()) {
            throw SkimException.invalidField("title", "Le titre est obligatoire.");
        }
        if (excerpt.isEmpty()) {
            throw SkimException.invalidField("excerpt", "Le chapô est obligatoire.");
        }
        List<UUID> productIds = text.productIds();
        if (new HashSet<>(productIds).size() != productIds.size()) {
            throw SkimException.invalidField("productIds", "Un article figure deux fois.");
        }
        if (catalog.findAll(productIds).size() != productIds.size()) {
            throw SkimException.invalidField("productIds", "Article inconnu du catalogue.");
        }
        return new InspirationText(title, excerpt, text.body().strip(), productIds);
    }

    private static Details withProducts(Inspiration inspiration, Map<UUID, Product> products) {
        return new Details(inspiration, inspiration.text().productIds().stream()
                .map(products::get)
                .filter(Objects::nonNull)
                .toList());
    }
}
