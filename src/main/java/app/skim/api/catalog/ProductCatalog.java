package app.skim.api.catalog;

import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.Category;
import app.skim.api.shared.PageResult;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/** Lecture du catalogue, toujours à travers un profil (visibilité par genre, tailles). */
public interface ProductCatalog {

    PageResult<Product> search(ProductSearch search, StyleProfile profile);

    CatalogFacetsResult facets(Category category, StyleProfile profile);

    /** Article visible pour ce profil (genre, catégorie), sinon vide. */
    Optional<Product> findVisible(UUID productId, StyleProfile profile);

    /** Articles par identifiant, sans filtre de visibilité (contenu d'un drop). Les identifiants inconnus sont absents. */
    Map<UUID, Product> findAll(Collection<UUID> productIds);
}
