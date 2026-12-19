# ADR 0021 — Inspirations et stockage des images

- **Statut** : acceptée (déléguée) ; le product owner a demandé de brancher les fonctions simulées le 2026-12-18
- **Date** : 2026-12-18

## Contexte

Les inspirations (contenus éditoriaux de l'accueil) étaient simulées dans les deux fronts. Le back office les rédige, avec une image déposée ou un visuel de substitution, et une sélection d'articles ; le client les lit. Ce sont les premières données de l'API qui portent une image envoyée par un utilisateur. Les demandes sur occasion (photos d'inspiration des abonnés) suivront.

## Décision

**Module `editorial`** (dépend de `shared`, `identity`, `profile`, `catalog`). Il possède ses tables, ses routes et ses images.

**Règles** (reprises du back office simulé)
- Toute l'équipe (curateur ou administrateur) rédige, modifie, publie et dépublie une inspiration.
- Une inspiration est créée en brouillon. Elle ne peut être publiée qu'avec une image (`409 INSPIRATION_IMAGE_MISSING`).
- Titre (1 à 120 caractères), chapô (1 à 240), texte (5 000 au plus), 12 articles au plus, sans doublon, tous connus du catalogue.
- Tout abonné connecté, gratuit ou Premium, lit les inspirations **publiées**, de la plus récente à la plus ancienne. Les articles non visibles avec son profil (genre) sont retirés de sa vue, comme dans le catalogue.
- L'équipe voit tout le catalogue pour composer une inspiration (`GET /editorial/products`) : la recherche du catalogue avec un profil vide.
- Pas de suppression : une inspiration retirée est dépubliée.

**Routes** : `/api/v1/inspirations/**` (rôle `USER`) et `/api/v1/editorial/**` (`CURATOR`, `ADMIN`), tag `Editorial`.

**Images**
- Stockées en base (`bytea`), dans la table du module qui les possède. L'accès à une image suit donc les règles de sa ressource, dans le module qui les connaît : une image d'inspiration en brouillon n'est servie qu'à l'équipe.
- Envoi : `PUT …/image`, corps brut `image/jpeg`, `image/png` ou `image/webp`, 2 Mio au plus. Le type annoncé doit correspondre aux premiers octets du fichier. Les fronts réduisent déjà l'image (800 px, JPEG) avant l'envoi.
- `imageUrl` est un chemin relatif à l'API, versionné (`?v=`) : servi avec `Cache-Control: private, max-age=31536000, immutable`. Les fronts le résolvent contre l'URL de l'API.
- Les données de démonstration reprennent les visuels SVG des fronts. Ce type n'est accepté que par la base (contrainte), jamais par la route d'envoi ; il est servi avec `Content-Security-Policy: sandbox`, comme toutes les images.

## Conséquences

- Le back office envoie l'image après avoir enregistré l'inspiration ; un visuel de substitution est converti en JPEG par le navigateur, puis envoyé comme une image déposée.
- Les visuels et les textes de démonstration sont copiés dans `scripts/dev-seed/` : les fronts peuvent supprimer leurs modules simulés.
- *Plafond connu* : la base grossit avec les images (≈ 80 Kio chacune). Au-delà de quelques milliers, passer à un stockage objet (S3 ou équivalent) derrière la même route.

## Alternatives écartées

- **Stockage objet (S3, MinIO) dès maintenant** : un service de plus à déployer et à configurer, pour quelques dizaines d'images.
- **Module `media` commun** : il devrait connaître les règles d'accès de chaque ressource (brouillon, abonné attribué…), qui appartiennent à leur module.
- **Envoi en `multipart/form-data`** : inutile pour un seul fichier, et le corps brut garde le type de l'image dans l'en-tête standard.
