# ADR 0024 — Commandes et paiement fictif

- **Statut** : acceptée
- **Date** : 2026-12-19

## Contexte

Les commandes étaient simulées dans le client (statut qui avançait avec le temps) et dans le back office (suivi par enseigne, échéance de 48 h). Le product owner a choisi un paiement fictif (2026-12-18) : aucun prestataire de paiement pour l'instant. Une commande Skim donne une commande chez chaque enseigne du panier, qu'un administrateur passe lui-même puis suit.

## Décision

**Module `commerce`** (avec le panier, ADR 0023). Tables `customer_order`, `retailer_order`, `order_line` (migration V11), séquence `customer_order_number`.

**Paiement fictif.** `POST /orders` (adresse dans le corps) fige le panier tel que le calcule l'ADR 0023, puis le vide, dans la même transaction et sous le verrou du panier.
- Le panier ne doit pas être vide (`409 CART_EMPTY`).
- Chaque taille doit être encore disponible (`409 SIZE_UNAVAILABLE` ; le panier est conservé).
- Aucun moyen de paiement n'est enregistré. Le libellé de carte affiché reste propre au front tant que le paiement est fictif.

**Commande figée.** Chaque ligne garde la marque, le nom, l'image et le prix payés : la commande ne change pas quand l'article change dans le catalogue. L'enseigne garde son mode de livraison, son point de retrait (identifiant, nom, adresse), ses frais et son sous-total. Le numéro `SK-AAMMJJ-NNNNN` vient de la séquence.

**Suivi par enseigne.** Chaque enseigne passe par `TO_PLACE`, `PLACED`, `SHIPPED` puis `DELIVERED`.
- Un administrateur la fait avancer d'une étape à la fois : `PUT /admin/orders/{id}/retailers/{retailer}/placement` (numéro de commande chez l'enseigne), puis `/shipment`, puis `/delivery`.
- Toute autre transition donne `409 INVALID_TRANSITION`. La mise à jour est conditionnée à l'étape de départ : deux clics simultanés n'avancent que d'une étape.
- Des contraintes de la base garantissent la cohérence des dates de chaque étape.
- Le prénom de l'administrateur qui commande est figé, comme celui du curateur d'un drop.

**Vues.**
- Abonné : `GET /orders`, `GET /orders/{id}`, les siennes seulement (`404` sinon). Son statut est celui de l'enseigne la moins avancée : `PAID` (reste à commander), `PLACED_WITH_RETAILERS`, `SHIPPED`, `DELIVERED`.
- Administrateur : `GET /admin/orders`, `GET /admin/orders/{id}`. Les routes `/api/v1/admin/**` sont déjà réservées aux administrateurs (module `team`).
  - L'échéance est de 48 h après le paiement. `deadlineState` vaut `SOON` à moins de 12 h, `OVERDUE` une fois dépassée, et `null` quand tout est commandé.
  - L'abonné y est désigné par son identifiant, son prénom et son forfait, **sans e-mail**. `identity :: admin` reste réservé au module `team` : l'e-mail se consulte dans la fiche d'administration de l'abonné.

## Conséquences

- Le client ne simule plus l'avancement des commandes : il suit les actions de l'équipe.
- Les retours (étape suivante) s'appuieront sur les lignes de commande et sur l'étape `DELIVERED`.
- Les données de démonstration reprennent les commandes du back office. Les tarifs et les points de retrait y sont recopiés depuis `ShippingOffer` : ils sont à garder alignés.

## Alternatives écartées

- **Lire l'adresse enregistrée dans le profil** : ajouterait une lecture du module `profile` pour une donnée que le front envoie déjà. L'adresse de la commande est de toute façon une copie.
- **Une route unique « étape suivante »** : un double clic ferait passer de `PLACED` à `DELIVERED`. Les routes explicites refusent la seconde action.
- **E-mail de l'abonné dans la commande** : imposerait `identity :: admin` au module `commerce`, contraire à l'ADR 0010.
