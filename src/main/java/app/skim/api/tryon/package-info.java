/** Essayage virtuel des abonnés, dans la limite de leur quota ; sans fournisseur pour l'instant (ADR 0025). */
@ApplicationModule(displayName = "TryOn", allowedDependencies = {"shared", "identity", "profile", "catalog"})
package app.skim.api.tryon;

import org.springframework.modulith.ApplicationModule;
