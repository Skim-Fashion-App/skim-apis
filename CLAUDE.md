# CLAUDE.md — conventions de l'API Skim

Ce fichier s'adresse aux sessions de Claude Code (et à tout contributeur). Les décisions et leurs raisons sont dans `docs/adr/` : les lire avant de modifier un comportement. Une décision ne se change que par un nouvel ADR qui remplace l'ancien.

## Commandes

```bash
export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64   # si Java 25 n'est pas le JDK par défaut
./mvnw verify            # tout (Docker requis pour Testcontainers)
./mvnw test              # unitaires + architecture, sans Docker
./mvnw -Dit.test=NomIT verify -Dtest=none -Dsurefire.failIfNoSpecifiedTests=false   # un seul test d'intégration
docker compose up --build
npx --yes @redocly/cli@1.34.5 lint openapi.yaml
```

Si `dockerd` ne tourne pas dans un conteneur de développement : `nohup dockerd >/tmp/dockerd.log 2>&1 &`.

## Contrat d'abord (ADR 0002)

1. Toute évolution de l'API commence par `openapi.yaml` (OpenAPI 3.0.3). Le lint doit passer.
2. Les interfaces et DTO sont générés dans `target/generated-sources/openapi` (`app.skim.contract.api`, `app.skim.contract.model`). **Ne jamais les modifier ni les copier** ; ne jamais les versionner.
3. Un contrôleur `@RestController` implémente l'interface générée de son tag et délègue à un service.
4. En implémentant un tag, le retirer de `PENDING` dans `ContractImplementationTest`.
5. Conventions (ADR 0003) : `/api/v1`, UUID, centimes entiers, dates UTC, `weekOf` en `date`, pagination `page`/`size` → `{items,total,page,size}`, erreurs Problem Details avec `code` (énumération `ErrorCode` du contrat).
6. Champs nullables (OpenAPI 3.0.3, où `nullable` ne vaut que pour le `type` du même schéma) :
   - objet : `nullable: true` sur le composant lui-même, référencé directement par `$ref` (avec `allOf`, la fusion des combinateurs par le validateur perd le `nullable`) ;
   - énumération : une variante `Nullable<Nom>` avec `nullable: true` et `null` **dans** l'énumération (`allOf` + `nullable` y serait refusé par le validateur, à juste titre) ;
   - type simple : `type` + `nullable: true`.
   Tester toute nouvelle forme dans `ContractValidatorTest`.
7. Le validateur refuse toute propriété absente du contrat : c'est ce qui garantit qu'aucun champ (un e-mail, par exemple) ne fuit dans une réponse. Ne jamais l'assouplir.

## Modules (ADR 0004)

- Paquets : `identity`, `profile`, `catalog`, `drops`, `curation`, `team`, `shared`, sous `app.skim.api`.
- L'API interne d'un module = les types publics de son paquet racine. Tout le reste (entités, dépôts, services internes, contrôleurs) va dans des sous-paquets (`internal`, `web`…).
- Les dépendances autorisées sont déclarées dans chaque `package-info.java` ; `ModularityTest` les fait respecter. Ne pas élargir une dépendance sans le justifier dans un ADR.
- Les entités JPA ne sortent jamais d'un module ; les DTO générés ne servent qu'à la couche web. Entre modules : identifiants et `record` immuables.
- Un module ne lit ni n'écrit les tables d'un autre.
- Logique métier dans les services, jamais dans les contrôleurs ni dans les entités.

## Sécurité — règles non négociables (ADR 0006, 0007, 0010)

- L'identité vient **toujours** de la session côté serveur (`CurrentUserProvider`), **jamais** d'un paramètre, d'un corps ou d'un en-tête fourni par le client.
- Deux niveaux de contrôle : par rôle dans `SecurityConfiguration` (tout ce qui n'est pas ouvert explicitement est refusé), **et** par donnée dans les services (un abonné : ses ressources ; un curateur : ses abonnés attribués, via `CuratorScope`).
- Ressource inexistante ou hors périmètre : `404 NOT_FOUND`, sans distinction (`SkimException.notFound()`).
- Aucun DTO de curation ne contient d'e-mail ni de donnée de livraison. Ne jamais « vider » un champ : utiliser un schéma distinct.
- Aucune route ne renvoie une liste d'utilisateurs sans filtrage par rôle et par périmètre.
- CSRF actif sur toute écriture (cookie `XSRF-TOKEN`, en-tête `X-XSRF-TOKEN`). CORS : origines explicites seulement.
- Aucun secret dans le dépôt ; configuration par variables `SKIM_*`.
- Ne jamais journaliser de mot de passe, de jeton ou d'adresse e-mail (sauf le lien de réinitialisation en profil `dev`).

## Tests

- Chaque route a des tests d'intégration (`*IT`, base réelle) qui passent par `ApiClient` : chaque réponse est validée contre le contrat. `outsideContract()` est réservé aux routes absentes du contrat (actuator, préflight CORS).
- Tests de sécurité obligatoires pour chaque module concerné : accès aux données d'autrui (même avec l'identifiant), abonné non attribué, absence d'e-mail dans les réponses de curation, refus sans session et sans CSRF, compte gratuit et drops.
- Un test crée ses propres données ; il ne dépend pas des données de démonstration (`db/dev`).

## Base de données

- Migrations Flyway versionnées dans `src/main/resources/db/migration` (`V<n>__description.sql`), jamais modifiées une fois poussées.
- Données de démonstration uniquement dans `db/dev` (rappel `afterMigrate`, idempotent), chargé par le seul profil `dev` (ADR 0015).
- `spring.jpa.hibernate.ddl-auto=validate` : le schéma vient de Flyway, jamais d'Hibernate.

## Langue

Documentation, commentaires, messages d'erreur et messages de commit en français ; noms de classes, de méthodes et de variables en anglais.
