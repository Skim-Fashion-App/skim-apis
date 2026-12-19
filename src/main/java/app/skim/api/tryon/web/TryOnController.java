package app.skim.api.tryon.web;

import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.SessionUser;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.shared.StoredImage;
import app.skim.api.tryon.internal.TryOnService;
import app.skim.contract.api.TryOnApi;
import app.skim.contract.model.TryOnPeriod;
import app.skim.contract.model.TryOnQuota;
import app.skim.contract.model.TryOnResult;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.ZoneOffset;
import java.util.UUID;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Essayage virtuel de l'abonné connecté (tag {@code TryOn}, ADR 0025). */
@RestController
class TryOnController implements TryOnApi {

    private final TryOnService tryOns;
    private final ProfileQueries profiles;
    private final CurrentUserProvider currentUser;
    private final HttpServletRequest request;

    TryOnController(TryOnService tryOns, ProfileQueries profiles, CurrentUserProvider currentUser, HttpServletRequest request) {
        this.tryOns = tryOns;
        this.profiles = profiles;
        this.currentUser = currentUser;
        this.request = request;
    }

    @Override
    public ResponseEntity<TryOnQuota> getTryOnQuota() {
        return ResponseEntity.ok(toContract(tryOns.quota(currentUser.require())));
    }

    @Override
    public ResponseEntity<TryOnResult> tryOnProduct(UUID productId, Resource body) {
        // Contrôlée comme toute image envoyée, puis oubliée : aucun fournisseur ne la reçoit (ADR 0025).
        try {
            StoredImage.fromUpload(body.getInputStream(), request.getContentType());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        SessionUser user = currentUser.require();
        TryOnService.Result result = tryOns.tryOn(user, profiles.styleProfile(user.id()), productId);
        return ResponseEntity.status(HttpStatus.CREATED).body(new TryOnResult()
                .id(result.id())
                .productId(result.product().id())
                .imageUrl(result.product().imageUrl())
                .createdAt(result.createdAt().atOffset(ZoneOffset.UTC))
                .quota(toContract(result.quota())));
    }

    private static TryOnQuota toContract(TryOnService.Quota quota) {
        return new TryOnQuota()
                .used(quota.used())
                .limit(quota.limit())
                .remaining(quota.remaining())
                .period(TryOnPeriod.fromValue(quota.period().name()))
                .resetsAt(quota.resetsAt() == null ? null : quota.resetsAt().atOffset(ZoneOffset.UTC));
    }
}
