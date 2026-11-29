# ADR 0003 — Conventions de l'API

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

| Sujet | Convention |
| --- | --- |
| Préfixe | `/api/v1` |
| Identifiants | UUID. Les identifiants des démos (`a01`, `usr_demo`, `drop-w0`) disparaissent ; un article conserve sa référence chez l'enseigne dans une colonne interne. |
| Montants | Centimes d'euro, entiers (`int32` : jusqu'à 21 millions d'euros). |
| Dates | ISO 8601 en UTC (`date-time`). Une semaine (`weekOf`) est une `date` : le lundi de la semaine, calculé dans le fuseau `Europe/Paris`. |
| Énumérations | MAJUSCULES, sauf `Language` (`fr`, `en`), qui suit les codes ISO 639-1. |
| Pagination | Par page sur toutes les listes de ressources : `page` (à partir de 0) et `size` (24 par défaut, 100 au plus) ; réponse `{ items, total, page, size }`, la forme du `Page<T>` des fronts. |
| Exception à la pagination | Les listes de référence courtes et bornées (catégories visibles, tenues du quiz, marques suggérées) sont des tableaux simples. |
| Erreurs | Problem Details (RFC 9457, `application/problem+json`) étendu d'un `code` stable (énumération `ErrorCode`), de `fieldErrors` pour la validation et d'`issues` pour un refus de publication. Les codes des démos sont conservés quand ils existent. |
| Ressource inaccessible | `404 NOT_FOUND`, qu'elle existe ou non. `403` est réservé au rôle insuffisant (`FORBIDDEN`), au jeton CSRF (`CSRF_INVALID`) et au compte gratuit (`PREMIUM_REQUIRED`, demandé explicitement par le cahier des charges). |
| Remplacement ou modification | `PUT` pour remplacer une ressource ou une section entière ; aucun `PATCH`. |
| Actions | Modélisées comme sous-ressources : `…/draft/publication`, `…/items/{id}/removal`, `…/onboarding-completion`. |

## Alternatives écartées

- **Pagination par curseur** : plus robuste sur des listes très volumineuses et mouvantes, ce qui n'est le cas d'aucune liste de cette itération. Elle obligerait aussi les deux fronts à changer leur type `Page<T>`.
