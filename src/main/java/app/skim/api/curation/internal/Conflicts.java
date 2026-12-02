package app.skim.api.curation.internal;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductViews;
import app.skim.api.drops.Removal;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.GarmentType;
import app.skim.contract.model.Category;
import app.skim.contract.model.Conflict;
import app.skim.contract.model.ConflictType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.stereotype.Component;

/**
 * Conflits entre un article et le profil de l'abonné (ADR 0014). Ils informent le curateur ; seule
 * l'indisponibilité dans toutes ses tailles est bloquante (à la publication).
 */
@Component
class Conflicts {

    private final ProductViews views;

    Conflicts(ProductViews views) {
        this.views = views;
    }

    /**
     * @param removals retraits de l'abonné dans ses drops publiés
     * @param excludedDropId drop affiché, dont les retraits ne comptent pas comme « déjà retiré »
     */
    List<Conflict> of(Product product, StyleProfile profile, List<Removal> removals, UUID excludedDropId) {
        List<Conflict> conflicts = new ArrayList<>();
        profile.avoidedBrands().stream()
                .filter(brand -> brand.toLowerCase(Locale.ROOT).equals(product.brand().toLowerCase(Locale.ROOT)))
                .findFirst()
                .ifPresent(brand -> conflicts.add(new Conflict(ConflictType.AVOIDED_BRAND, false).brand(brand)));
        product.garmentTypes().stream()
                .filter(profile.neverWorn()::contains)
                .sorted(Comparator.comparing(GarmentType::name))
                .forEach(garment -> conflicts.add(new Conflict(ConflictType.NEVER_WORN, false)
                        .garmentType(app.skim.contract.model.GarmentType.fromValue(garment.name()))));
        Integer budget = profile.monthlyBudget().get(product.category());
        if (budget != null && product.price() > budget) {
            conflicts.add(new Conflict(ConflictType.OVER_BUDGET, false)
                    .category(Category.fromValue(product.category().name()))
                    .budget(budget));
        }
        removals.stream()
                .filter(r -> r.productId().equals(product.id()) && !r.dropId().equals(excludedDropId))
                .max(Comparator.comparing(Removal::removedAt))
                .ifPresent(r -> conflicts.add(new Conflict(ConflictType.PREVIOUSLY_REMOVED, false)
                        .removedFromDropId(r.dropId())
                        .removedWeekOf(r.weekOf())));
        if (views.availabilityInProfileSizes(product, profile) == Availability.UNAVAILABLE) {
            conflicts.add(new Conflict(ConflictType.SIZE_UNAVAILABLE, true));
        }
        return conflicts;
    }
}
