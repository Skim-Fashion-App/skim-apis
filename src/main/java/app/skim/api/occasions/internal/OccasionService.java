package app.skim.api.occasions.internal;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductCatalog;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.shared.StoredImage;
import app.skim.api.team.CuratorScope;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Demandes sur occasion (ADR 0022). L'abonné Premium ne voit que les siennes ; l'équipe, celles de son périmètre
 * (ADR 0010) : hors périmètre ou inexistante, une demande donne {@code 404}.
 */
@Service
public class OccasionService {

    static final int MAX_PHOTOS = 5;
    private static final int MIN_DESCRIPTION = 10;

    private final OccasionStore store;
    private final CuratorScope scope;
    private final AccountDirectory accounts;
    private final ProfileQueries profiles;
    private final ProductCatalog catalog;
    private final Clock clock;

    OccasionService(OccasionStore store, CuratorScope scope, AccountDirectory accounts, ProfileQueries profiles,
            ProductCatalog catalog, Clock clock) {
        this.store = store;
        this.scope = scope;
        this.accounts = accounts;
        this.profiles = profiles;
        this.catalog = catalog;
        this.clock = clock;
    }

    // ───── Abonnés ─────

    @Transactional(readOnly = true)
    public PageResult<Occasion> mine(SessionUser user, int page, int size) {
        requirePremium(user);
        return store.pageOfSubscriber(user.id(), page, size);
    }

    @Transactional(readOnly = true)
    public Occasion mine(SessionUser user, UUID id) {
        requirePremium(user);
        return store.find(id).filter(o -> o.subscriberId().equals(user.id())).orElseThrow(SkimException::notFound);
    }

    /** Date au plus tôt la veille en UTC : l'abonné peut être en avance sur UTC, jamais au-delà d'un jour. */
    @Transactional
    public Occasion create(SessionUser user, String type, LocalDate date, int budget, String description) {
        requirePremium(user);
        String text = description.strip();
        if (text.length() < MIN_DESCRIPTION) {
            throw SkimException.invalidField("description", "La description compte au moins " + MIN_DESCRIPTION + " caractères.");
        }
        if (date.isBefore(LocalDate.now(clock.withZone(ZoneOffset.UTC)).minusDays(1))) {
            throw SkimException.invalidField("date", "L'occasion ne peut pas être passée.");
        }
        UUID id = UUID.randomUUID();
        store.create(id, user.id(), type, date, budget, text, clock.instant());
        return store.find(id).orElseThrow();
    }

    /** Photo d'une demande en attente ; la demande est verrouillée pour compter les photos sans course. */
    @Transactional
    public Occasion addPhoto(SessionUser user, UUID id, StoredImage image) {
        requirePremium(user);
        OccasionStore.PhotoSlot slot = store.lockForPhoto(id)
                .filter(s -> s.subscriberId().equals(user.id()))
                .orElseThrow(SkimException::notFound);
        if (slot.answered()) {
            throw alreadyAnswered();
        }
        if (slot.photoCount() >= MAX_PHOTOS) {
            throw SkimException.invalidField("photos", "Une demande compte " + MAX_PHOTOS + " photos au plus.");
        }
        store.addPhoto(id, UUID.randomUUID(), slot.photoCount() + 1, image, clock.instant());
        return store.find(id).orElseThrow();
    }

    @Transactional(readOnly = true)
    public StoredImage photo(SessionUser user, UUID id, UUID photoId) {
        mine(user, id);
        return store.photo(id, photoId).orElseThrow(SkimException::notFound);
    }

    // ───── Équipe ─────

    /** {@code answered} nul : toutes les demandes du périmètre. */
    @Transactional(readOnly = true)
    public PageResult<Occasion> ofScope(SessionUser actor, Boolean answered, int page, int size) {
        return store.pageOfSubscribers(scope.accessibleSubscribers(actor, Feature.OCCASIONS), answered, page, size);
    }

    @Transactional(readOnly = true)
    public Occasion ofScope(SessionUser actor, UUID id) {
        Occasion occasion = store.find(id).orElseThrow(SkimException::notFound);
        scope.requireAccessible(actor, occasion.subscriberId(), Feature.OCCASIONS);
        return occasion;
    }

    @Transactional(readOnly = true)
    public StoredImage photoOfScope(SessionUser actor, UUID id, UUID photoId) {
        ofScope(actor, id);
        return store.photo(id, photoId).orElseThrow(SkimException::notFound);
    }

    /** Une seule réponse ; chaque article doit être visible pour l'abonné et ne figurer qu'une fois par option. */
    @Transactional
    public Occasion answer(SessionUser actor, UUID id, String message, List<Occasion.Option> options) {
        Occasion occasion = ofScope(actor, id);
        if (occasion.answered()) {
            throw alreadyAnswered();
        }
        String text = message.strip();
        if (text.isEmpty()) {
            throw SkimException.invalidField("message", "Le message est obligatoire.");
        }
        StyleProfile profile = profiles.styleProfile(occasion.subscriberId());
        List<Occasion.Option> cleaned = options.stream().map(o -> new Occasion.Option(o.title().strip(), o.productIds())).toList();
        for (Occasion.Option option : cleaned) {
            if (new HashSet<>(option.productIds()).size() != option.productIds().size()) {
                throw SkimException.invalidField("options", "Un article ne figure qu'une fois par option.");
            }
            for (UUID productId : option.productIds()) {
                if (catalog.findVisible(productId, profile).isEmpty()) {
                    throw SkimException.invalidField("options", "Article introuvable ou non visible pour l'abonné : " + productId);
                }
            }
        }
        String curatorName = accounts.find(actor.id()).map(AccountSummary::firstName).orElseThrow();
        if (!store.answer(id, text, actor.id(), curatorName, cleaned, clock.instant())) {
            throw alreadyAnswered();
        }
        return store.find(id).orElseThrow();
    }

    /** Articles de la réponse encore visibles pour l'abonné ; les autres sont omis de la réponse affichée. */
    @Transactional(readOnly = true)
    public Map<UUID, Product> visibleProducts(Occasion occasion, StyleProfile profile) {
        Map<UUID, Product> products = new HashMap<>();
        if (occasion.answered()) {
            occasion.answer().options().forEach(o -> o.productIds().forEach(productId ->
                    catalog.findVisible(productId, profile).ifPresent(p -> products.put(productId, p))));
        }
        return products;
    }

    private static SkimException alreadyAnswered() {
        return new SkimException(ErrorCode.OCCASION_ALREADY_ANSWERED, HttpStatus.CONFLICT, "La demande a déjà reçu une réponse.");
    }

    /** Un compte gratuit n'a pas accès aux demandes : erreur explicite, que le front traduit en invitation à passer Premium. */
    private static void requirePremium(SessionUser user) {
        if (!user.has(Feature.OCCASIONS)) {
            throw new SkimException(ErrorCode.PREMIUM_REQUIRED, HttpStatus.FORBIDDEN,
                    "Les demandes sur occasion sont réservées aux abonnés Premium.");
        }
    }
}
