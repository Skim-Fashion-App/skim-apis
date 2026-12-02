package app.skim.api.catalog;

import app.skim.api.shared.Category;
import java.util.List;

/**
 * Critères de recherche dans le catalogue vu par un profil (ADR 0012).
 *
 * @param sizeFilter {@code ONLY_PROFILE_SIZES} : disponibles dans une taille du profil ; {@code PROFILE_SIZES_FIRST} :
 *     tous, ceux-là en premier. Sans tailles dans le profil, aucun filtre ni tri par taille.
 */
public record ProductSearch(
        String query,
        Category category,
        List<String> brands,
        Retailer retailer,
        Integer minPrice,
        Integer maxPrice,
        SizeFilter sizeFilter,
        Sort sort,
        int page,
        int size) {

    public enum SizeFilter {
        ONLY_PROFILE_SIZES,
        PROFILE_SIZES_FIRST
    }

    public enum Sort {
        RELEVANCE,
        NEWEST
    }

    public ProductSearch {
        brands = brands == null ? List.of() : List.copyOf(brands);
    }
}
