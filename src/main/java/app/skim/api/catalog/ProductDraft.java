package app.skim.api.catalog;

import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import java.time.Instant;
import java.util.List;
import java.util.Set;

/** Article à importer (future collecte, tests) ; rapproché par enseigne et référence chez l'enseigne. */
public record ProductDraft(
        Retailer retailer,
        String externalRef,
        String brand,
        String name,
        Category category,
        ProductGender gender,
        Set<GarmentType> garmentTypes,
        int price,
        String imageUrl,
        String retailerUrl,
        List<Product.Variant> variants,
        boolean tryOnEligible,
        Instant publishedAt) {}
