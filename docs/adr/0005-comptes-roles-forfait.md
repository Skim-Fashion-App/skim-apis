# ADR 0005 — Compte unique, rôles et forfait

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

Les démos séparent `User` (client, avec forfait) et `Staff` (back office, avec rôle). Le cahier des charges définit trois rôles : `USER`, `CURATOR` et `ADMIN`. Le statut Premium est, pour cette itération, attribué par un administrateur.

## Décision

1. Une seule table `app_user`, portant un `role` unique (`USER`, `CURATOR` ou `ADMIN`). Un rôle ne change pas en cours de vie : un abonné ne devient pas curateur (voir ADR 0009).
2. Le forfait (`plan` : `FREE` ou `PREMIUM`) et l'indicateur `is_tester` (Premium offert, non facturé) n'ont de sens que pour `USER`. Pour l'équipe, `CurrentUser.plan` et `CurrentUser.onboardingCompleted` valent `null`.
3. Inscription : rôle `USER`, plan `FREE`. Seul un administrateur change le forfait (`PUT /admin/subscribers/{id}/subscription`). L'arrivée de Stripe remplacera cette route par des événements de paiement, sans changer le modèle.
4. **Passage de Premium à gratuit** : l'attribution au curateur est retirée et le brouillon éventuel est conservé, mais il devient inaccessible tant que l'abonné n'est pas redevenu Premium. Les drops publiés sont conservés ; l'abonné y retrouve accès s'il redevient Premium.
5. Une modification de forfait ou de rôle met à jour les droits **à la requête suivante** : les informations d'autorisation sont relues en base à chaque requête, et non figées dans la session.

## Conséquences

- La relecture en base coûte une requête par appel. C'est négligeable à ce volume, et cela évite qu'un compte rétrogradé garde ses droits jusqu'à l'expiration de sa session.
- `isTester` est réservé aux vues d'administration ; l'abonné n'en a pas besoin.

## Alternatives écartées

- **Tables séparées pour les abonnés et l'équipe** : on dupliquerait l'authentification, et un e-mail pourrait exister dans les deux tables.
- **Plusieurs rôles par compte** : aucun besoin identifié.
