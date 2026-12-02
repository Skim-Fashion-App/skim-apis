package app.skim.api.support;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Réponses au quiz pour les tests, avec des valeurs par défaut valides et modifiables. */
public final class Quiz {

    String gender = "FEMALE";
    List<String> tops = List.of("S", "M");
    List<String> bottoms = List.of("S", "M");
    List<Integer> shoes = List.of(38, 39);
    List<String> neverWorn = List.of("SHORTS", "CROP_TOP");
    List<String> liked = List.of("COS", "Uniqlo");
    List<String> avoided = List.of("Bershka");
    Map<String, Integer> budget = new LinkedHashMap<>(Map.of(
            "TOPS", 8000, "BOTTOMS", 6000, "SHOES", 5000, "ACCESSORIES", 3000, "DRESSES", 6000, "SKIRTS", 4000));

    public static Quiz defaults() {
        return new Quiz();
    }

    public Quiz gender(String gender) {
        this.gender = gender;
        if (gender.equals("MALE")) {
            budget.remove("DRESSES");
            budget.remove("SKIRTS");
        }
        return this;
    }

    public Quiz sizes(List<String> tops, List<String> bottoms, List<Integer> shoes) {
        this.tops = tops;
        this.bottoms = bottoms;
        this.shoes = shoes;
        return this;
    }

    public Quiz neverWorn(String... garments) {
        this.neverWorn = List.of(garments);
        return this;
    }

    public Quiz avoidedBrands(String... brands) {
        this.avoided = List.of(brands);
        return this;
    }

    public Quiz budget(String category, int cents) {
        this.budget.put(category, cents);
        return this;
    }

    Map<String, Object> morphology() {
        return Map.of("gender", gender, "heightCm", 168, "weightKg", 60);
    }

    Map<String, Object> sizes() {
        return Map.of("tops", tops, "bottoms", bottoms, "shoes", shoes);
    }

    static Map<String, Object> dealBreakers() {
        return Map.of("items", List.of("TIGHT_SHOULDERS", "SEE_THROUGH"), "other", "");
    }

    Map<String, Object> tastes() {
        return Map.of("likedOutfitIds", List.of("o01", "o05", "o09"), "dislikedOutfitIds", List.of("o03", "o12"),
                "neverWorn", neverWorn);
    }

    static Map<String, Object> lifestyle() {
        return Map.of("OFFICE", 40, "REMOTE", 30, "NIGHT_OUT", 10, "CASUAL_SPORT", 10, "STREETWEAR", 10);
    }

    Map<String, Object> budgetSection() {
        return Map.of("barriers", List.of("FIT_UNCERTAINTY"), "monthlyByCategory", budget);
    }

    Map<String, Object> brands() {
        Map<String, Object> brands = new LinkedHashMap<>();
        brands.put("liked", liked);
        brands.put("avoided", avoided);
        brands.put("behavior", "PLANNED");
        brands.put("mainFrustration", "SIZE_INCONSISTENCY");
        return brands;
    }

    /** Sections dans l'ordre du quiz : chemin, corps. */
    public List<Map.Entry<String, Object>> steps() {
        return List.of(
                Map.entry("/api/v1/me/profile/morphology", morphology()),
                Map.entry("/api/v1/me/profile/sizes", sizes()),
                Map.entry("/api/v1/me/profile/deal-breakers", dealBreakers()),
                Map.entry("/api/v1/me/profile/tastes", tastes()),
                Map.entry("/api/v1/me/profile/lifestyle", lifestyle()),
                Map.entry("/api/v1/me/profile/budget", budgetSection()),
                Map.entry("/api/v1/me/profile/brands", brands()));
    }
}
