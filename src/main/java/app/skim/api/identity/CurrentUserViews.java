package app.skim.api.identity;

import app.skim.contract.model.CurrentUser;
import java.util.UUID;

/**
 * Vue {@code CurrentUser} du contrat, produite par le module propriétaire des comptes (ADR 0017) :
 * d'autres modules la renvoient après une action qui modifie le compte (fin du quiz, préférences).
 */
public interface CurrentUserViews {

    CurrentUser currentUser(UUID accountId);
}
