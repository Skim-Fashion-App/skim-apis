package app.skim.api.curation.web;

import app.skim.api.catalog.ProductSearch;
import app.skim.api.catalog.Retailer;
import app.skim.api.curation.internal.CurationService;
import app.skim.api.drops.DraftItem;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.shared.PageResult;
import app.skim.contract.api.CurationApi;
import app.skim.contract.model.CatalogItemForSubscriber;
import app.skim.contract.model.CatalogItemForSubscriberPage;
import app.skim.contract.model.Category;
import app.skim.contract.model.CuratedDrop;
import app.skim.contract.model.CuratedDropSummary;
import app.skim.contract.model.CuratedDropSummaryPage;
import app.skim.contract.model.PublishDraftRequest;
import app.skim.contract.model.SaveDraftRequest;
import app.skim.contract.model.SubscriberDetailForCurator;
import app.skim.contract.model.SubscriberForCurator;
import app.skim.contract.model.SubscriberForCuratorPage;
import app.skim.contract.model.WeekDropState;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Curation (tag {@code Curation}) : l'appelant est toujours celui de la session, son périmètre est vérifié. */
@RestController
class CurationController implements CurationApi {

    private final CurationService curation;
    private final CurrentUserProvider currentUser;

    CurationController(CurationService curation, CurrentUserProvider currentUser) {
        this.curation = curation;
        this.currentUser = currentUser;
    }

    @Override
    public ResponseEntity<SubscriberForCuratorPage> listCuratedSubscribers(String q, WeekDropState weekState, Integer page, Integer size) {
        PageResult<SubscriberForCurator> result = curation.subscribers(currentUser.require(), q, weekState, page, size);
        return ResponseEntity.ok(new SubscriberForCuratorPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<SubscriberDetailForCurator> getCuratedSubscriber(UUID subscriberId) {
        return ResponseEntity.ok(curation.subscriber(currentUser.require(), subscriberId));
    }

    @Override
    public ResponseEntity<CatalogItemForSubscriberPage> searchCatalogForSubscriber(
            UUID subscriberId, String q, Category category, List<String> brand, app.skim.contract.model.Retailer retailer,
            Integer minPrice, Integer maxPrice, Boolean onlyProfileSizes, Integer page, Integer size) {
        ProductSearch search = new ProductSearch(q,
                category == null ? null : app.skim.api.shared.Category.valueOf(category.getValue()), brand,
                retailer == null ? null : Retailer.valueOf(retailer.getValue()), minPrice, maxPrice,
                Boolean.FALSE.equals(onlyProfileSizes) ? ProductSearch.SizeFilter.PROFILE_SIZES_FIRST
                        : ProductSearch.SizeFilter.ONLY_PROFILE_SIZES,
                ProductSearch.Sort.RELEVANCE, page, size);
        PageResult<CatalogItemForSubscriber> result = curation.catalog(currentUser.require(), subscriberId, search);
        return ResponseEntity.ok(new CatalogItemForSubscriberPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<CuratedDropSummaryPage> listSubscriberDrops(UUID subscriberId, Integer page, Integer size) {
        PageResult<CuratedDropSummary> result = curation.publishedDrops(currentUser.require(), subscriberId, page, size);
        return ResponseEntity.ok(new CuratedDropSummaryPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<CuratedDrop> getSubscriberDrop(UUID subscriberId, UUID dropId) {
        return ResponseEntity.ok(curation.publishedDrop(currentUser.require(), subscriberId, dropId));
    }

    @Override
    public ResponseEntity<CuratedDrop> getDraft(UUID subscriberId) {
        return ResponseEntity.ok(curation.draft(currentUser.require(), subscriberId));
    }

    @Override
    public ResponseEntity<CuratedDrop> saveDraft(UUID subscriberId, SaveDraftRequest body) {
        List<DraftItem> items = body.getItems().stream().map(i -> new DraftItem(i.getProductId(), i.getExplanation())).toList();
        return ResponseEntity.ok(curation.saveDraft(currentUser.require(), subscriberId, body.getIntro(), items,
                body.getExpectedVersion()));
    }

    @Override
    public ResponseEntity<CuratedDrop> publishDraft(UUID subscriberId, PublishDraftRequest body) {
        return ResponseEntity.ok(curation.publish(currentUser.require(), subscriberId, body.getExpectedVersion()));
    }
}
