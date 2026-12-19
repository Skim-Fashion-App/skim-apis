package app.skim.api.editorial.web;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductViews;
import app.skim.api.editorial.internal.Inspiration;
import app.skim.api.editorial.internal.InspirationService;
import app.skim.api.editorial.internal.InspirationText;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.profile.ProfileQueries;
import app.skim.api.profile.StyleProfile;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.StoredImage;
import app.skim.contract.api.EditorialApi;
import app.skim.contract.model.Category;
import app.skim.contract.model.InspirationForStaff;
import app.skim.contract.model.InspirationForStaffPage;
import app.skim.contract.model.InspirationInput;
import app.skim.contract.model.InspirationStatus;
import app.skim.contract.model.InspirationSummary;
import app.skim.contract.model.InspirationSummaryPage;
import app.skim.contract.model.ProductForUser;
import app.skim.contract.model.ProductForUserPage;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Inspirations (tag {@code Editorial}) : lecture par les abonnés, rédaction par l'équipe (ADR 0021). */
@RestController
class EditorialController implements EditorialApi {

    private final InspirationService inspirations;
    private final ProductViews views;
    private final ProfileQueries profiles;
    private final CurrentUserProvider currentUser;
    private final HttpServletRequest request;

    EditorialController(InspirationService inspirations, ProductViews views, ProfileQueries profiles,
            CurrentUserProvider currentUser, HttpServletRequest request) {
        this.inspirations = inspirations;
        this.views = views;
        this.profiles = profiles;
        this.currentUser = currentUser;
        this.request = request;
    }

    // ───── Abonnés ─────

    @Override
    public ResponseEntity<InspirationSummaryPage> listInspirations(Integer page, Integer size) {
        PageResult<InspirationSummary> result = inspirations.published(page, size).map(i -> new InspirationSummary()
                .id(i.id())
                .title(i.text().title())
                .excerpt(i.text().excerpt())
                .imageUrl(imageUrl("/api/v1/inspirations/", i))
                .publishedAt(utc(i.publishedAt())));
        return ResponseEntity.ok(new InspirationSummaryPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.Inspiration> getInspiration(UUID inspirationId) {
        StyleProfile profile = profiles.styleProfile(currentUser.require().id());
        InspirationService.Details details = inspirations.published(inspirationId, profile);
        Inspiration i = details.inspiration();
        return ResponseEntity.ok(new app.skim.contract.model.Inspiration()
                .id(i.id())
                .title(i.text().title())
                .excerpt(i.text().excerpt())
                .body(i.text().body())
                .imageUrl(imageUrl("/api/v1/inspirations/", i))
                .publishedAt(utc(i.publishedAt()))
                .products(products(details.products(), profile)));
    }

    @Override
    public ResponseEntity<Resource> getInspirationImage(UUID inspirationId, String v) {
        return inspirations.publishedImage(inspirationId).toResponse();
    }

    // ───── Équipe ─────

    @Override
    public ResponseEntity<InspirationForStaffPage> listInspirationsForStaff(Integer page, Integer size) {
        StyleProfile noProfile = noProfile();
        PageResult<InspirationForStaff> result = inspirations.all(page, size).map(d -> forStaff(d, noProfile));
        return ResponseEntity.ok(new InspirationForStaffPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<InspirationForStaff> createInspiration(InspirationInput input) {
        InspirationService.Details created = inspirations.create(text(input), currentUser.require().id());
        return ResponseEntity.status(HttpStatus.CREATED).body(forStaff(created, noProfile()));
    }

    @Override
    public ResponseEntity<InspirationForStaff> getInspirationForStaff(UUID inspirationId) {
        return ResponseEntity.ok(forStaff(inspirations.get(inspirationId), noProfile()));
    }

    @Override
    public ResponseEntity<InspirationForStaff> updateInspiration(UUID inspirationId, InspirationInput input) {
        return ResponseEntity.ok(forStaff(inspirations.update(inspirationId, text(input)), noProfile()));
    }

    @Override
    public ResponseEntity<Resource> getInspirationImageForStaff(UUID inspirationId, String v) {
        return inspirations.image(inspirationId).toResponse();
    }

    @Override
    public ResponseEntity<InspirationForStaff> uploadInspirationImage(UUID inspirationId, Resource body) {
        StoredImage image;
        try {
            image = StoredImage.fromUpload(body.getInputStream(), request.getContentType());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return ResponseEntity.ok(forStaff(inspirations.replaceImage(inspirationId, image), noProfile()));
    }

    @Override
    public ResponseEntity<InspirationForStaff> publishInspiration(UUID inspirationId) {
        return ResponseEntity.ok(forStaff(inspirations.publish(inspirationId), noProfile()));
    }

    @Override
    public ResponseEntity<InspirationForStaff> unpublishInspiration(UUID inspirationId) {
        return ResponseEntity.ok(forStaff(inspirations.unpublish(inspirationId), noProfile()));
    }

    @Override
    public ResponseEntity<ProductForUserPage> searchProductsForStaff(String q, Category category, Integer page, Integer size) {
        StyleProfile noProfile = noProfile();
        PageResult<ProductForUser> result = inspirations
                .searchCatalog(q, category == null ? null : app.skim.api.shared.Category.valueOf(category.getValue()),
                        noProfile.userId(), page, size)
                .map(p -> views.toContract(p, noProfile));
        return ResponseEntity.ok(new ProductForUserPage(result.total(), result.page(), result.size(), result.items()));
    }

    // ───── Vues ─────

    /** L'équipe voit les articles sans profil : aucune taille, tous genres. */
    private StyleProfile noProfile() {
        return StyleProfile.empty(currentUser.require().id());
    }

    private InspirationForStaff forStaff(InspirationService.Details details, StyleProfile noProfile) {
        Inspiration i = details.inspiration();
        return new InspirationForStaff()
                .id(i.id())
                .title(i.text().title())
                .excerpt(i.text().excerpt())
                .body(i.text().body())
                .imageUrl(i.imageUpdatedAt() == null ? null : imageUrl("/api/v1/editorial/inspirations/", i))
                .status(InspirationStatus.fromValue(i.status().name()))
                .updatedAt(utc(i.updatedAt()))
                .publishedAt(i.publishedAt() == null ? null : utc(i.publishedAt()))
                .products(products(details.products(), noProfile));
    }

    private List<ProductForUser> products(List<Product> products, StyleProfile profile) {
        return products.stream().map(p -> views.toContract(p, profile)).toList();
    }

    private static InspirationText text(InspirationInput input) {
        return new InspirationText(input.getTitle(), input.getExcerpt(), input.getBody(), input.getProductIds());
    }

    /** Chemin relatif à l'API, versionné par la date de l'image : il change à chaque nouvelle image. */
    private static String imageUrl(String base, Inspiration i) {
        return URI.create(base + i.id() + "/image?v=" + i.imageUpdatedAt().toEpochMilli()).toString();
    }

    private static OffsetDateTime utc(Instant instant) {
        return OffsetDateTime.ofInstant(instant, ZoneOffset.UTC);
    }
}
