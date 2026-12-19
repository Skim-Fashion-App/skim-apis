# ADR 0020 — Langue des comptes créés par Google

- **Statut** : acceptée (validée par le product owner le 2026-12-18) ; complète l'ADR 0008
- **Date** : 2026-12-18

## Contexte

Un compte créé par la connexion Google prenait la langue de la locale Google, que Google ne transmet presque jamais dans le jeton d'identité : il était donc créé en français, même quand l'abonné utilisait l'application en anglais. L'inscription par e-mail, elle, reçoit la langue choisie dans l'application (ADR 0011).

## Décision

- `GET /api/v1/auth/oauth2/authorization/google` accepte un paramètre facultatif `language` (`fr` ou `en`).
- La langue demandée est gardée dans la session le temps de l'aller-retour chez Google (`GoogleSignUpLanguage`), puis retirée. Un nouveau départ sans langue efface celle d'un départ précédent.
- Elle ne s'applique qu'au compte **créé** par la connexion. Un compte existant, lié ou rattaché par e-mail, garde sa langue.
- Ordre de priorité : langue demandée, puis locale Google, puis `fr`. Une valeur inconnue est ignorée (navigation pleine page : une erreur `400` serait une impasse pour l'utilisateur).

## Conséquences

- Le client ajoute `?language=<langue de l'interface>` au lien « Continuer avec Google ».
- Aucune donnée fournie par le client ne désigne un compte : seule la langue du compte à créer est transmise (ADR 0010).

## Alternatives écartées

- **Paramètre porté par le `state` OAuth2** : le `state` est géré par Spring Security ; l'étendre demande un résolveur et un dépôt de requêtes sur mesure, pour le même résultat que la session.
- **Langue fixée après coup par le client (`PUT /me/preferences` au retour)** : un appel de plus, oubliable par chaque front, et un compte créé dans la mauvaise langue entre-temps.
