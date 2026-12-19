/** Tableau de bord des administrateurs : agrège les vues publiques des autres modules, sans table propre (ADR 0026). */
@ApplicationModule(displayName = "Dashboard", allowedDependencies = {"shared", "identity", "commerce", "occasions"})
package app.skim.api.dashboard;

import org.springframework.modulith.ApplicationModule;
