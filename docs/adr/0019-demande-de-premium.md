# ADR 0019 — Demande de Premium

- **Statut** : acceptée ; complète les ADR 0005 et 0010
- **Date** : 2026-12-04

## Contexte

Stripe est hors périmètre et seul un administrateur attribue le Premium (ADR 0005). Le bouton « Passer à Premium » de l'application client simulait jusqu'ici un passage immédiat en Premium. Il doit désormais **enregistrer une demande**, que les administrateurs traitent depuis le back office.

## Décision

**Règles fonctionnelles** (validées par le product owner)
- Une seule demande en attente par compte : un nouvel envoi renvoie la demande en attente (idempotent).
- Un compte déjà Premium ne peut pas envoyer de demande (`409 ALREADY_PREMIUM`).
- Une demande est **acceptée** quand un administrateur passe le compte en Premium par la route existante `PUT /admin/subscribers/{id}/subscription`, dans la même transaction. Elle n'a pas de route d'acceptation propre : il n'y a qu'une façon d'attribuer le Premium.
- Un administrateur peut **refuser** une demande, sans motif. Le refus est idempotent ; une demande acceptée ne peut plus être refusée (`409 PREMIUM_REQUEST_CLOSED`).
- Après un refus, l'abonné peut envoyer une nouvelle demande tout de suite. L'abonné ne peut pas annuler sa demande.

**Routes**

| Route | Rôle | Rôle de la route |
| --- | --- | --- |
| `GET /me/premium-request` | `USER` | Dernière demande (`204` si aucune). |
| `PUT /me/premium-request` | `USER` | Envoie la demande (sans corps). |
| `GET /admin/premium-requests` | `ADMIN` | Demandes en attente, de la plus ancienne à la plus récente, paginées. |
| `PUT /admin/premium-requests/{requestId}/refusal` | `ADMIN` | Refuse la demande. |

- L'abonné ne désigne jamais sa demande par un identifiant : elle est lue à partir de la session (ADR 0010). Un abonné ne peut donc voir que la sienne.
- La route de l'abonné est fermée à l'équipe (`403`), qui n'a pas de forfait.
- Deux vues distinctes : `PremiumRequest` pour l'abonné, et `PremiumRequestForAdmin`, avec le prénom et l'e-mail, pour l'administration seulement.

**Module `team`**
- Il porte déjà le changement de forfait (`TeamService.changeSubscription`) : l'acceptation de la demande s'y fait dans la même transaction, sans événement entre modules.
- Il a déjà accès à `identity :: admin`, qui fournit l'e-mail de la liste d'administration. Aucune dépendance nouvelle : le graphe de l'ADR 0018 est inchangé.
- Les routes sont rattachées au tag `Team` (même interface générée et même contrôleur). `TeamSecurity` ouvre `/api/v1/me/premium-request` au seul rôle `USER`.

**Stockage** (`V7__premium_request.sql`)
- Table `premium_request` : `status` (`PENDING`, `GRANTED`, `REFUSED`), `requested_at`, `decided_at` et `decided_by` (nuls tant que la demande est en attente, ce que garantit une contrainte `check`).
- Un index unique partiel (`WHERE status = 'PENDING'`) garantit une seule demande en attente par abonné, même avec deux envois simultanés. L'insertion se fait par `on conflict … do nothing`, puis la demande en attente est relue.
- Les demandes clôturées restent en base : elles forment l'historique des demandes de chaque compte.

## Conséquences

- L'application client envoie la demande depuis le paywall, puis affiche son état. Le back office devra afficher la liste des demandes et le bouton de refus (ADR 0016).
- Aucun e-mail n'est envoyé, ni à l'abonné ni aux administrateurs. On pourra l'ajouter quand un fournisseur d'e-mail sera branché.
- À l'arrivée de Stripe, le paiement remplacera la demande. Ces routes disparaîtront alors, par un nouvel ADR.

## Alternatives écartées

- **`POST /admin/premium-requests/{id}/acceptance`** : une seconde façon d'attribuer le Premium, avec le risque que les deux divergent (testeur, retrait du curateur…).
- **Clé par abonné (`/admin/subscribers/{id}/premium-request`)** : le refus d'une demande précise est plus sûr. Un administrateur qui agit sur une liste périmée ne refuse pas, par erreur, une nouvelle demande envoyée après un premier refus.
- **Nouveau tag `Subscription`** : une interface et un contrôleur de plus pour quatre routes d'un module qui a déjà les siens.
