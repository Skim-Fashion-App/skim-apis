/**
 * Demandes sur occasion des abonnés Premium et réponses de l'équipe, dans le périmètre de la curation (ADR 0022).
 */
@ApplicationModule(displayName = "Occasions", allowedDependencies = {"shared", "identity", "profile", "catalog", "team"})
package app.skim.api.occasions;

import org.springframework.modulith.ApplicationModule;
