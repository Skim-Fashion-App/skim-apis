/**
 * Brouillons, drops publiés et retraits ; vue de l'abonné (ADR 0013).
 */
@ApplicationModule(displayName = "Drops", allowedDependencies = {"shared", "identity", "profile", "catalog"})
package app.skim.api.drops;

import org.springframework.modulith.ApplicationModule;
