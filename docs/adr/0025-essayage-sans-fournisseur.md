# ADR 0025 — Essayage sans fournisseur

- **Statut** : acceptée
- **Date** : 2026-12-19

## Contexte

L'essayage virtuel était simulé dans le client : quota local, image de substitution servie par le client. Le product owner a décidé (2026-12-18) de le porter dans l'API **sans fournisseur** d'essayage : le quota devient réel, le rendu reste une substitution jusqu'au choix d'un fournisseur.

## Décision

**Module `tryon`**, dépendant de `shared`, `identity`, `profile` et `catalog`. Table `try_on` (migration V12) : un essai = abonné, article, date. Aucune photo n'est conservée.

**Routes.** `GET /api/v1/try-on/quota` et `POST /api/v1/try-on/products/{productId}`, pour tout abonné (rôle `USER`) ; l'équipe n'essaie pas (`403`).

**Quota, repris du simulé.** Compte gratuit : 3 essais pour toute la vie du compte (`LIFETIME`). Premium : 15 par mois civil UTC (`MONTH`), renouvelés au 1er du mois (`resetsAt`). Au-delà : `429 TRY_ON_QUOTA_EXCEEDED`. Le gratuit compte tous les essais du compte, y compris ceux faits pendant un Premium passé.

**Ordre des contrôles.** Photo (`StoredImage.fromUpload` : type, signature, 2 Mio ; `400`), article visible pour le profil (`404`), article éligible (`422 NOT_TRY_ON_ELIGIBLE`), quota (`429`). Un essai refusé n'est pas décompté.

**Photo.** Corps brut, comme les photos d'occasion. Elle est contrôlée puis oubliée : sans fournisseur, personne ne la reçoit. Les fronts la réduisent avant l'envoi.

**Résultat.** `imageUrl` est l'image de l'article. L'écran affiche déjà la mention « généré par IA » ; la substitution est assumée jusqu'au fournisseur.

**Concurrence.** Verrou consultatif de transaction par abonné (`try-on:<id>`), comme le panier : deux envois simultanés ne dépassent pas le quota.

**Article retiré du catalogue.** `product_id` passe à `null` : l'essai reste décompté.

## Conséquences

- Brancher un fournisseur : transmettre la photo dans `TryOnService.tryOn`, conserver le rendu dans les tables du module (ADR 0021) et le servir sous `/api/v1/try-on/…/image`. Le contrat ne change pas (`imageUrl` reste une chaîne) ; le délai de génération et le consentement au transfert de la photo seront à décider à ce moment-là.
- Le décompte suit l'essai, pas le rendu : un fournisseur en échec devra annuler l'essai dans la même transaction.

## Alternatives écartées

- **Quota dans des compteurs** (`lifetime_used`, `month_used`) : la table des essais suffit à les calculer et garde l'historique.
- **Image de substitution servie par l'API** (SVG générique) : un fichier et une route de plus pour un rendu provisoire ; l'image de l'article montre au moins le bon vêtement.
