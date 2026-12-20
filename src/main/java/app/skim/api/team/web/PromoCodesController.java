package app.skim.api.team.web;

import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.CurrentUserViews;
import app.skim.api.identity.Feature;
import app.skim.api.identity.SessionUser;
import app.skim.api.shared.AttemptLimiter;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.team.internal.PromoCode;
import app.skim.api.team.internal.PromoCodeService;
import app.skim.contract.api.PromoCodesApi;
import app.skim.contract.model.CreatePromoCodeRequest;
import app.skim.contract.model.CurrentUser;
import app.skim.contract.model.ErrorCode;
import app.skim.contract.model.PromoCodeKind;
import app.skim.contract.model.PromoCodePage;
import app.skim.contract.model.RedeemPromoCodeRequest;
import app.skim.contract.model.UpdatePromoCodeStatusRequest;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Codes promo (tag {@code PromoCodes}, ADR 0029) : administration et utilisation par l'abonné. */
@RestController
class PromoCodesController implements PromoCodesApi {

    /** Codes refusés : par compte, puis par adresse IP (plusieurs comptes derrière une même adresse). */
    private static final AttemptLimiter.Limit FAILURES_PER_ACCOUNT = new AttemptLimiter.Limit(10, Duration.ofHours(1));
    private static final AttemptLimiter.Limit FAILURES_PER_IP = new AttemptLimiter.Limit(30, Duration.ofHours(1));

    private final PromoCodeService promoCodes;
    private final CurrentUserProvider currentUser;
    private final CurrentUserViews views;
    private final AttemptLimiter limiter;
    private final HttpServletRequest request;

    PromoCodesController(PromoCodeService promoCodes, CurrentUserProvider currentUser, CurrentUserViews views,
            AttemptLimiter limiter, HttpServletRequest request) {
        this.promoCodes = promoCodes;
        this.currentUser = currentUser;
        this.views = views;
        this.limiter = limiter;
        this.request = request;
    }

    @Override
    public ResponseEntity<CurrentUser> redeemPromoCode(RedeemPromoCodeRequest body) {
        SessionUser subscriber = currentUser.require();
        String accountKey = "promo-code:account:" + subscriber.id();
        String ipKey = "promo-code:ip:" + request.getRemoteAddr();
        limiter.check(accountKey, FAILURES_PER_ACCOUNT);
        limiter.check(ipKey, FAILURES_PER_IP);
        try {
            promoCodes.redeem(subscriber, body.getCode());
        } catch (SkimException e) {
            // Seuls les codes inconnus ou inutilisables sont comptés : c'est ce que ferait une recherche de codes au hasard.
            if (e.code() == ErrorCode.PROMO_CODE_INVALID) {
                limiter.recordFailure(accountKey, FAILURES_PER_ACCOUNT);
                limiter.recordFailure(ipKey, FAILURES_PER_IP);
            }
            throw e;
        }
        return ResponseEntity.ok(views.currentUser(subscriber.id()));
    }

    @Override
    public ResponseEntity<PromoCodePage> listPromoCodes(Integer page, Integer size) {
        PageResult<app.skim.contract.model.PromoCode> result = promoCodes.list(page, size).map(PromoCodesController::toDto);
        return ResponseEntity.ok(new PromoCodePage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.PromoCode> createPromoCode(CreatePromoCodeRequest body) {
        Set<Feature> features = body.getFeatures() == null ? Set.of()
                : body.getFeatures().stream().map(f -> Feature.valueOf(f.getValue())).collect(Collectors.toSet());
        PromoCode created = promoCodes.create(currentUser.require(), new PromoCodeService.NewPromoCode(
                body.getCode(), PromoCode.Kind.valueOf(body.getKind().getValue()), features, body.getDurationMonths(),
                body.getExpiresAt() == null ? null : body.getExpiresAt().toInstant(), body.getMaxRedemptions(),
                Boolean.TRUE.equals(body.getSignUpOnly())));
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(created));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.PromoCode> updatePromoCodeStatus(UUID promoCodeId,
            UpdatePromoCodeStatusRequest body) {
        return ResponseEntity.ok(toDto(promoCodes.setActive(promoCodeId, body.getActive())));
    }

    private static app.skim.contract.model.PromoCode toDto(PromoCode c) {
        return new app.skim.contract.model.PromoCode(c.id(), c.code(), PromoCodeKind.fromValue(c.kind().name()),
                c.features().stream().sorted().map(f -> app.skim.contract.model.Feature.fromValue(f.name())).toList(),
                c.durationMonths(), utc(c.expiresAt()), c.maxRedemptions(), c.signUpOnly(), c.active(), c.redemptionCount(),
                utc(c.createdAt()));
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }
}
