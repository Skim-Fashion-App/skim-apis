/**
 * Administration des comptes : seules lectures qui contiennent l'adresse e-mail des abonnés. Interface nommée
 * réservée au module team (ADR 0010) ; un autre module qui l'utiliserait ferait échouer le test d'architecture.
 */
@NamedInterface("admin")
package app.skim.api.identity.admin;

import org.springframework.modulith.NamedInterface;
