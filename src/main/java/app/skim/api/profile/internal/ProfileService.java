package app.skim.api.profile.internal;

import app.skim.api.identity.SessionUser;
import app.skim.api.profile.Gender;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.BudgetByCategory;
import app.skim.contract.model.ClothingSize;
import app.skim.contract.model.ErrorCode;
import app.skim.contract.model.Lifestyle;
import app.skim.contract.model.Profile;
import app.skim.contract.model.Tastes;
import java.time.Clock;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

/** Règles du profil de style et du quiz (ADR 0011). */
@Service
public class ProfileService implements ProfileQueries {

    private static final int MIN_RATED_OUTFITS = 5;

    private final ProfileStore store;
    private final QuizReferenceData referenceData;
    private final JsonMapper json;
    private final Clock clock;

    ProfileService(ProfileStore store, QuizReferenceData referenceData, JsonMapper json, Clock clock) {
        this.store = store;
        this.referenceData = referenceData;
        this.json = json;
        this.clock = clock;
    }

    // ───── Lecture ─────

    @Override
    @Transactional(readOnly = true)
    public Profile contractView(UUID userId) {
        Profile profile = new Profile();
        profile.setOnboardingStep(0);
        store.find(userId).ifPresent(stored -> {
            profile.setOnboardingStep(stored.onboardingStep());
            Map<Section, String> s = stored.sections();
            profile.setMorphology(read(s.get(Section.MORPHOLOGY), app.skim.contract.model.Morphology.class));
            profile.setSizes(read(s.get(Section.SIZES), app.skim.contract.model.Sizes.class));
            profile.setDealBreakers(read(s.get(Section.DEAL_BREAKERS), app.skim.contract.model.DealBreakers.class));
            profile.setTastes(read(s.get(Section.TASTES), Tastes.class));
            profile.setLifestyle(read(s.get(Section.LIFESTYLE), Lifestyle.class));
            profile.setBudget(read(s.get(Section.BUDGET), app.skim.contract.model.Budget.class));
            profile.setBrands(read(s.get(Section.BRANDS), app.skim.contract.model.Brands.class));
        });
        return profile;
    }

    @Override
    @Transactional(readOnly = true)
    public StyleProfile styleProfile(UUID userId) {
        Profile p = contractView(userId);
        Gender gender = p.getMorphology() == null ? Gender.UNSPECIFIED : Gender.valueOf(p.getMorphology().getGender().getValue());
        List<String> tops = p.getSizes() == null ? List.of() : p.getSizes().getTops().stream().map(ClothingSize::getValue).toList();
        List<String> bottoms = p.getSizes() == null ? List.of() : p.getSizes().getBottoms().stream().map(ClothingSize::getValue).toList();
        List<String> shoes = p.getSizes() == null ? List.of() : p.getSizes().getShoes().stream().map(String::valueOf).toList();
        Set<String> avoided = p.getBrands() == null ? Set.of() : Set.copyOf(p.getBrands().getAvoided());
        Set<GarmentType> neverWorn = p.getTastes() == null ? Set.of()
                : p.getTastes().getNeverWorn().stream().map(g -> GarmentType.valueOf(g.getValue())).collect(Collectors.toSet());
        Map<Category, Integer> budget = p.getBudget() == null ? Map.of() : budgetMap(p.getBudget().getMonthlyByCategory());
        return new StyleProfile(userId, p.getOnboardingStep(), gender, tops, bottoms, shoes, avoided, neverWorn, budget);
    }

    // ───── Étapes du quiz ─────

    @Transactional
    public Profile saveMorphology(SessionUser user, app.skim.contract.model.Morphology morphology) {
        return save(user, Section.MORPHOLOGY, morphology);
    }

    @Transactional
    public Profile saveSizes(SessionUser user, app.skim.contract.model.Sizes sizes) {
        return save(user, Section.SIZES, sizes);
    }

    @Transactional
    public Profile saveDealBreakers(SessionUser user, app.skim.contract.model.DealBreakers dealBreakers) {
        dealBreakers.setOther(dealBreakers.getOther().trim());
        return save(user, Section.DEAL_BREAKERS, dealBreakers);
    }

    @Transactional
    public Profile saveTastes(SessionUser user, Tastes tastes) {
        Set<String> known = referenceData.outfitIds();
        Set<String> rated = new HashSet<>(tastes.getLikedOutfitIds());
        rated.addAll(tastes.getDislikedOutfitIds());
        if (rated.stream().anyMatch(id -> !known.contains(id))) {
            throw SkimException.invalidField("likedOutfitIds", "Tenue inconnue.");
        }
        if (tastes.getLikedOutfitIds().stream().anyMatch(tastes.getDislikedOutfitIds()::contains)) {
            throw SkimException.invalidField("dislikedOutfitIds", "Une tenue ne peut pas être à la fois aimée et rejetée.");
        }
        if (rated.size() < MIN_RATED_OUTFITS) {
            throw SkimException.invalidField("likedOutfitIds", "Au moins " + MIN_RATED_OUTFITS + " tenues doivent être notées.");
        }
        return save(user, Section.TASTES, tastes);
    }

    @Transactional
    public Profile saveLifestyle(SessionUser user, Lifestyle lifestyle) {
        List<Integer> shares = List.of(lifestyle.getOFFICE(), lifestyle.getREMOTE(), lifestyle.getNIGHTOUT(),
                lifestyle.getCASUALSPORT(), lifestyle.getSTREETWEAR());
        if (shares.stream().anyMatch(share -> share % 10 != 0)) {
            throw SkimException.invalidField("lifestyle", "Chaque part est un multiple de 10.");
        }
        if (shares.stream().mapToInt(Integer::intValue).sum() != 100) {
            throw SkimException.invalidField("lifestyle", "La somme des parts doit valoir 100.");
        }
        return save(user, Section.LIFESTYLE, lifestyle);
    }

    @Transactional
    public Profile saveBudget(SessionUser user, app.skim.contract.model.Budget budget) {
        List<Category> visible = styleProfile(user.id()).visibleCategories();
        budgetMap(budget.getMonthlyByCategory()).keySet().stream()
                .filter(category -> !visible.contains(category))
                .findFirst()
                .ifPresent(category -> {
                    throw SkimException.invalidField("monthlyByCategory." + category.name(),
                            "Catégorie non proposée pour ce profil.");
                });
        return save(user, Section.BUDGET, budget);
    }

    @Transactional
    public Profile saveBrands(SessionUser user, app.skim.contract.model.Brands brands) {
        brands.setLiked(cleanBrands("liked", brands.getLiked()));
        brands.setAvoided(cleanBrands("avoided", brands.getAvoided()));
        return save(user, Section.BRANDS, brands);
    }

    /** Clôt le quiz : les 7 étapes doivent être enregistrées (ADR 0011). */
    @Transactional(readOnly = true)
    public void requireComplete(UUID userId) {
        boolean complete = store.find(userId)
                .map(stored -> stored.sections().size() == Section.values().length)
                .orElse(false);
        if (!complete) {
            throw new SkimException(ErrorCode.ONBOARDING_INCOMPLETE, HttpStatus.CONFLICT,
                    "Les 7 étapes du quiz doivent être enregistrées.");
        }
    }

    /**
     * Pendant le quiz, une étape n'est acceptée que si la précédente est enregistrée ; une fois le quiz
     * terminé, toute section est modifiable dans n'importe quel ordre.
     */
    private Profile save(SessionUser user, Section section, Object payload) {
        if (!user.onboardingCompleted()) {
            int reached = store.find(user.id()).map(ProfileStore.StoredProfile::onboardingStep).orElse(0);
            if (section.step > reached + 1) {
                throw new SkimException(ErrorCode.STEP_OUT_OF_ORDER, HttpStatus.CONFLICT,
                        "L'étape " + (reached + 1) + " doit être enregistrée avant l'étape " + section.step + ".");
            }
        }
        store.saveSection(user.id(), section, json.writeValueAsString(payload), clock.instant());
        return contractView(user.id());
    }

    private static Set<String> cleanBrands(String field, Set<String> brands) {
        Set<String> seen = new HashSet<>();
        Set<String> cleaned = new LinkedHashSet<>();
        for (String brand : brands) {
            String trimmed = brand.trim();
            if (trimmed.isEmpty()) {
                throw SkimException.invalidField(field, "Nom de marque vide.");
            }
            if (seen.add(trimmed.toLowerCase(Locale.ROOT))) {
                cleaned.add(trimmed);
            }
        }
        return cleaned;
    }

    private static Map<Category, Integer> budgetMap(BudgetByCategory budget) {
        Map<Category, Integer> map = new EnumMap<>(Category.class);
        Stream.of(
                        Map.entry(Category.TOPS, nullable(budget.getTOPS())),
                        Map.entry(Category.BOTTOMS, nullable(budget.getBOTTOMS())),
                        Map.entry(Category.SHOES, nullable(budget.getSHOES())),
                        Map.entry(Category.ACCESSORIES, nullable(budget.getACCESSORIES())),
                        Map.entry(Category.DRESSES, nullable(budget.getDRESSES())),
                        Map.entry(Category.SKIRTS, nullable(budget.getSKIRTS())))
                .filter(e -> e.getValue() >= 0)
                .forEach(e -> map.put(e.getKey(), e.getValue()));
        return map;
    }

    private static int nullable(Integer value) {
        return value == null ? -1 : value;
    }

    private <T> T read(String document, Class<T> type) {
        return document == null ? null : json.readValue(document, type);
    }

}
