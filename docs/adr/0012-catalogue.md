# ADR 0012 — Catalogue : disponibilité, filtrage, recherche et images

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Modèle**
- `product` : enseigne, référence chez l'enseigne (unique par enseigne), marque, nom, catégorie, genre, prix en centimes, image, lien chez l'enseigne, éligibilité à l'essayage, date de publication.
- `product_variant` : taille, position, `availability` (`AVAILABLE`, `UNAVAILABLE` ou `UNKNOWN`), `checked_at`.
- `product_garment_type` : types de pièce, à partir de la table de correspondance du back office (forme du visuel, complétée à la main pour z05, z16 et z14).

**Disponibilité dans les tailles du profil**
- Hauts et robes suivent les tailles de hauts ; bas et jupes, les tailles de bas ; chaussures, les pointures ; accessoires, `TU`.
- `availableInProfileSizes` vaut vrai si au moins une taille du profil est `AVAILABLE`.
- Une taille sans déclinaison correspondante est traitée comme `UNAVAILABLE`.

**Visibilité selon le genre du profil**
- Profil femme : articles `WOMEN` et `UNISEX`. Profil homme : `MEN` et `UNISEX`, sans les catégories Robes et Jupes. Genre non précisé ou profil vide : tout le catalogue.

**Filtrage par taille (contradiction entre le cahier des charges et le client)**
- Le cahier des charges demande une liste « filtrée sur les tailles du profil » ; le client affiche aujourd'hui les articles hors tailles en dernier, grisés.
- Le paramètre `sizeFilter` prend la valeur `ONLY_PROFILE_SIZES` par défaut, conformément au cahier des charges, ou `PROFILE_SIZES_FIRST` pour conserver le comportement actuel du client.
- Un profil sans tailles ne filtre rien.

**Recherche**
- `q` découpé en mots ; chacun doit apparaître dans le nom, la marque ou l'enseigne, sans tenir compte de la casse ni des accents (extension PostgreSQL `unaccent`, colonne de recherche calculée).
- Une recherche plein texte avec `pg_trgm` viendra quand le catalogue collecté grossira.
- Tri `RELEVANCE` : articles disponibles dans les tailles, puis les plus récents. Tri `NEWEST` : les plus récents ; il remplace le `getLatest()` du client.

**Favoris**
- `favorite` et `favoritesOnly` sont supprimés : la wishlist est hors périmètre, et un champ toujours faux serait trompeur.

**Accès**
- `/catalog/**` est réservé au rôle `USER`, car le catalogue n'a de sens qu'au travers d'un profil.
- L'équipe consulte le catalogue par `/curation/subscribers/{id}/catalog`, avec le profil de l'abonné. Un catalogue brut pour l'équipe viendra avec les inspirations.

**Images**
- `imageUrl` est une URL relative (`/mock/products/a01.svg`), résolue par chaque front sur sa propre origine : les visuels de substitution sont déjà servis par les deux fronts.
- Avec la collecte, ce seront des URL absolues vers un stockage d'images. Le format `uri-reference` du contrat accepte les deux.

## Conséquences

- La collecte future alimentera `product_variant.availability` et `checked_at` sans changer le contrat.
