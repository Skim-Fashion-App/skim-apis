package app.skim.api.catalog;

import app.skim.api.profile.StyleProfile;
import app.skim.contract.model.ProductForUser;
import app.skim.contract.model.ProductVariant;
import java.time.ZoneOffset;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Vues d'un article pour un profil (ADR 0012, 0017) : tailles du profil, disponibilité dans ces tailles.
 * Partagées par le catalogue, les drops et la curation, pour que la règle soit unique.
 */
@Component
public class ProductViews {

    /** Tailles du profil pertinentes pour l'article. */
    public List<String> profileSizes(Product product, StyleProfile profile) {
        return profile.sizesFor(product.category());
    }

    /** Disponible dans au moins une taille du profil. */
    public boolean availableInProfileSizes(Product product, StyleProfile profile) {
        return availabilityInProfileSizes(product, profile) == Availability.AVAILABLE;
    }

    /**
     * Disponibilité dans les tailles du profil : AVAILABLE si au moins une est disponible, UNAVAILABLE si toutes
     * sont indisponibles (une taille sans déclinaison l'est), UNKNOWN sinon, ou si le profil n'a pas de tailles.
     */
    public Availability availabilityInProfileSizes(Product product, StyleProfile profile) {
        List<Product.Variant> variants = profileVariants(product, profile);
        if (variants.isEmpty()) {
            return Availability.UNKNOWN;
        }
        if (variants.stream().anyMatch(v -> v.availability() == Availability.AVAILABLE)) {
            return Availability.AVAILABLE;
        }
        return variants.stream().allMatch(v -> v.availability() == Availability.UNAVAILABLE)
                ? Availability.UNAVAILABLE
                : Availability.UNKNOWN;
    }

    /** Disponibilité de chaque taille du profil ; une taille sans déclinaison est indisponible. */
    public List<Product.Variant> profileVariants(Product product, StyleProfile profile) {
        return profileSizes(product, profile).stream()
                .map(size -> product.variant(size).orElse(new Product.Variant(size, Availability.UNAVAILABLE)))
                .toList();
    }

    public ProductForUser toContract(Product product, StyleProfile profile) {
        ProductForUser dto = new ProductForUser();
        dto.setId(product.id());
        dto.setRetailer(app.skim.contract.model.Retailer.fromValue(product.retailer().name()));
        dto.setBrand(product.brand());
        dto.setName(product.name());
        dto.setCategory(app.skim.contract.model.Category.fromValue(product.category().name()));
        dto.setGender(app.skim.contract.model.ProductGender.fromValue(product.gender().name()));
        dto.setGarmentTypes(product.garmentTypes().stream()
                .sorted()
                .map(g -> app.skim.contract.model.GarmentType.fromValue(g.name()))
                .toList());
        dto.setPrice(product.price());
        dto.setImageUrl(product.imageUrl());
        dto.setRetailerUrl(java.net.URI.create(product.retailerUrl()));
        dto.setVariants(product.variants().stream().map(ProductViews::variant).toList());
        dto.setTryOnEligible(product.tryOnEligible());
        dto.setPublishedAt(product.publishedAt().atOffset(ZoneOffset.UTC));
        dto.setProfileSizes(profileSizes(product, profile));
        dto.setAvailableInProfileSizes(availableInProfileSizes(product, profile));
        return dto;
    }

    public static ProductVariant variant(Product.Variant variant) {
        return new ProductVariant(variant.size(), app.skim.contract.model.Availability.fromValue(variant.availability().name()));
    }
}
