package app.skim.api.catalog.internal;

import app.skim.api.catalog.CatalogFacetsResult;
import app.skim.api.catalog.CatalogImport;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.ProductDraft;
import app.skim.api.catalog.ProductSearch;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.Category;
import app.skim.api.shared.PageResult;
import java.time.Clock;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class CatalogService implements ProductCatalog, CatalogImport {

    private final CatalogStore store;
    private final Clock clock;

    CatalogService(CatalogStore store, Clock clock) {
        this.store = store;
        this.clock = clock;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Product> search(ProductSearch search, StyleProfile profile) {
        return store.search(search, profile);
    }

    @Override
    @Transactional(readOnly = true)
    public CatalogFacetsResult facets(Category category, StyleProfile profile) {
        return store.facets(category, profile);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findVisible(UUID productId, StyleProfile profile) {
        return store.isVisible(productId, profile) ? Optional.ofNullable(store.load(java.util.List.of(productId)).get(productId))
                : Optional.empty();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<UUID, Product> findAll(Collection<UUID> productIds) {
        return store.load(productIds);
    }

    @Override
    @Transactional
    public UUID upsert(ProductDraft draft) {
        return store.upsert(draft, clock.instant());
    }
}
