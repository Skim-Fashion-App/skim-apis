/**
 * Panier des abonnés, livraison par enseigne et frais de service (ADR 0023) ; les commandes viendront s'y ajouter.
 */
@ApplicationModule(displayName = "Commerce", allowedDependencies = {"shared", "identity", "profile", "catalog"})
package app.skim.api.commerce;

import org.springframework.modulith.ApplicationModule;
