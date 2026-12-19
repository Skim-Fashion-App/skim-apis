# Skim — API

API de Skim (curation mode) : identité, profil de style, catalogue, drops, curation et équipe. Elle remplacera les backends simulés de l'application client ([`skim-mvp`](https://github.com/t0ubs0n/skim-mvp)) et du back office ([`skim-backoffice-mvp`](https://github.com/t0ubs0n/skim-backoffice-mvp)).

Avancement global (API, application client, back office) : [GitHub Project « Skim — avancement »](https://github.com/orgs/Skim-Fashion-App/projects/1).

- **Contrat** : [`openapi.yaml`](openapi.yaml), source de vérité (contrat d'abord, [ADR 0002](docs/adr/0002-contract-first.md)).
- **Décisions** : [`DECISIONS.md`](DECISIONS.md) et [`docs/adr/`](docs/adr/).
- **Conventions pour les contributeurs (et Claude Code)** : [`CLAUDE.md`](CLAUDE.md).

## Démarrer en local

Prérequis : Docker.

```bash
docker compose up --build
```

L'API écoute sur http://localhost:8080 (profil `dev`), PostgreSQL sur `localhost:5432` (base, utilisateur et mot de passe : `skim`).

- Santé : http://localhost:8080/actuator/health
- Contrat : http://localhost:8080/openapi.yaml

### Données de démonstration (profil `dev`)

Chargées automatiquement au démarrage (`src/main/resources/db/dev/afterMigrate.sql`, jamais en production). Mot de passe commun : `skim1234`.

| Compte | Rôle | Situation |
| --- | --- | --- |
| `demo@skim.app` | Abonnée Premium (Inès) | Drop en cours de 12 articles composé par Léa, 3 semaines d'historique avec des articles retirés |
| `lea@skim.app` | Curatrice | Inès, Nora (brouillon presque terminé : une explication manque), Malik, Jeanne |
| `sacha@skim.app` | Curateur | Hugo (drop publié cette semaine), Léonie (brouillon), Yanis, Ambre |
| `cedric@skim.app`, `axel@skim.app` | Administrateurs | 2 testeurs Premium non attribués (Lucas, Sarah), 36 comptes gratuits (`lina.1@exemple.fr`…) |

Les données viennent des deux fronts. Pour les régénérer après une modification de leurs données (dépôts clonés à côté de celui-ci) :

```bash
npx --yes tsx@4.21.0 scripts/dev-seed/generate.mts ../skim-mvp ../skim-backoffice-mvp
```

Pour développer sans conteneur pour l'API (Java 25 requis) :

```bash
docker compose up -d db
./mvnw spring-boot:run          # profil dev par défaut
```

## Tests

```bash
./mvnw verify      # tout : unitaires, intégration (Testcontainers, Docker requis), sécurité, architecture
./mvnw test        # unitaires seulement (sans Docker), dont le test d'architecture
```

- Les tests d'intégration (`*IT`) démarrent l'API sur un port aléatoire, avec un PostgreSQL réel (`postgres:17-alpine`).
- Chaque réponse obtenue par le client de test (`ApiClient`) est validée contre `openapi.yaml`.
- `ModularityTest` (Spring Modulith) refuse toute dépendance interdite entre modules.
- `ContractImplementationTest` vérifie que chaque interface du contrat est implémentée.
- `JourneysIT` rejoue, uniquement par l'API, les cinq parcours de référence : inscription → quiz → catalogue filtré → fiche article ; attribution d'un abonné Premium à un curateur ; composition avec conflits, publication refusée puis corrigée ; drop en cours → retrait → historique ; historique vu par le curateur, sans l'e-mail de l'abonné.

## Variables d'environnement

| Variable | Rôle | `dev` (défaut) | `prod` |
| --- | --- | --- | --- |
| `SPRING_PROFILES_ACTIVE` | `dev`, `test` ou `prod` | `dev` | `prod` |
| `SKIM_DB_URL` | URL JDBC PostgreSQL | `jdbc:postgresql://localhost:5432/skim` | obligatoire |
| `SKIM_DB_USER` | Utilisateur de la base | `skim` | obligatoire |
| `SKIM_DB_PASSWORD` | Mot de passe de la base | `skim` | obligatoire (secret) |
| `SKIM_ALLOWED_ORIGINS` | Origines CORS autorisées, séparées par des virgules, sans joker | ports Vite 5173, 5174, 4173, 4174 | obligatoire |
| `SKIM_CLIENT_APP_URL` | URL de l'application client (liens des e-mails, retour Google) | `http://localhost:5173` | obligatoire |
| `SKIM_BACKOFFICE_APP_URL` | URL du back office | `http://localhost:5174` | obligatoire |
| `SKIM_COOKIE_DOMAIN` | Domaine parent commun aux trois applications (ex. `skim.app`) | vide (hôte de l'API) | obligatoire |
| `SKIM_SESSION_IDLE_TIMEOUT` | Expiration de la session après inactivité (ISO 8601) | `P14D` | `P14D` |
| `SKIM_BOOTSTRAP_ADMIN_EMAIL` | Premier administrateur, créé sans mot de passe et invité par e-mail si aucun n'existe ([ADR 0009](docs/adr/0009-comptes-equipe-amorcage.md)) | vide | au premier déploiement |
| `SKIM_BOOTSTRAP_ADMIN_FIRST_NAME` | Prénom de ce premier administrateur | `Admin` | facultatif |
| `SKIM_MAIL_HOST` | Serveur SMTP du fournisseur d'e-mail ([ADR 0027](docs/adr/0027-envoi-des-e-mails-par-smtp.md)) | — (journaux en `dev`) | obligatoire en `prod` |
| `SKIM_MAIL_PORT` | Port SMTP (STARTTLS exigé) | `587` | facultatif |
| `SKIM_MAIL_USERNAME` | Identifiant SMTP | — | obligatoire en `prod` |
| `SKIM_MAIL_PASSWORD` | Mot de passe SMTP | — | obligatoire en `prod` (secret) |
| `SKIM_MAIL_FROM` | Expéditeur, par exemple `Skim <bonjour@skim.app>` | — | obligatoire en `prod` |
| `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` | Connexion avec Google ([ADR 0008](docs/adr/0008-connexion-google.md)) ; sans elles, la route Google renvoie 404 | vides | facultatives (secret) |

En `prod`, l'API refuse de démarrer si une variable obligatoire manque, et nomme celles qui manquent. Aucun secret ne figure dans le dépôt.

**Envoi d'e-mails** : en `dev`, les e-mails (réinitialisation, invitation) sont écrits dans les journaux de l'API, lien compris. Aucun fournisseur n'est encore branché pour `prod` : l'API y refuse de démarrer tant qu'aucune implémentation de `EmailSender` n'existe ([ADR 0007](docs/adr/0007-mots-de-passe-reinitialisation-limitation.md)).

**Google** : dans la console Google Cloud, l'URI de redirection autorisée est `https://<domaine de l'API>/api/v1/auth/oauth2/callback/google` (en local : `http://localhost:8080/api/v1/auth/oauth2/callback/google`).

**Hébergement** : les trois applications doivent partager un même domaine enregistrable (`app.`, `admin.`, `api.`). Les domaines `*.vercel.app` ne conviennent pas : le cookie de session n'y serait pas envoyé ([ADR 0006](docs/adr/0006-sessions-csrf-cors.md)).

## Générer le client TypeScript (fronts)

Depuis le dépôt d'un front, avec [openapi-typescript](https://openapi-ts.dev/) :

```bash
# depuis l'API lancée en local
npx openapi-typescript http://localhost:8080/openapi.yaml -o src/api/schema.d.ts
# ou depuis un fichier local de ce dépôt
npx openapi-typescript ../skim-apis/openapi.yaml -o src/api/schema.d.ts
```

Avec [openapi-fetch](https://openapi-ts.dev/openapi-fetch/), chaque appel doit envoyer les cookies et le jeton CSRF :

```ts
import createClient from 'openapi-fetch';
import type { paths } from './api/schema';

const xsrf = () => document.cookie.match(/(?:^|; )XSRF-TOKEN=([^;]+)/)?.[1];

export const api = createClient<paths>({ baseUrl: import.meta.env.VITE_API_URL, credentials: 'include' });
api.use({
  onRequest({ request }) {
    const token = xsrf();
    if (token && !['GET', 'HEAD', 'OPTIONS'].includes(request.method)) request.headers.set('X-XSRF-TOKEN', decodeURIComponent(token));
    return request;
  },
});
```

Le premier `GET` (par exemple `GET /api/v1/me`) dépose le cookie `XSRF-TOKEN`. Les erreurs suivent le format Problem Details ; le champ `code` est stable et sert de clé de traduction. Les changements à prévoir dans les fronts sont listés dans l'[ADR 0016](docs/adr/0016-impacts-sur-les-fronts.md).

## Intégration continue

`.github/workflows/ci.yml`, à chaque pull request et sur `main` :

1. **Contrat** : lint Redocly, génération puis compilation stricte du client TypeScript.
2. **Build** : `./mvnw verify` (tests unitaires, d'intégration, de sécurité et d'architecture).
3. **Image Docker** : construction de l'image.

Pour qu'un échec bloque la fusion, rendre ces trois vérifications obligatoires dans les réglages du dépôt sur GitHub : *Settings → Branches* (ou *Rules*), règle sur `main`, *Require status checks to pass*. Ce réglage ne peut pas être versionné dans le dépôt.

## Périmètre de cette itération

Identité (inscription, connexion, Google, déconnexion, réinitialisation, rôles), profil (quiz en 7 étapes, adresse, langue), catalogue (filtré sur le profil, recherche, filtres, fiche), drops de l'abonné, curation, équipe, demande de Premium (traitée par un administrateur en attendant Stripe, [ADR 0019](docs/adr/0019-demande-de-premium.md)). Inspirations rédigées par l'équipe ([ADR 0021](docs/adr/0021-inspirations-et-images.md)). Demandes sur occasion des abonnés Premium, avec photos, et réponses de l'équipe ([ADR 0022](docs/adr/0022-demandes-sur-occasion.md)). Panier de l'abonné, avec livraison par enseigne ([ADR 0023](docs/adr/0023-panier.md)). Commandes à paiement fictif, suivies par enseigne par un administrateur ([ADR 0024](docs/adr/0024-commandes-et-paiement-fictif.md)). Essayage virtuel dans la limite du quota, sans fournisseur ([ADR 0025](docs/adr/0025-essayage-sans-fournisseur.md)). Tableau de bord des administrateurs ([ADR 0026](docs/adr/0026-tableau-de-bord.md)). Hors périmètre : paiement réel, retours, essayage par un fournisseur, wishlist, dressing, collecte du catalogue.

| Étape | Contenu | État |
| --- | --- | --- |
| 0 | Socle : build, génération, Flyway, sécurité HTTP, Docker, CI, tests d'architecture et de contrat | fait |
| 1 | `identity` : inscription, connexion, Google, déconnexion, réinitialisation, limitation, administrateur initial | fait |
| 2 | `profile` : quiz, adresse, préférences | fait |
| 3 | `catalog` et données de démonstration | fait |
| 4 | `team` : forfait, attribution, comptes de l'équipe | fait |
| 5 | `drops` et `curation` : composition, conflits, publication | fait |
| 6 | `drops` côté abonné : drop en cours, historique, retraits | fait |
| 7 | Parcours de bout en bout, documentation | fait |
| 8 | `team` : demande de Premium (envoi par l'abonné, liste et refus par un administrateur) | fait |

### Avant la production

- Choisir un fournisseur d'e-mail et renseigner les variables `SKIM_MAIL_*` (SMTP, [ADR 0027](docs/adr/0027-envoi-des-e-mails-par-smtp.md)), avec SPF et DKIM sur le domaine d'expédition.
- Servir les trois applications sous un domaine commun ([ADR 0006](docs/adr/0006-sessions-csrf-cors.md)).
- Rendre les vérifications de la CI obligatoires sur `main` (réglage GitHub).
- Limitation des tentatives en mémoire : à partager (base ou Redis) avant de lancer plusieurs instances ([ADR 0007](docs/adr/0007-mots-de-passe-reinitialisation-limitation.md)).
