/**
 * Composition des drops : périmètre, conflits, publication (ADR 0014). Aucun module ne dépend de celui-ci.
 */
@ApplicationModule(displayName = "Curation", allowedDependencies = {"shared", "identity", "profile", "catalog", "drops", "team"})
package app.skim.api.curation;

import org.springframework.modulith.ApplicationModule;
