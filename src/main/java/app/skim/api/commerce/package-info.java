/**
 * Panier des abonnés, livraison par enseigne et frais de service (ADR 0023) ; commandes à paiement fictif (ADR 0024).
 */
@ApplicationModule(displayName = "Commerce", allowedDependencies = {"shared", "identity", "profile", "catalog"})
package app.skim.api.commerce;

import org.springframework.modulith.ApplicationModule;
