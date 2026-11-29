# ADR 0010 — Autorisation à deux niveaux et confidentialité

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

L'application précédente faisait confiance à un e-mail envoyé par le client et exposait une route qui renvoyait tous les profils. Il s'agit de rendre ces failles impossibles par construction (OWASP API1:2023, *Broken Object Level Authorization* ; API3:2023, *Broken Object Property Level Authorization*).

## Décision

**Identité**
- L'identité est lue exclusivement dans la session, via `CurrentUserProvider`.
- Aucune interface générée ne porte de paramètre désignant l'utilisateur courant. Les routes « moi » sont sous `/me` ou implicites (`/drops`, `/catalog`).

**Niveau 1 — rôle, par route (`SecurityFilterChain`)**

| Routes | Rôles |
| --- | --- |
| `/api/v1/auth/**` (hors déconnexion), `/openapi.yaml`, `/actuator/health` | public |
| `/api/v1/me`, `/api/v1/me/preferences`, `/api/v1/auth/sign-out` | tous les rôles authentifiés |
| `/api/v1/me/profile/**`, `/api/v1/me/shipping-address`, `/api/v1/quiz/**`, `/api/v1/catalog/**`, `/api/v1/drops/**` | `USER` |
| `/api/v1/curation/**` | `CURATOR`, `ADMIN` |
| `/api/v1/admin/**` | `ADMIN` |
| tout le reste | refusé |

**Niveau 2 — données, dans les services**
- Un abonné n'accède qu'à ses ressources : chaque requête filtre par `subscriber_id = utilisateur courant`.
- En curation, toute route qui porte `{subscriberId}` commence par `CuratorScope.requireAccessible(subscriberId)` :
  - un curateur n'accède qu'aux abonnés Premium qui lui sont attribués ;
  - un administrateur accède à tous les abonnés Premium (il peut composer un drop, par exemple pendant l'absence d'un curateur) ;
  - dans tous les autres cas, la réponse est `404`.
- Un drop ou un article demandé hors du périmètre renvoie `404`, même si son identifiant existe.

**Confidentialité**
- Les DTO de curation (`SubscriberForCurator`, `SubscriberDetailForCurator`, `CuratedDrop`…) **n'ont pas de champ** `email` ni aucune donnée de livraison.
- La **ville** affichée aujourd'hui par le back office est retirée : c'est une donnée de livraison.
- La recherche des curateurs porte sur le prénom seulement.
- `ProfileQueries`, l'API interne du module `profile`, n'expose pas l'adresse : le module `curation` ne peut pas l'obtenir, même par erreur.
- Seules les routes `/admin/**` renvoient l'e-mail d'un abonné (`SubscriberForAdmin`).
- Aucune route ne renvoie de liste d'utilisateurs sans filtrage par rôle et par périmètre. La seule liste non restreinte à un périmètre est `/admin/subscribers`, réservée aux administrateurs.
- Un test parcourt chaque réponse des routes de curation et échoue si un e-mail d'abonné y apparaît, où qu'il soit.

## Alternatives écartées

- **Un DTO complet dont on vide l'e-mail** (approche actuelle du back office) : un oubli suffit à divulguer l'adresse.
- **`@PreAuthorize` avec expressions SpEL sur les données** : moins lisible et moins testable qu'un appel explicite à `CuratorScope`.
