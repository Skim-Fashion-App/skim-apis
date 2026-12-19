# ADR 0022 — Demandes sur occasion

- **Statut** : acceptée
- **Date** : 2026-12-18

## Contexte

Les demandes sur occasion (mariage, entretien, voyage…) étaient simulées dans le client et dans le back office. Un abonné Premium décrit l'occasion (type, date, budget, texte, jusqu'à cinq photos) ; un membre de l'équipe répond par un message et des articles. Le back office proposait déjà des réponses en plusieurs options titrées (`DECISIONS.md` du back office, § 3).

## Décision

**Module `occasions`**, dépendant de `shared`, `identity`, `profile`, `catalog` et `team` (pour `CuratorScope`). Tables `occasion_request`, `occasion_photo`, `occasion_option`, `occasion_option_product` (migration V9).

**Accès.**
- Abonné : routes `/api/v1/occasions/**`, réservées au forfait Premium (`403 PREMIUM_REQUIRED`, vérifié dans le service comme pour les drops) ; il ne voit que ses demandes (`404` sinon).
- Équipe : routes `/api/v1/curation/occasions/**`, dans le périmètre de l'ADR 0010 (curateur : ses abonnés attribués ; administrateur : tous les Premium). Hors périmètre : `404`. Aucune donnée de contact dans `OccasionForStaff`.
- Les articles de la réponse se cherchent avec la route de curation existante, `GET /curation/subscribers/{subscriberId}/catalog` : pas de recherche propre au module.

**Photos.** Envoyées une par une après la création (`POST …/photos`, corps brut), validées et servies par `StoredImage` comme les images d'inspiration (ADR 0021). Cinq au plus (`400`), seulement tant que la demande attend une réponse (`409 OCCASION_ALREADY_ANSWERED`) ; la ligne de la demande est verrouillée pendant l'ajout pour compter les photos sans course. Une photo ne change jamais : son URL n'a pas besoin de version.

**Réponse.** Écrite une seule fois (`409 OCCASION_ALREADY_ANSWERED` ensuite, y compris pour deux réponses simultanées : la mise à jour est conditionnée à l'absence de réponse). Elle compte des options (5 au plus, titre facultatif, 1 à 12 articles), chaque article devant être visible pour l'abonné. Le prénom de l'auteur est figé à la réponse, comme pour un drop. L'abonné reçoit aussi les options : la concaténation prévue par le back office n'est plus nécessaire, le client aplatit lui-même tant que son écran ne montre pas les titres.

**Règles de saisie.** Description de 10 à 1 000 caractères après suppression des espaces, budget de 1 centime à 10 000 €, date au plus tôt la veille en UTC (l'abonné peut être en avance sur UTC).

## Conséquences

- Les modules `team` et `occasions` restent sans cycle : `occasions` dépend de `team`, jamais l'inverse.
- `ponytail:` aucune limite au nombre de demandes d'un abonné : avec cinq photos de 2 Mio, la base grossit sans plafond. À borner (demandes en attente par abonné) si l'usage le justifie.
- Le nom du curateur attribué (`curatorName` de `OccasionForStaff`) est lu par abonné de la page : une requête par ligne, acceptable pour des pages de 20.

## Alternatives écartées

- **Photos dans la requête de création (multipart)** : création atomique, mais un second format de corps dans le contrat et des générateurs moins à l'aise ; l'envoi un par un réutilise le chemin des inspirations.
- **Concaténer les options pour l'abonné** : perd les titres choisis par le curateur et imposerait un second contrat le jour où le client les affiche.
