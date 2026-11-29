# ADR 0016 — Changements à prévoir dans les deux fronts

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

Les types des fronts étaient un brouillon du contrat. Les écarts volontaires sont justifiés dans les ADR 0003 à 0014 ; celui-ci les rassemble, pour le travail à faire dans chaque dépôt au moment du branchement.

## Application client (`skim-mvp`)

| Domaine | Changement |
| --- | --- |
| Session | Plus de `Session.token` : `GET /me` renvoie `CurrentUser` (`401` sans session). Appeler `GET /auth/csrf` au démarrage ; tous les appels se font avec `credentials: 'include'` et l'en-tête `X-XSRF-TOKEN`. |
| Nouvelles pages | `/auth/callback` (retour de Google) et `/auth/reset?token=…` (saisie du nouveau mot de passe). |
| Quiz | `saveStep(step, payload)` devient un appel par section. Gérer `STEP_OUT_OF_ORDER` et `ONBOARDING_INCOMPLETE`. |
| Catalogue | `inStock` devient `availability`. Suppression des favoris (cœur, filtre, raccourci du Profil). `brands[]` devient le paramètre `brand` répété. `getLatest()` devient `sort=NEWEST&size=8`. Choisir `sizeFilter` dans l'écran Explorer. |
| Drops | Identifiants UUID ; historique paginé ; `weekOf` est une date. Suppression de `getPreview()` : carte statique pour un compte gratuit. `DROP_LOCKED`, `NO_PUBLISHED_DROP` et `PREMIUM_REQUIRED` inchangés. |
| Adresse | `getLastAddress()` devient `GET /me/shipping-address` (`204` si aucune adresse). |
| Langue | Un choix explicite est enregistré par `PUT /me/preferences`, et transmis à l'inscription. |
| Erreurs | Lire `code` dans le corps Problem Details. |

## Back office (`skim-backoffice-mvp`)

| Domaine | Changement |
| --- | --- |
| Session | `StaffSession` devient `CurrentUser` (avec `role`). Refuser l'accès à un compte `USER`. |
| Abonnés | `SubscriberSummary` est scindé en `SubscriberForCurator` et `SubscriberForAdmin`. Suppression de la ville et des échéances (`dueAt`, `late`, filtre « en retard »). L'historique est obtenu par une route paginée à part ; les demandes sur occasion ne figurent plus dans la fiche. |
| Composition | Le brouillon s'obtient par `GET …/draft` (`404 NO_DRAFT`) et s'enregistre avec `expectedVersion` ; gérer `DRAFT_VERSION_CONFLICT` en proposant de recharger. Suppression de « Garder quand même », de « Vérifier les tailles » et de `purchased`. `sizeCheck` devient `sizeAvailability`. Les paramètres de conflit deviennent des champs typés. Codes de publication : `SIZE_UNAVAILABLE`, `SIZE_UNKNOWN`. |
| Équipe | `assign()` devient `PUT /admin/subscribers/{id}/curator`. Forfait : `PUT …/subscription`. Création de compte : `POST /admin/staff`. Liste des curateurs paginée, sans `late`. |

## Hébergement

Domaine personnalisé obligatoire, commun aux trois applications (ADR 0006).
