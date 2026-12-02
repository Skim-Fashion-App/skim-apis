package app.skim.api.catalog;

import java.util.List;

/** Marques et fourchette de prix des articles visibles (pour les filtres). */
public record CatalogFacetsResult(List<String> brands, int minPrice, int maxPrice) {}
