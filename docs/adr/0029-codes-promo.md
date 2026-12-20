# ADR 0029 — Codes promo

- **Statut** : acceptée ; complète les ADR 0005, 0010, 0014, 0019 et 0020
- **Date** : 2026-12-20
- **Issue** : [#14](https://github.com/Skim-Fashion-App/skim-apis/issues/14)

## Contexte

Les administrateurs veulent offrir, par un code, le Premium ou certaines de ses fonctionnalités pendant une durée donnée. L'abonné saisit le code à l'inscription (e-mail ou Google) ou depuis les paramètres. Jusqu'ici, le seul droit était le forfait (`plan`), attribué par un administrateur (ADR 0005).

## Décision

**Règles fonctionnelles** (validées par le product owner le 2026-12-20)
- Un code offre soit le **Premium**, soit une ou plusieurs **fonctionnalités** : drops hebdomadaires (`DROPS`), demandes sur occasion (`OCCASIONS`), quota d'essayage du Premium (`TRY_ON`), frais de service offerts (`NO_SERVICE_FEE`), pendant 1 à 24 mois.
- Limites facultatives : date d'expiration du code, nombre maximal de comptes, code réservé à l'inscription. Un administrateur désactive ou réactive un code ; les avantages déjà accordés restent.
- Un compte n'utilise un même code qu'une fois.
- **Prolongation** : si l'avantage vient déjà d'un code, la durée s'ajoute à sa fin en cours (le Premium offert couvre aussi les fonctionnalités). Un Premium attribué par un administrateur, sans fin, refuse tout code (`409 ALREADY_PREMIUM`).
- À la fin de la période, retour automatique au gratuit, **sans e-mail** ; l'application affiche la date de fin.

**Droits par fonctionnalité (`Feature`, module `identity`).**
- Un Premium a toutes les fonctionnalités ; un compte gratuit, celles offertes par un code ; l'équipe, aucune. `SessionUser.has(feature)` remplace `isPremium()` dans les contrôles d'accès de `drops`, `occasions`, `tryon` et `commerce`. `isPremium()` reste pour le forfait lui-même (demande de Premium).
- Le Premium offert est un vrai Premium (`plan = PREMIUM`) avec une fin, `premium_ends_at` (migration V14). Il n'est pas testeur, et n'est pas compté parmi les Premium payants du tableau de bord (ADR 0026). Un changement de forfait par un administrateur efface cette fin.
- Les fonctionnalités offertes sont dans `feature_grant` (une ligne par compte et fonctionnalité, avec sa fin), lue avec le compte (`@ElementCollection`), donc relue à chaque requête comme le reste des droits (ADR 0005).
- `CurrentUser` expose `features` (fonctionnalités accessibles), `premiumEndsAt` et `featureGrants` ; `SubscriberForAdmin`, `premiumEndsAt`.

**Périmètre de l'équipe (complète l'ADR 0010).** `CuratorScope` prend la fonctionnalité concernée : la curation des drops ne voit que les abonnés qui ont `DROPS`, les occasions de l'équipe que ceux qui ont `OCCASIONS`. Un abonné qui a l'une des deux (`Feature.CURATED`) peut recevoir un curateur et apparaît dans le filtre « non attribués » ; l'état du drop de la semaine (`weekDrop`, ADR 0018) suit `DROPS`. Le curateur est retiré quand l'abonné n'a plus ni l'une ni l'autre, que ce soit par un administrateur (passage au gratuit) ou par expiration.

**Codes (module `team`).** Le module porte déjà le changement de forfait, la demande de Premium et les attributions : la fin d'un avantage y retire le curateur dans la même transaction, sans nouvelle dépendance. Nouveau tag de contrat `PromoCodes` (contrôleur distinct dans `team.web`), tables `promo_code` et `promo_redemption` (V15).

| Route | Rôle | Rôle de la route |
| --- | --- | --- |
| `GET /admin/promo-codes` | `ADMIN` | Codes, du plus récent au plus ancien, paginés. |
| `POST /admin/promo-codes` | `ADMIN` | Crée un code, actif. Code unique sans tenir compte de la casse (stocké en majuscules) : `409 PROMO_CODE_ALREADY_EXISTS`. |
| `PUT /admin/promo-codes/{id}/status` | `ADMIN` | Désactive ou réactive (idempotent). |
| `POST /me/promo-code-redemptions` | `USER` | Applique un code ; renvoie `CurrentUser` à jour. |

- Utilisation, dans une transaction : code inconnu → `400 PROMO_CODE_INVALID` ; réservé à l'inscription → `400 PROMO_CODE_SIGN_UP_ONLY` ; déjà utilisé par ce compte → `409 PROMO_CODE_ALREADY_USED` (clé primaire de `promo_redemption`) ; puis une seule mise à jour vérifie qu'il est actif, non expiré et non épuisé, et compte l'utilisation (deux utilisations simultanées ne dépassent pas la limite) → sinon `400 PROMO_CODE_INVALID`. Désactivé, expiré ou épuisé ne sont pas distingués.
- **Recherche de codes au hasard** : seuls les `PROMO_CODE_INVALID` sont comptés (`AttemptLimiter`, ADR 0028) : 10 par heure et par compte, 30 par heure et par adresse IP, puis `429 TOO_MANY_ATTEMPTS`. À l'inscription, la limite d'inscriptions par IP (ADR 0007) s'applique déjà.

**À l'inscription (complète l'ADR 0020).** `SignUpRequest.promoCode` et le paramètre `promoCode` du départ Google (gardé en session avec la langue, `GoogleSignUpOptions`). `identity` publie `PromoCodeEnteredAtSignUp` dans la transaction de création du compte ; `team` l'applique par un écouteur **synchrone**. Un refus annule l'inscription : `400`/`409` pour l'e-mail, redirection `status=error&code=PROMO_CODE_INVALID` (ou autre code) pour Google. Le code n'est appliqué qu'à un compte **créé** : une connexion Google à un compte existant l'ignore. `identity` ne dépend pas de `team` : le graphe de l'ADR 0018 est inchangé.

**Expiration.** Tâche planifiée toutes les minutes (`PromoCodeService.expireOfferedBenefits`) : une mise à jour repasse au gratuit les Premium offerts échus, une suppression retire les fonctionnalités échues (`returning`), puis le curateur est retiré des abonnés qui n'ont plus ni drops ni occasions. Plusieurs instances peuvent la lancer en même temps : la seconde ne trouve plus rien. Un retrait par expiration est historisé avec `changed_by` nul (V15).

## Conséquences

- Un avantage peut durer jusqu'à une minute de plus que prévu (période de la tâche).
- Les sessions enregistrées avant ce changement n'ont pas de fonctionnalités ; elles sont relues à la requête suivante (ADR 0005), sans déconnexion.
- **Client** : champ « Code promo » à l'inscription (`promoCode` dans le corps, ou `&promoCode=` sur le lien Google) ; menu « Code promo » dans les paramètres ; contrôle d'accès par `features` au lieu de `plan` ; affichage de `premiumEndsAt` et `featureGrants` ; traduction des nouveaux codes d'erreur.
- **Back office** : écran de gestion des codes (liste, création, désactivation) ; affichage de `premiumEndsAt` dans la liste et la fiche des abonnés.
- La liste des comptes qui ont utilisé un code n'est pas exposée (seul `redemptionCount` l'est) : à ajouter si l'administration en a besoin, `promo_redemption` la contient déjà.

## Alternatives écartées

- **Premium offert comme testeur (`is_tester`)** : on ne distinguerait plus un bêta-testeur d'une promotion, et il faudrait quand même une fin.
- **Fonctionnalités calculées à la lecture (`ends_at > now()`) sans tâche planifiée** : le forfait et le curateur, eux, doivent changer en base ; deux règles d'expiration au lieu d'une.
- **Inscription puis appel de `/me/promo-code-redemptions` par le client** : un code refusé laisserait un compte créé sans l'avantage attendu, et un code réservé à l'inscription n'aurait pas de définition nette.
- **Nouveau module `promotions`** : il lui faudrait une API publique de `team` (forfait, curateur) pour le même résultat.
- **Périmètre de curation commun aux drops et aux occasions** : un abonné aux seules occasions apparaîtrait « à faire » dans la curation des drops.
