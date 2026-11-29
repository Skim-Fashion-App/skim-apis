# ADR 0008 — Connexion avec Google (OpenID Connect côté serveur)

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Flux**
- Spring Security OAuth2 Client, flux *authorization code* avec PKCE, traité entièrement côté serveur.
- Point d'entrée : `GET /api/v1/auth/oauth2/authorization/google`, en navigation pleine page. Retour sur `/api/v1/auth/oauth2/callback/google`.
- En fin de flux, redirection vers `SKIM_CLIENT_APP_URL/auth/callback?status=success`, ou `?status=error&code=…`. L'URL de redirection est fixée par configuration et ne vient jamais d'un paramètre de la requête, ce qui empêche toute redirection ouverte.

**Rattachement d'un compte**
1. Un compte déjà lié au `sub` Google est connecté.
2. Sinon, si `email_verified` vaut `true` et qu'un compte `USER` porte cet e-mail, l'identité Google lui est rattachée.
3. Sinon, si `email_verified` vaut `true`, un compte `USER` / `FREE` est créé sans mot de passe, avec le prénom fourni par Google (`given_name`).
4. Si `email_verified` vaut `false` : refus (`GOOGLE_EMAIL_NOT_VERIFIED`).

**Comptes de l'équipe**
- Les comptes `CURATOR` et `ADMIN` ne peuvent pas se connecter par Google (`GOOGLE_NOT_ALLOWED_FOR_STAFF`).
- Leur accès aux données des abonnés justifie un seul mécanisme, maîtrisé, et la possibilité d'ajouter plus tard une double authentification.

**Configuration et tests**
- `GOOGLE_CLIENT_ID` et `GOOGLE_CLIENT_SECRET` sont lus dans l'environnement. Sans eux, la route renvoie `404` et l'application démarre quand même.
- Les tests simulent le fournisseur avec un serveur HTTP local (WireMock), sans jamais appeler Google.

## Conséquences

- L'application client doit ajouter la page `/auth/callback` (voir ADR 0016).
- Un compte créé par Google peut définir un mot de passe par le flux de réinitialisation.
