package app.skim.api.team.internal;

import app.skim.api.identity.Feature;
import app.skim.api.identity.PromoCodeEnteredAtSignUp;
import app.skim.api.identity.SessionUser;
import app.skim.api.identity.admin.AccountAdministration;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.time.Clock;
import java.time.Instant;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.springframework.context.event.EventListener;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Codes promo (ADR 0029) : création par un administrateur, utilisation par l'abonné, fin des avantages offerts. */
@Service
public class PromoCodeService {

    /** Demande de création d'un code, telle que l'administrateur l'a saisie. */
    public record NewPromoCode(String code, PromoCode.Kind kind, Set<Feature> features, int durationMonths, Instant expiresAt,
            Integer maxRedemptions, boolean signUpOnly) {}

    private final PromoCodeStore store;
    private final AccountAdministration administration;
    private final TeamService team;
    private final Clock clock;

    PromoCodeService(PromoCodeStore store, AccountAdministration administration, TeamService team, Clock clock) {
        this.store = store;
        this.administration = administration;
        this.team = team;
        this.clock = clock;
    }

    // ───── Administration ─────

    @Transactional
    public PromoCode create(SessionUser admin, NewPromoCode request) {
        Instant now = clock.instant();
        if (request.kind() == PromoCode.Kind.FEATURES && request.features().isEmpty()) {
            throw SkimException.invalidField("features", "Un code FEATURES offre au moins une fonctionnalité.");
        }
        if (request.kind() == PromoCode.Kind.PREMIUM && !request.features().isEmpty()) {
            throw SkimException.invalidField("features", "Un code PREMIUM offre toutes les fonctionnalités : n'en listez aucune.");
        }
        if (request.expiresAt() != null && !request.expiresAt().isAfter(now)) {
            throw SkimException.invalidField("expiresAt", "La date d'expiration doit être dans le futur.");
        }
        PromoCode code = new PromoCode(UUID.randomUUID(), normalize(request.code()), request.kind(), request.features(),
                request.durationMonths(), request.expiresAt(), request.maxRedemptions(), request.signUpOnly(), true, 0, now);
        try {
            store.insert(code, admin.id());
        } catch (DuplicateKeyException e) {
            throw new SkimException(ErrorCode.PROMO_CODE_ALREADY_EXISTS, HttpStatus.CONFLICT, "Ce code existe déjà.");
        }
        return code;
    }

    @Transactional(readOnly = true)
    public PageResult<PromoCode> list(int page, int size) {
        return store.page(page, size);
    }

    /** Désactive ou réactive un code ; les avantages déjà accordés sont conservés. */
    @Transactional
    public PromoCode setActive(UUID id, boolean active) {
        store.find(id).orElseThrow(SkimException::notFound);
        store.setActive(id, active);
        return store.find(id).orElseThrow();
    }

    // ───── Utilisation ─────

    /** Utilisation depuis les paramètres de l'application. */
    @Transactional
    public void redeem(SessionUser subscriber, String code) {
        redeem(subscriber.id(), code, false);
    }

    /** Utilisation à l'inscription : dans la transaction de création du compte, qu'un refus annule. */
    @EventListener
    void on(PromoCodeEnteredAtSignUp event) {
        redeem(event.subscriberId(), event.code(), true);
    }

    private void redeem(UUID subscriberId, String rawCode, boolean atSignUp) {
        Instant now = clock.instant();
        PromoCode code = store.findByCode(normalize(rawCode)).orElseThrow(PromoCodeService::invalid);
        if (code.signUpOnly() && !atSignUp) {
            throw new SkimException(ErrorCode.PROMO_CODE_SIGN_UP_ONLY, HttpStatus.BAD_REQUEST,
                    "Ce code n'est utilisable qu'à l'inscription.");
        }
        if (!store.recordRedemption(code.id(), subscriberId, now)) {
            throw new SkimException(ErrorCode.PROMO_CODE_ALREADY_USED, HttpStatus.CONFLICT, "Vous avez déjà utilisé ce code.");
        }
        if (!store.countRedemptionIfUsable(code.id(), now)) {
            throw invalid(); // la transaction annule l'utilisation enregistrée
        }
        administration.offer(subscriberId, code.benefit());
    }

    // ───── Fin des avantages offerts ─────

    /**
     * Retire les avantages offerts arrivés à leur fin, et le curateur de l'abonné qui n'a plus ni drops ni occasions.
     * Toutes les minutes : un avantage peut donc durer jusqu'à une minute de plus que prévu.
     */
    @Scheduled(fixedDelay = 1, timeUnit = TimeUnit.MINUTES)
    @Transactional
    public void expireOfferedBenefits() {
        for (UUID subscriberId : administration.expireOfferedBenefits(clock.instant())) {
            team.unassignIfNotCurated(subscriberId, null);
        }
    }

    private static String normalize(String code) {
        return code.trim().toUpperCase(Locale.ROOT);
    }

    private static SkimException invalid() {
        return new SkimException(ErrorCode.PROMO_CODE_INVALID, HttpStatus.BAD_REQUEST, "Code promo inconnu, désactivé, expiré ou épuisé.");
    }
}
