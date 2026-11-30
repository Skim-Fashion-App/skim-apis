package app.skim.api.profile.web;

import app.skim.api.identity.AccountCommands;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.CurrentUserViews;
import app.skim.api.identity.Language;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.internal.ProfileService;
import app.skim.api.profile.internal.ProfileWebSupport;
import app.skim.contract.api.ProfileApi;
import app.skim.contract.model.Brands;
import app.skim.contract.model.Budget;
import app.skim.contract.model.CurrentUser;
import app.skim.contract.model.DealBreakers;
import app.skim.contract.model.Lifestyle;
import app.skim.contract.model.Morphology;
import app.skim.contract.model.Outfit;
import app.skim.contract.model.Preferences;
import app.skim.contract.model.Profile;
import app.skim.contract.model.ShippingAddress;
import app.skim.contract.model.Sizes;
import app.skim.contract.model.Tastes;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Routes du profil (tag {@code Profile}) ; l'utilisateur est toujours celui de la session. */
@RestController
class ProfileController implements ProfileApi {

    private final ProfileService profiles;
    private final ProfileWebSupport support;
    private final CurrentUserProvider currentUser;
    private final AccountCommands accounts;
    private final CurrentUserViews views;

    ProfileController(
            ProfileService profiles,
            ProfileWebSupport support,
            CurrentUserProvider currentUser,
            AccountCommands accounts,
            CurrentUserViews views) {
        this.profiles = profiles;
        this.support = support;
        this.currentUser = currentUser;
        this.accounts = accounts;
        this.views = views;
    }

    @Override
    public ResponseEntity<Profile> getProfile() {
        return ResponseEntity.ok(profiles.contractView(currentUser.require().id()));
    }

    @Override
    public ResponseEntity<Profile> saveMorphology(Morphology morphology) {
        return ResponseEntity.ok(profiles.saveMorphology(currentUser.require(), morphology));
    }

    @Override
    public ResponseEntity<Profile> saveSizes(Sizes sizes) {
        return ResponseEntity.ok(profiles.saveSizes(currentUser.require(), sizes));
    }

    @Override
    public ResponseEntity<Profile> saveDealBreakers(DealBreakers dealBreakers) {
        return ResponseEntity.ok(profiles.saveDealBreakers(currentUser.require(), dealBreakers));
    }

    @Override
    public ResponseEntity<Profile> saveTastes(Tastes tastes) {
        return ResponseEntity.ok(profiles.saveTastes(currentUser.require(), tastes));
    }

    @Override
    public ResponseEntity<Profile> saveLifestyle(Lifestyle lifestyle) {
        return ResponseEntity.ok(profiles.saveLifestyle(currentUser.require(), lifestyle));
    }

    @Override
    public ResponseEntity<Profile> saveBudget(Budget budget) {
        return ResponseEntity.ok(profiles.saveBudget(currentUser.require(), budget));
    }

    @Override
    public ResponseEntity<Profile> saveBrands(Brands brands) {
        return ResponseEntity.ok(profiles.saveBrands(currentUser.require(), brands));
    }

    @Override
    public ResponseEntity<CurrentUser> completeOnboarding() {
        SessionUser user = currentUser.require();
        profiles.requireComplete(user.id());
        accounts.markOnboardingCompleted(user.id());
        return ResponseEntity.ok(views.currentUser(user.id()));
    }

    @Override
    public ResponseEntity<ShippingAddress> getShippingAddress() {
        return support.shippingAddress(currentUser.require().id())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @Override
    public ResponseEntity<ShippingAddress> saveShippingAddress(ShippingAddress address) {
        return ResponseEntity.ok(support.saveShippingAddress(currentUser.require().id(), address));
    }

    @Override
    public ResponseEntity<CurrentUser> savePreferences(Preferences preferences) {
        SessionUser user = currentUser.require();
        accounts.changeLanguage(user.id(), Language.fromCode(preferences.getLanguage().getValue()));
        return ResponseEntity.ok(views.currentUser(user.id()));
    }

    @Override
    public ResponseEntity<List<Outfit>> listQuizOutfits() {
        return ResponseEntity.ok(support.outfits());
    }

    @Override
    public ResponseEntity<List<String>> listBrandSuggestions() {
        return ResponseEntity.ok(support.brandSuggestions());
    }
}
