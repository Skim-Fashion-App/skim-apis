package app.skim.api.occasions.web;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductViews;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.SessionUser;
import app.skim.api.occasions.internal.Occasion;
import app.skim.api.occasions.internal.OccasionService;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.StoredImage;
import app.skim.api.team.CuratorScope;
import app.skim.contract.api.OccasionsApi;
import app.skim.contract.model.OccasionAnswerInput;
import app.skim.contract.model.OccasionForStaff;
import app.skim.contract.model.OccasionForStaffPage;
import app.skim.contract.model.OccasionInput;
import app.skim.contract.model.OccasionOption;
import app.skim.contract.model.OccasionPage;
import app.skim.contract.model.OccasionPhoto;
import app.skim.contract.model.OccasionResponse;
import app.skim.contract.model.OccasionStatus;
import app.skim.contract.model.OccasionType;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Demandes sur occasion (tag {@code Occasions}) : envoi par l'abonné, réponse par l'équipe (ADR 0022). */
@RestController
class OccasionsController implements OccasionsApi {

    private final OccasionService occasions;
    private final ProductViews views;
    private final ProfileQueries profiles;
    private final AccountDirectory accounts;
    private final CuratorScope scope;
    private final CurrentUserProvider currentUser;
    private final HttpServletRequest request;

    OccasionsController(OccasionService occasions, ProductViews views, ProfileQueries profiles, AccountDirectory accounts,
            CuratorScope scope, CurrentUserProvider currentUser, HttpServletRequest request) {
        this.occasions = occasions;
        this.views = views;
        this.profiles = profiles;
        this.accounts = accounts;
        this.scope = scope;
        this.currentUser = currentUser;
        this.request = request;
    }

    // ───── Abonnés ─────

    @Override
    public ResponseEntity<OccasionPage> listOccasions(Integer page, Integer size) {
        SessionUser user = currentUser.require();
        StyleProfile profile = profiles.styleProfile(user.id());
        PageResult<app.skim.contract.model.Occasion> result = occasions.mine(user, page, size).map(o -> forSubscriber(o, profile));
        return ResponseEntity.ok(new OccasionPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Occasion> createOccasion(OccasionInput input) {
        SessionUser user = currentUser.require();
        Occasion created = occasions.create(user, input.getType().getValue(), input.getDate(), input.getBudget(), input.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(forSubscriber(created, profiles.styleProfile(user.id())));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Occasion> getOccasion(UUID occasionId) {
        SessionUser user = currentUser.require();
        return ResponseEntity.ok(forSubscriber(occasions.mine(user, occasionId), profiles.styleProfile(user.id())));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Occasion> addOccasionPhoto(UUID occasionId, Resource body) {
        SessionUser user = currentUser.require();
        Occasion occasion = occasions.addPhoto(user, occasionId, upload(body));
        return ResponseEntity.status(HttpStatus.CREATED).body(forSubscriber(occasion, profiles.styleProfile(user.id())));
    }

    @Override
    public ResponseEntity<Resource> getOccasionPhoto(UUID occasionId, UUID photoId) {
        return occasions.photo(currentUser.require(), occasionId, photoId).toResponse();
    }

    // ───── Équipe ─────

    @Override
    public ResponseEntity<OccasionForStaffPage> listOccasionsForStaff(OccasionStatus status, Integer page, Integer size) {
        Boolean answered = status == null ? null : status == OccasionStatus.ANSWERED;
        PageResult<Occasion> result = occasions.ofScope(currentUser.require(), answered, page, size);
        Map<UUID, AccountSummary> subscribers = accounts.findAll(result.items().stream().map(Occasion::subscriberId).toList());
        PageResult<OccasionForStaff> views = result.map(o -> forStaff(o, subscribers.get(o.subscriberId())));
        return ResponseEntity.ok(new OccasionForStaffPage(views.total(), views.page(), views.size(), views.items()));
    }

    @Override
    public ResponseEntity<OccasionForStaff> getOccasionForStaff(UUID occasionId) {
        return ResponseEntity.ok(forStaff(occasions.ofScope(currentUser.require(), occasionId)));
    }

    @Override
    public ResponseEntity<Resource> getOccasionPhotoForStaff(UUID occasionId, UUID photoId) {
        return occasions.photoOfScope(currentUser.require(), occasionId, photoId).toResponse();
    }

    @Override
    public ResponseEntity<OccasionForStaff> answerOccasion(UUID occasionId, OccasionAnswerInput input) {
        List<Occasion.Option> options = input.getOptions().stream()
                .map(o -> new Occasion.Option(o.getTitle(), List.copyOf(o.getProductIds())))
                .toList();
        return ResponseEntity.ok(forStaff(occasions.answer(currentUser.require(), occasionId, input.getMessage(), options)));
    }

    // ───── Vues ─────

    private StoredImage upload(Resource body) {
        try {
            return StoredImage.fromUpload(body.getInputStream(), request.getContentType());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private app.skim.contract.model.Occasion forSubscriber(Occasion o, StyleProfile profile) {
        return new app.skim.contract.model.Occasion()
                .id(o.id())
                .type(OccasionType.fromValue(o.type()))
                .date(o.date())
                .budget(o.budget())
                .description(o.description())
                .photos(photos("/api/v1/occasions/", o))
                .status(status(o))
                .createdAt(utc(o.createdAt()))
                .response(response(o, profile));
    }

    private OccasionForStaff forStaff(Occasion o) {
        return forStaff(o, accounts.find(o.subscriberId()).orElseThrow());
    }

    /** Les articles sont vus avec le profil de l'abonné, comme en curation ; aucune donnée de contact (ADR 0010). */
    private OccasionForStaff forStaff(Occasion o, AccountSummary subscriber) {
        String curatorName = scope.curatorOf(o.subscriberId()).flatMap(accounts::find).map(AccountSummary::firstName).orElse(null);
        return new OccasionForStaff()
                .id(o.id())
                .subscriberId(o.subscriberId())
                .subscriberFirstName(subscriber.firstName())
                .curatorName(curatorName)
                .type(OccasionType.fromValue(o.type()))
                .date(o.date())
                .budget(o.budget())
                .description(o.description())
                .photos(photos("/api/v1/curation/occasions/", o))
                .status(status(o))
                .createdAt(utc(o.createdAt()))
                .response(response(o, profiles.styleProfile(o.subscriberId())));
    }

    private OccasionResponse response(Occasion o, StyleProfile profile) {
        if (!o.answered()) {
            return null;
        }
        Map<UUID, Product> products = occasions.visibleProducts(o, profile);
        return new OccasionResponse()
                .message(o.answer().message())
                .curatorName(o.answer().curatorName())
                .answeredAt(utc(o.answer().answeredAt()))
                .options(o.answer().options().stream()
                        .map(option -> new OccasionOption()
                                .title(option.title())
                                .products(option.productIds().stream()
                                        .map(products::get)
                                        .filter(Objects::nonNull)
                                        .map(p -> views.toContract(p, profile))
                                        .toList()))
                        .toList());
    }

    private static List<OccasionPhoto> photos(String base, Occasion o) {
        return o.photoIds().stream()
                .map(id -> new OccasionPhoto().id(id).url(base + o.id() + "/photos/" + id))
                .toList();
    }

    private static OccasionStatus status(Occasion o) {
        return o.answered() ? OccasionStatus.ANSWERED : OccasionStatus.PENDING;
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
