# ADR 0023 — Panier

- **Statut** : acceptée
- **Date** : 2026-12-19

## Contexte

Le panier était simulé dans le client (`cartService`, `cartBuilder`, tarifs dans `seed/shipping.ts`). Les articles viennent de plusieurs enseignes ; chaque enseigne livre séparément, avec ses modes, ses tarifs et son seuil de gratuité (cahier des charges). La commande, avec paiement fictif, vient ensuite et s'appuiera sur ce panier.

## Décision

**Module `commerce`**, dépendant de `shared`, `identity`, `profile` et `catalog`. Il accueillera les commandes. Tables `cart_line` et `cart_shipping_choice` (migration V10).

**Accès.** Routes `/api/v1/cart/**`, pour tout abonné, gratuit compris (rôle `USER`). L'équipe n'a pas de panier (`403`). Chacun ne touche qu'au sien : une ligne d'autrui donne `404`.

**Règles reprises du simulé.**
- 10 lignes au plus (`409 CART_FULL`). Un même article dans une même taille n'apparaît qu'une fois (`409 ALREADY_IN_CART`). La taille doit exister et être disponible chez l'enseigne (`409 SIZE_UNAVAILABLE`). Un article invisible pour le profil donne `404`.
- Groupes par enseigne, dans l'ordre de l'énumération `Retailer`. Sans choix, la livraison standard à domicile est présélectionnée, et le premier point du mode s'il en a.
- Frais de livraison par enseigne : offerts à partir du seuil du mode, calculé sur le sous-total de l'enseigne. Frais de service de 4,99 €, offerts au Premium et nuls pour un panier vide.
- À chaque lecture, sous verrou, les lignes dont l'article n'est plus visible (profil modifié, article retiré) sont supprimées, ainsi que le choix de livraison d'une enseigne sans ligne. Retirer la dernière ligne d'une enseigne efface donc son choix.

**Modes et points de retrait : données de référence du code** (`ShippingOffer`). Les tarifs viennent du cahier des charges et ne changent qu'avec une version de l'API. Les points de retrait sont fictifs. Leurs identifiants sont des UUID dérivés d'une clé stable (`nameUUIDFromBytes`) : ils restent valides dans les paniers enregistrés. Un mode est désigné par son nom (`ShippingMode`) dans le contrat : il est unique par enseigne.

**Concurrence.** Les écritures sur un panier passent par un verrou consultatif de transaction propre à l'abonné (`pg_advisory_xact_lock`). Deux ajouts simultanés ne dépassent donc pas la limite. Le module ne lit pas la table des comptes pour se verrouiller. La contrainte d'unicité (abonné, article, taille) reste en garde-fou.

**Source.** `source` (`CATALOG`, `DROP`, `OCCASION`) est enregistrée telle que déclarée, pour la mesure. Elle n'ouvre aucun droit : l'article doit de toute façon être visible.

## Conséquences

- La lecture du panier écrit (purge) : `GET /cart` est idempotent mais transactionnel.
- Une ligne dont la taille est devenue indisponible reste dans le panier ; la commande la refusera.
- `ponytail:` une recherche d'article par ligne (10 au plus) à chaque lecture. Une lecture groupée avec filtre de visibilité vaudrait la peine si le plafond augmentait.

## Alternatives écartées

- **Table des modes et points de retrait** : administrable, mais personne ne les administre aujourd'hui. Les constantes suffisent jusqu'à un vrai transporteur.
- **Filtrer sans supprimer les lignes invisibles** : le compte des lignes (limite de 10) divergerait de ce que voit l'abonné.
- **Verrou sur la ligne du compte (`app_user … for update`)** : lirait une table du module `identity`.
