# ADR 0026 — Tableau de bord des administrateurs

- **Statut** : acceptée
- **Date** : 2026-12-19

## Contexte

Le tableau de bord administrateur du back office était calculé par son module simulé, à partir de ses propres listes de clients, de commandes, de retours et de demandes sur occasion. Abonnés, commandes et demandes sur occasion vivent désormais dans l'API ; les retours ont été mis de côté par le product owner (2026-12-19).

## Décision

**Module `dashboard`**, sans table, dépendant de `shared`, `identity`, `commerce` et `occasions`. Il agrège ce que chaque module expose dans son paquet racine, sans lire leurs tables :
- `identity` : `AccountDirectory.subscriberStats(since)` (`SubscriberStats` : comptes par forfait, inscriptions récentes avec leur forfait actuel ; ni identifiant ni contact) ;
- `commerce` : `OrderActivity.summary(since)` (comptes, montants, commandes à passer bientôt ou en retard, avec les règles d'échéance d'`OrderService`) ;
- `occasions` : `PendingOccasions.pending()` (demandes sans réponse, toutes curatrices confondues).

`team` ne pouvait pas l'accueillir : `occasions` dépend déjà de `team` (cycle).

**Route.** `GET /api/v1/admin/dashboard`, administrateurs seulement (règle des routes `/api/v1/admin/**`).

**Règles, reprises du simulé.**
- Abonnés : total (équipe exclue), gratuits, Premium payants (testeurs exclus), testeurs.
- Commandes : total ; à passer (au moins une enseigne `TO_PLACE`) ; en retard (échéance de 48 h dépassée).
- Revenus fictifs : Premium payants × 19,99 € (prix affiché par l'app) + frais de service des 30 derniers jours. Stripe les remplacera.
- Volume (articles + livraison) et panier moyen (articles), toutes commandes confondues.
- Croissance : inscriptions des 8 dernières semaines (lundi, heure de Paris), par forfait actuel.
- Alertes, par priorité puis échéance : commande en retard, commande à passer dans moins de 12 h, demande sur occasion sans réponse (échéance : le jour de l'occasion, minuit à Paris).

## Conséquences

- Les alertes de retour (`RETURN_*`) disparaissent du tableau de bord tant que les retours restent simulés ; elles s'ajouteront à `DashboardAlertType` avec le module des retours.
- `ponytail:` montants en `int32` (contrat `Cents`) : 21 M€ de volume cumulé au plus ; passer à des agrégats bornés dans le temps ou à `int64` avant.
- `ponytail:` alertes non paginées ; à borner si les retards se comptent par centaines.

## Alternatives écartées

- **Une route par carte** (abonnés, commandes, alertes) : trois appels pour un seul écran, sans bénéfice.
- **Requête SQL unique sur toutes les tables** : plus rapide, mais un module lirait les tables des autres (ADR 0004).
