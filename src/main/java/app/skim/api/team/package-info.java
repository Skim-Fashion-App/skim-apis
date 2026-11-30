/**
 * Attribution des abonnés aux curateurs, forfait attribué par un administrateur, comptes de l'équipe (ADR 0009, 0010).
 */
@ApplicationModule(displayName = "Team", allowedDependencies = {"shared", "identity", "identity :: admin", "drops"})
package app.skim.api.team;

import org.springframework.modulith.ApplicationModule;
