package app.skim.api.catalog.web;

import app.skim.api.catalog.CatalogFacetsResult;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.catalog.ProductSearch;
import app.skim.api.catalog.ProductViews;
import app.skim.api.catalog.Retailer;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.api.CatalogApi;
import app.skim.contract.model.AppliedSizes;
import app.skim.contract.model.CatalogFacets;
import app.skim.contract.model.Category;
import app.skim.contract.model.PriceRange;
import app.skim.contract.model.ProductForUser;
import app.skim.contract.model.ProductForUserPage;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Catalogue vu par l'abonné connecté, à travers son profil (tag {@code Catalog}). */
@RestController
class CatalogController implements CatalogApi {

    private final ProductCatalog catalog;
    private final ProductViews views;
    private final ProfileQueries profiles;
    private final CurrentUserProvider currentUser;

    CatalogController(ProductCatalog catalog, ProductViews views, ProfileQueries profiles, CurrentUserProvider currentUser) {
        this.catalog = catalog;
        this.views = views;
        this.profiles = profiles;
        this.currentUser = currentUser;
    }

    @Override
    public ResponseEntity<List<Category>> listVisibleCategories() {
        return ResponseEntity.ok(profile().visibleCategories().stream().map(c -> Category.fromValue(c.name())).toList());
    }

    @Override
    public ResponseEntity<ProductForUserPage> searchProducts(
            String q, Category category, List<String> brand, app.skim.contract.model.Retailer retailer,
            Integer minPrice, Integer maxPrice, String sizeFilter, String sort, Integer page, Integer size) {
        StyleProfile profile = profile();
        ProductSearch search = new ProductSearch(q, category(category), brand,
                retailer == null ? null : Retailer.valueOf(retailer.getValue()), minPrice, maxPrice,
                parse(ProductSearch.SizeFilter.class, "sizeFilter", sizeFilter), parse(ProductSearch.Sort.class, "sort", sort),
                page, size);
        PageResult<ProductForUser> result = catalog.search(search, profile).map(p -> views.toContract(p, profile));
        return ResponseEntity.ok(new ProductForUserPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<CatalogFacets> getCatalogFacets(Category category) {
        StyleProfile profile = profile();
        CatalogFacetsResult facets = catalog.facets(category(category), profile);
        AppliedSizes applied = new AppliedSizes(profile.topSizes(), profile.bottomSizes(), profile.shoeSizes());
        return ResponseEntity.ok(new CatalogFacets(
                facets.brands(),
                profile.visibleCategories().stream().map(c -> Category.fromValue(c.name())).toList(),
                new PriceRange(facets.minPrice(), facets.maxPrice()),
                applied));
    }

    @Override
    public ResponseEntity<ProductForUser> getProduct(UUID productId) {
        StyleProfile profile = profile();
        return catalog.findVisible(productId, profile)
                .map(p -> ResponseEntity.ok(views.toContract(p, profile)))
                .orElseThrow(SkimException::notFound);
    }

    private StyleProfile profile() {
        return profiles.styleProfile(currentUser.require().id());
    }

    private static app.skim.api.shared.Category category(Category category) {
        return category == null ? null : app.skim.api.shared.Category.valueOf(category.getValue());
    }

    static <E extends Enum<E>> E parse(Class<E> type, String field, String value) {
        try {
            return Enum.valueOf(type, value);
        } catch (IllegalArgumentException e) {
            throw SkimException.invalidField(field, "Valeur inconnue : " + value);
        }
    }
}
