# ADR 0006 — Sessions, cookies, CSRF, CORS et domaines

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Session**
- Spring Session JDBC : sessions stockées dans PostgreSQL (tables créées par une migration Flyway, et non par l'initialiseur de Spring Session).
- Cookie `SKIM_SESSION` : `HttpOnly`, `Secure` (sauf en profil `dev` sur `http://localhost`), `SameSite=Lax`, `Path=/`, domaine `SKIM_COOKIE_DOMAIN` (par exemple `.skim.app`).
- Expiration après 14 jours d'inactivité (`SKIM_SESSION_IDLE_TIMEOUT`, par défaut `P14D`).
- L'identifiant de session est régénéré à la connexion, ce qui protège contre la fixation de session.
- Les sessions sont indexées par utilisateur : une réinitialisation du mot de passe peut les invalider toutes.

**CSRF**
- Protection active, configurée pour une SPA : jeton dans le cookie `XSRF-TOKEN` (non `HttpOnly`, même domaine), renvoyé dans l'en-tête `X-XSRF-TOKEN` sur toute méthode autre que `GET`, `HEAD` et `OPTIONS`.
- `GET /api/v1/auth/csrf` garantit la présence du cookie avant la première écriture.
- Un refus renvoie `403 CSRF_INVALID` au format Problem Details.
- La connexion, l'inscription et la réinitialisation exigent aussi le jeton, pour empêcher un site tiers de connecter la victime à un compte de l'attaquant (*login CSRF*).

**CORS**
- Origines explicites lues dans `SKIM_ALLOWED_ORIGINS` (liste séparée par des virgules), `allowCredentials=true`, en-têtes autorisés `Content-Type` et `X-XSRF-TOKEN`.
- Aucun joker, et le démarrage échoue si la liste contient `*`.

**Domaines**
- Les trois applications doivent être servies sous **un même domaine enregistrable** (`app.`, `admin.` et `api.` d'un domaine possédé par Skim).
- Les domaines `*.vercel.app` figurent sur la *Public Suffix List* : deux applications qui y sont hébergées sont deux sites distincts, et un cookie `SameSite=Lax` n'y serait pas envoyé lors des appels du front à l'API. Un domaine personnalisé est donc **obligatoire** en recette et en production.

**Application mobile (prévue, non implémentée)**
- Un résolveur combiné lira l'identifiant dans le cookie, puis dans l'en-tête `X-Auth-Token`.
- Les requêtes authentifiées par en-tête seront exemptées de CSRF, puisqu'un site tiers ne peut pas forger cet en-tête.
- Ce point fera l'objet d'un ADR au moment de l'implémentation.

**En-têtes de réponse**
- HSTS (hors `dev`), `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, `Referrer-Policy: no-referrer`, `Content-Security-Policy: default-src 'none'; frame-ancestors 'none'`.
- Seul `/actuator/health` est exposé, sans détail hors du profil `dev`.

## Alternatives écartées

- **Jetons JWT dans le stockage local** : un jeton lisible par JavaScript serait volé par toute faille XSS, et on ne pourrait pas le révoquer.
- **`SameSite=Strict`** : le retour d'un lien envoyé par e-mail arriverait sans session, sans gain réel puisque le jeton CSRF est déjà exigé.
