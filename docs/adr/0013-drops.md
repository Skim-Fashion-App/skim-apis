# ADR 0013 — Drops : cycle de vie, immutabilité et retraits

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Cycle de vie**
- `DRAFT`, puis `PUBLISHED`, sans retour arrière. Au plus 20 articles, ordonnés (`position` de 1 à n), chacun présent une seule fois.
- **Un seul brouillon ouvert par abonné**, garanti par un index unique partiel (`WHERE status = 'DRAFT'`).
- **Drop en cours** : le dernier publié (`published_at` le plus récent).
- **Cadence** : plusieurs publications dans une même semaine sont autorisées. La cadence hebdomadaire est un objectif de service, pas une règle technique ; l'imposer empêcherait de corriger un drop raté. L'état de la semaine (`TODO`, `DRAFT`, `PUBLISHED`) reste calculé pour le back office.
- `weekOf` (le lundi en Europe/Paris) et `curatorName` (le prénom du curateur attitré, même si un administrateur publie) sont **figés à la publication**. L'auteur réel de la publication est conservé dans `published_by`.

**Immutabilité**
- Un drop publié n'est jamais modifié : ni l'introduction, ni la sélection, ni l'ordre, ni les explications.
- Le service le refuse, et un trigger PostgreSQL refuse en plus tout `UPDATE` ou `DELETE` sur un drop publié et sur ses articles (défense en profondeur).
- Les données de l'article (prix, disponibilité, image) sont lues **en direct** dans le catalogue, et non figées. La disponibilité doit être actuelle pour commander, et le catalogue de démonstration ne change pas. Quand la collecte fera évoluer les prix, un instantané du prix et du nom à la publication sera ajouté (`drop_item.price_at_publication`), pour que l'historique montre ce que l'abonné a reçu ; à décider dans un ADR à ce moment-là.

**Retraits**
- Ils sont stockés dans une table séparée, `drop_item_removal` (`drop_item_id`, `removed_at`) : un retrait est un signal de goût, pas une modification du drop.
- Ils ne sont possibles que sur le drop en cours ; sinon, `409 DROP_LOCKED`.
- `PUT …/removal` retire l'article et `DELETE …/removal` annule le retrait. Les deux sont idempotents. L'annulation, présente dans le client, est **conservée** : sans elle, un geste malencontreux fausserait durablement le signal de goût.
- Un article retiré reste visible avec le statut `REMOVED`, côté abonné comme côté curateur.

**Accès de l'abonné**
- Compte gratuit : `403 PREMIUM_REQUIRED` sur toutes les routes `/drops/**`.
- Compte Premium sans drop publié : `404 NO_PUBLISHED_DROP` sur `/drops/current`.
- L'historique (`GET /drops`) exclut le drop en cours, comme dans le client.

**Aperçu de l'accueil**
- Le `DropPreview` du client, accessible aux comptes gratuits, est **supprimé**. Un compte gratuit n'a aucun drop, l'aperçu ne pourrait donc rien montrer de réel ; l'accueil gratuit affichera une carte statique d'invitation à passer Premium.

## Alternatives écartées

- **Copier le drop pour enregistrer un retrait** : on obtiendrait plusieurs versions d'un même drop, et un historique ambigu.
