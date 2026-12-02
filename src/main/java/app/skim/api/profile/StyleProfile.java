package app.skim.api.profile;

import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Ce que les autres modules ont besoin de savoir du profil de style d'un abonné : visibilité des articles,
 * tailles, contraintes de curation. Jamais l'adresse de livraison (ADR 0010).
 *
 * @param topSizes tailles de hauts (« S », « M »…), dans l'ordre déclaré
 * @param shoeSizes pointures, sous forme de texte (« 38 ») comme les déclinaisons du catalogue
 * @param avoidedBrands marques à éviter, telles que saisies
 * @param monthlyBudget budget mensuel par catégorie, en centimes ; une catégorie absente n'a pas de budget
 */
public record StyleProfile(
        UUID userId,
        int onboardingStep,
        Gender gender,
        List<String> topSizes,
        List<String> bottomSizes,
        List<String> shoeSizes,
        Set<String> avoidedBrands,
        Set<GarmentType> neverWorn,
        Map<Category, Integer> monthlyBudget) {

    private static final List<Category> BASE = List.of(Category.TOPS, Category.BOTTOMS, Category.SHOES, Category.ACCESSORIES);
    private static final List<Category> ALL = List.of(Category.values());

    public StyleProfile {
        topSizes = List.copyOf(topSizes);
        bottomSizes = List.copyOf(bottomSizes);
        shoeSizes = List.copyOf(shoeSizes);
        avoidedBrands = Set.copyOf(avoidedBrands);
        neverWorn = Set.copyOf(neverWorn);
        monthlyBudget = Map.copyOf(monthlyBudget);
    }

    public static StyleProfile empty(UUID userId) {
        return new StyleProfile(userId, 0, Gender.UNSPECIFIED, List.of(), List.of(), List.of(), Set.of(), Set.of(), Map.of());
    }

    /** Catégories visibles : robes et jupes masquées pour un profil homme (ADR 0012). */
    public List<Category> visibleCategories() {
        return gender == Gender.MALE ? BASE : ALL;
    }

    /**
     * Tailles du profil pertinentes pour une catégorie : hauts et robes → hauts ; bas et jupes → bas ;
     * chaussures → pointures ; accessoires → taille unique.
     */
    public List<String> sizesFor(Category category) {
        return switch (category) {
            case TOPS, DRESSES -> topSizes;
            case BOTTOMS, SKIRTS -> bottomSizes;
            case SHOES -> shoeSizes;
            case ACCESSORIES -> List.of("TU");
        };
    }

    /** Vrai si le quiz a enregistré des tailles ; sinon, le catalogue ne filtre pas sur les tailles. */
    public boolean hasSizes() {
        return !topSizes.isEmpty() || !bottomSizes.isEmpty() || !shoeSizes.isEmpty();
    }
}
