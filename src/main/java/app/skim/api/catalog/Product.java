package app.skim.api.catalog;

import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Article du catalogue, tel que les autres modules le voient. */
public record Product(
        UUID id,
        Retailer retailer,
        String brand,
        String name,
        Category category,
        ProductGender gender,
        Set<GarmentType> garmentTypes,
        int price,
        String imageUrl,
        String retailerUrl,
        List<Variant> variants,
        boolean tryOnEligible,
        Instant publishedAt) {

    public record Variant(String size, Availability availability) {}

    public Product {
        garmentTypes = Set.copyOf(garmentTypes);
        variants = List.copyOf(variants);
    }

    public Optional<Variant> variant(String size) {
        return variants.stream().filter(v -> v.size().equals(size)).findFirst();
    }
}
