package app.skim.api.drops.web;

import app.skim.api.drops.internal.SubscriberDrops;
import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.shared.PageResult;
import app.skim.contract.api.DropsApi;
import app.skim.contract.model.Drop;
import app.skim.contract.model.DropSummary;
import app.skim.contract.model.DropSummaryPage;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Drops de l'abonné connecté (tag {@code Drops}). */
@RestController
class DropsController implements DropsApi {

    private final SubscriberDrops drops;
    private final CurrentUserProvider currentUser;

    DropsController(SubscriberDrops drops, CurrentUserProvider currentUser) {
        this.drops = drops;
        this.currentUser = currentUser;
    }

    @Override
    public ResponseEntity<Drop> getCurrentDrop() {
        return ResponseEntity.ok(drops.current(currentUser.require()));
    }

    @Override
    public ResponseEntity<DropSummaryPage> listPastDrops(Integer page, Integer size) {
        PageResult<DropSummary> result = drops.history(currentUser.require(), page, size);
        return ResponseEntity.ok(new DropSummaryPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<Drop> getDrop(UUID dropId) {
        return ResponseEntity.ok(drops.drop(currentUser.require(), dropId));
    }

    @Override
    public ResponseEntity<Drop> removeDropItem(UUID dropId, UUID itemId) {
        return ResponseEntity.ok(drops.remove(currentUser.require(), dropId, itemId));
    }

    @Override
    public ResponseEntity<Drop> restoreDropItem(UUID dropId, UUID itemId) {
        return ResponseEntity.ok(drops.restore(currentUser.require(), dropId, itemId));
    }
}
