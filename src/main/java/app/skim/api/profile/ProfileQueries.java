package app.skim.api.profile;

import app.skim.contract.model.Profile;
import java.util.UUID;

/** Lecture du profil de style par les autres modules (catalogue, drops, curation). */
public interface ProfileQueries {

    /** Profil de l'abonné, vide (étape 0) s'il n'a pas commencé le quiz. */
    StyleProfile styleProfile(UUID userId);

    /** Vue complète du contrat, pour l'affichage du profil au curateur (ADR 0017). Jamais l'adresse. */
    Profile contractView(UUID userId);
}
