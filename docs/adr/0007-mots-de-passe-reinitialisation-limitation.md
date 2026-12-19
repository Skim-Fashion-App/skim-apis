# ADR 0007 — Mots de passe, réinitialisation, invitations et limitation des tentatives

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Hachage**
- `PasswordEncoderFactories.createDelegatingPasswordEncoder()`, donc bcrypt par défaut et préfixe `{bcrypt}` en base.
- Le préfixe permettra de passer à Argon2 plus tard sans réinitialiser les comptes.
- Longueur de 8 à 128 caractères. Aucune règle de composition imposée, conformément aux recommandations du NIST (SP 800-63B).

**Réinitialisation**
- Jeton de 32 octets aléatoires (`SecureRandom`), encodé en Base64url dans le lien. Seule son empreinte SHA-256 est stockée.
- Valable 30 minutes et à usage unique (`used_at`). Une nouvelle demande invalide les jetons précédents.
- La réponse est toujours `202`, que le compte existe ou non.
- La confirmation invalide toutes les sessions du compte et n'ouvre pas de session.
- Lien envoyé : `SKIM_CLIENT_APP_URL/auth/reset?token=…`, ou l'URL du back office pour un compte de l'équipe.
- SHA-256 suffit pour le stockage : le jeton a 256 bits d'entropie, et un hachage lent n'apporte rien contre une recherche exhaustive impossible.

**Invitations (comptes de l'équipe, ADR 0009)**
- Même mécanisme, avec une durée de 72 heures et un motif `INVITATION` distinct.

**Envoi d'e-mails**
- Interface `EmailSender` dans `shared`. En `dev` et `test`, l'implémentation écrit dans les journaux (le lien n'apparaît qu'en `dev`).
- Aucune implémentation n'est fournie en `prod` : l'application refuse de démarrer sans fournisseur configuré, plutôt que d'envoyer les e-mails dans le vide.

**Limitation des tentatives (Bucket4j ; en mémoire, puis partagée en base : ADR 0028)**

| Action | Par e-mail | Par adresse IP |
| --- | --- | --- |
| Connexion | 5 échecs / 15 min | 30 / 15 min |
| Demande de réinitialisation | 3 / heure | 10 / heure |
| Confirmation de réinitialisation | — | 10 / heure |
| Inscription | — | 10 / heure |

Un dépassement renvoie `429 TOO_MANY_ATTEMPTS` avec l'en-tête `Retry-After`. L'adresse IP est lue derrière le proxy via `server.forward-headers-strategy=framework`, en ne faisant confiance qu'au proxy configuré.

**Inscription avec un e-mail existant**
- Le code `EMAIL_ALREADY_USED` (`409`) est **conservé**.
- Il révèle l'existence d'un compte, mais le flux sans révélation (« vérifiez vos e-mails ») dégraderait l'inscription, qui est le parcours le plus sensible commercialement. La limitation par IP réduit l'énumération à grande échelle.
- La connexion et la réinitialisation, elles, ne révèlent rien.

## Conséquences

- La limitation en mémoire ne vaut que pour **une seule instance**. Le passage à plusieurs instances imposera un stockage partagé (Bucket4j propose une intégration PostgreSQL ou Redis) : à reprendre dans un nouvel ADR.

## Alternatives écartées

- **Argon2 dès maintenant** : il impose une dépendance supplémentaire (Bouncy Castle) sans gain décisif pour cette itération.
