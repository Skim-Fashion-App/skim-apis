package app.skim.api.identity;

import java.util.UUID;

/** Modifications d'un compte demandées par d'autres modules (profil, équipe). */
public interface AccountCommands {

    void markOnboardingCompleted(UUID accountId);

    void changeLanguage(UUID accountId, Language language);
}
