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

## Compléments découverts à l'implémentation (2026-11-30)

| Front | Changement |
| --- | --- |
| Les deux | Le premier `GET` (par exemple `GET /api/v1/me`, qui répond 401 sans session) dépose déjà le cookie `XSRF-TOKEN`. |
| Les deux | Les énumérations nullables ont leur propre type (`NullablePlan`, `NullableShoppingBehavior`, `NullableFrustration`) ; les sections du profil sont typées `… \| null`, y compris dans les corps des `PUT` (envoyer un objet, jamais `null`). |
| Les deux | Un champ facultatif sans valeur est **absent** de la réponse (par exemple une catégorie sans budget), alors qu'un champ obligatoire et nullable vaut `null`. |
| Back office | Page `/auth/reset?token=…` : le lien d'invitation d'un nouveau membre de l'équipe et le lien de réinitialisation d'un membre de l'équipe y mènent. |
| Back office | L'état de la semaine d'un abonné est `DRAFT` dès qu'un brouillon est ouvert, même après une publication dans la semaine. |
| Client | Une fiche article non visible pour le profil (article homme pour un profil femme…) renvoie 404. |

## Demande de Premium (2026-12-04, ADR 0019)

| Front | Changement |
| --- | --- |
| Client | Le paywall n'attribue plus le Premium : il envoie une demande (`PUT /me/premium-request`, idempotent), puis affiche son état (`GET /me/premium-request`, `204` sans demande) : « demande envoyée » (`PENDING`), « refusée » (`REFUSED`, nouvel envoi possible). Un compte devenu Premium voit `GRANTED`, et `GET /me` renvoie `plan: PREMIUM`. Nouvelles clés d'erreur : `ALREADY_PREMIUM`, `PREMIUM_REQUEST_CLOSED`. |
| Back office | Nouvelle liste des **demandes en attente** pour les administrateurs (`GET /admin/premium-requests`, paginée, de la plus ancienne à la plus récente) : prénom, e-mail, date de la demande, lien vers la fiche de l'abonné (`subscriberId`). |
| Back office | Deux actions par demande : **accepter** = passer le compte en Premium par la route existante `PUT /admin/subscribers/{id}/subscription` (la demande est close automatiquement) ; **refuser** = `PUT /admin/premium-requests/{requestId}/refusal`. Après l'une ou l'autre, recharger la liste. `409 PREMIUM_REQUEST_CLOSED` : la demande a déjà été acceptée (liste périmée). |
| Back office | Suggestion d'affichage : un compteur de demandes en attente (`total` de la liste) dans la navigation des administrateurs. |

## Langue des comptes Google (2026-12-18, ADR 0020)

| Front | Changement |
| --- | --- |
| Client | Le lien « Continuer avec Google » porte la langue de l'interface : `/api/v1/auth/oauth2/authorization/google?language=fr\|en`. Elle ne s'applique qu'à un compte créé par cette connexion. |

## Inspirations (2026-12-18, ADR 0021)

| Front | Changement |
| --- | --- |
| Les deux | `imageUrl` est un chemin relatif à l'API (`/api/v1/…/image?v=…`) : le résoudre contre l'URL de l'API (`new URL(imageUrl, API_URL)`). Les images demandent la session (cookie). |
| Client | Liste paginée `GET /inspirations` (sans articles) ; détail `GET /inspirations/{id}`, articles déjà filtrés sur le profil. Tout abonné connecté, gratuit ou Premium. |
| Back office | `GET/POST /editorial/inspirations`, `GET/PUT /editorial/inspirations/{id}` (texte et articles), `PUT …/image` (corps brut JPEG, PNG ou WebP, 2 Mio), `PUT`/`DELETE …/publication`. Une inspiration se crée en brouillon et ne se publie qu'avec une image (`409 INSPIRATION_IMAGE_MISSING`). Un visuel de substitution est converti en JPEG par le navigateur, puis envoyé comme une image. Recherche de tout le catalogue : `GET /editorial/products?q&category`. |
