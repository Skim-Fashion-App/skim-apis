# Décisions

Les décisions structurantes sont consignées sous forme d'ADR dans [`docs/adr/`](docs/adr/). Elles ont été prises par délégation du product owner (statut « acceptée (déléguée) ») et restent ouvertes à révision : pour en changer une, rédiger un nouvel ADR qui la remplace (voir l'ADR 0000).

| ADR | Sujet |
| --- | --- |
| [0000](docs/adr/0000-format-des-adr.md) | Consigner les décisions d'architecture |
| [0001](docs/adr/0001-stack-technique.md) | Stack technique et versions |
| [0002](docs/adr/0002-contract-first.md) | Contrat d'abord : OpenAPI 3.0.3, génération et validation |
| [0003](docs/adr/0003-conventions-api.md) | Conventions de l'API |
| [0004](docs/adr/0004-monolithe-modulaire.md) | Monolithe modulaire et règles de dépendance |
| [0005](docs/adr/0005-comptes-roles-forfait.md) | Compte unique, rôles et forfait |
| [0006](docs/adr/0006-sessions-csrf-cors.md) | Sessions, cookies, CSRF, CORS et domaines |
| [0007](docs/adr/0007-mots-de-passe-reinitialisation-limitation.md) | Mots de passe, réinitialisation, invitations, limitation des tentatives |
| [0008](docs/adr/0008-connexion-google.md) | Connexion avec Google |
| [0009](docs/adr/0009-comptes-equipe-amorcage.md) | Comptes de l'équipe et premier administrateur |
| [0010](docs/adr/0010-autorisation-confidentialite.md) | Autorisation à deux niveaux et confidentialité |
| [0011](docs/adr/0011-profil-et-quiz.md) | Profil de style, quiz, adresse et langue |
| [0012](docs/adr/0012-catalogue.md) | Catalogue : disponibilité, filtrage, recherche, images |
| [0013](docs/adr/0013-drops.md) | Drops : cycle de vie, immutabilité et retraits |
| [0014](docs/adr/0014-curation.md) | Curation : conflits, disponibilité et publication |
| [0015](docs/adr/0015-donnees-de-demonstration.md) | Données de démonstration (profil `dev`) |
| [0016](docs/adr/0016-impacts-sur-les-fronts.md) | Changements à prévoir dans les deux fronts |
| [0017](docs/adr/0017-vues-du-contrat-et-dependances.md) | Vues du contrat partagées entre modules, dépendances finales |
| [0018](docs/adr/0018-liste-et-fiche-d-administration-des-abonnes.md) | État de la semaine et fiche dans l'administration des abonnés |
| [0019](docs/adr/0019-demande-de-premium.md) | Demande de Premium |
| [0020](docs/adr/0020-langue-des-comptes-google.md) | Langue des comptes créés par Google |
| [0021](docs/adr/0021-inspirations-et-images.md) | Inspirations et stockage des images |
| [0022](docs/adr/0022-demandes-sur-occasion.md) | Demandes sur occasion |
| [0023](docs/adr/0023-panier.md) | Panier |
| [0024](docs/adr/0024-commandes-et-paiement-fictif.md) | Commandes et paiement fictif |
| [0025](docs/adr/0025-essayage-sans-fournisseur.md) | Essayage sans fournisseur |
| [0026](docs/adr/0026-tableau-de-bord.md) | Tableau de bord des administrateurs |
| [0027](docs/adr/0027-envoi-des-e-mails-par-smtp.md) | Envoi des e-mails par SMTP |
| [0028](docs/adr/0028-limitation-des-tentatives-partagee-en-base.md) | Limitation des tentatives partagée en base |
| [0029](docs/adr/0029-codes-promo.md) | Codes promo : Premium ou fonctionnalités offerts pour une durée |

## Décisions mineures

| Date | Décision | Raison |
| --- | --- | --- |
| 2026-11-29 | Le champ `type` des erreurs vaut `urn:skim:problem:<code>` (par exemple `urn:skim:problem:not-found`). | La RFC 9457 demande un URI stable par type d'erreur ; une URN évite de dépendre d'un nom de domaine qui n'est pas encore choisi. |
| 2026-11-29 | Image PostgreSQL `postgres:17-alpine`, identique en développement (`docker-compose.yml`) et en test (Testcontainers). | Mêmes comportements partout ; image légère. |
| 2026-11-29 | Tests unitaires exécutés par Surefire (`*Test`), tests d'intégration par Failsafe (`*IT`), les deux dans `mvn verify`. | `mvn test` reste rapide et sans Docker ; `verify` exécute tout. |
| 2026-11-29 | En profil `prod`, le démarrage échoue avec la liste des variables d'environnement manquantes (`RequiredSettingsCheck`). | Sans cela, l'erreur affichée est celle de la première dépendance touchée (par exemple « 'url' must start with "jdbc" »), sans nommer la variable absente. |
| 2026-11-29 | L'image Docker est construite en plusieurs étapes (Maven, puis JRE 25 Alpine, utilisateur non root, couches Spring Boot extraites). | `docker compose up` fonctionne en une commande, sans Java installé sur le poste. |
| 2026-11-29 | Le cookie `XSRF-TOKEN` est déposé dès la première réponse, quelle qu'elle soit. | Le front peut écrire dès qu'il a fait un premier `GET`, y compris `GET /api/v1/me` ; `GET /api/v1/auth/csrf` reste disponible pour le garantir explicitement. |
| 2026-11-29 | Une énumération nullable a sa propre variante dans le contrat (`NullablePlan`, `NullableShoppingBehavior`, `NullableFrustration`), avec `null` dans la liste des valeurs. | En OpenAPI 3.0.3, `nullable` ne s'applique qu'au `type` du même schéma : avec `allOf` vers une énumération, `null` reste interdit. Le validateur l'a détecté sur la réponse d'un administrateur (`plan: null`) ; les générateurs, plus tolérants, le masquaient. Forme vérifiée avec le validateur, le générateur Java et openapi-typescript. |
| 2026-11-29 | Lecture de `X-Forwarded-For` par Tomcat (`server.forward-headers-strategy=native`), qui ne croit que les proxys des réseaux privés. | Avec `framework`, n'importe quel client peut choisir l'adresse IP vue par l'API, et contourner la limitation par IP de l'ADR 0007. |
| 2026-11-29 | Envoi des e-mails asynchrone, après validation de la transaction. | La durée de la réponse à une demande de réinitialisation ne révèle pas l'existence du compte, et aucun e-mail ne part pour une opération annulée. |
| 2026-11-29 | Le lien d'un e-mail de réinitialisation ou d'invitation est `<URL de l'application>/auth/reset?token=…`, l'application étant le back office pour un compte de l'équipe. Le back office doit donc aussi avoir cette page (complète l'ADR 0016). | Un membre de l'équipe définit son mot de passe là où il se connecte. |
| 2026-11-30 | Les sections du profil (jsonb) sont lues et écrites avec `JdbcClient` et du SQL explicite, sérialisées par le `JsonMapper` (Jackson 3) de Spring Boot, et non par une entité JPA. | Hibernate 7 ne détecte pas Jackson 3 pour les colonnes JSON : le support natif est en cours ([HHH-19890](https://discourse.hibernate.org/t/missing-formatmapper-for-json-format-with-jackson-3-x-hibernate-7-x/11819)) et l'alternative serait un `FormatMapper` maison. L'écriture par `insert … on conflict do update` sur une seule colonne évite aussi que deux étapes enregistrées en même temps s'écrasent. |
| 2026-11-30 | Option `generateJsonIncludeAnnotations=true` du générateur : un champ facultatif nul est omis, un champ obligatoire nullable est écrit `null`. | Sans elle, Jackson écrivait `"DRESSES": null` dans un budget où la catégorie doit être absente ; le validateur de contrat l'a détecté. C'est la sérialisation fidèle au contrat, sans réglage global de Jackson qui supprimerait aussi les `null` obligatoires. |
| 2026-11-30 | Les données de référence du quiz (20 tenues, 22 marques suggérées) sont dans une migration versionnée (`V3`), pas dans les données de démonstration. | Elles sont nécessaires dans tous les environnements, production comprise. |
| 2026-11-30 | Recherche sans accents : fonction `skim_unaccent` déclarée `IMMUTABLE` (dictionnaire qualifié), colonne calculée stockée `search_text` et index trigramme GIN (`pg_trgm`). Les caractères `%` et `_` saisis sont cherchés littéralement. | `unaccent()` n'est pas `IMMUTABLE` et ne peut pas servir dans un index ; l'enveloppe et la colonne calculée sont les pratiques recommandées ([documentation PostgreSQL](https://www.postgresql.org/docs/17/unaccent.html), [Neon](https://neon.com/docs/extensions/unaccent)). L'index trigramme garde les recherches `%mot%` rapides quand le catalogue collecté grossira. |
| 2026-11-30 | Validation du contrat : le validateur fusionne les `allOf` (`withResolveCombinators`) et refuse toute propriété absente du contrat. Les objets nullables portent donc `nullable: true` sur leur composant (sections du profil), référencé directement. | Sans fusion, chaque branche d'un `allOf` (pages, `CatalogItemForSubscriber`…) refusait les propriétés des autres ; avec fusion, le `nullable` posé à côté d'un `allOf` était perdu. La forme retenue a été vérifiée sur les trois outils, et le refus des propriétés inconnues est la garantie qu'aucun champ (un e-mail) ne fuit. |
| 2026-11-30 | Une `ConstraintViolationException` (paramètre hors bornes, par exemple `size=101`) renvoie `400 INVALID_INPUT` avec `fieldErrors`. | Les interfaces générées sont `@Validated` : Spring valide les paramètres par AOP et lève cette exception, qui produisait une erreur 500. |
| 2026-11-30 | La fiche d'un article non visible pour le profil (article homme pour un profil femme, robe pour un profil homme) renvoie 404. | Même règle de visibilité que la liste ; la fiche ne contourne pas le filtrage. |
| 2026-11-30 | Les données de démonstration sont produites par `scripts/dev-seed/generate.mts`, qui importe directement les données des deux fronts (avec `tsx`) ; le SQL généré est versionné. | Une seule source pour les trois applications, sans recopie à la main ; le SQL reste lisible et relu dans les revues. |
| 2026-11-30 | Les lectures de comptes qui contiennent l'e-mail des abonnés forment l'interface nommée `identity :: admin` (Spring Modulith `@NamedInterface`), que seul le module `team` déclare. | La règle « aucun e-mail d'abonné hors de l'administration » devient vérifiée par le test d'architecture : un essai d'accès depuis `curation` le fait échouer en nommant la classe en cause ([documentation Spring Modulith](https://docs.spring.io/spring-modulith/reference/fundamentals.html)). |
| 2026-11-30 | Table `curated_drop` (et non `drop`, mot réservé en SQL). | Éviter des guillemets partout dans le SQL. |
| 2026-11-30 | État de la semaine d'un abonné : `DRAFT` si un brouillon est ouvert, sinon `PUBLISHED` si un drop a été publié cette semaine, sinon `TODO`. | Un brouillon ouvert après une publication signale un travail en cours, plus utile au curateur que « publié ». |
| 2026-11-30 | Filtre « non attribués » de la liste d'administration : abonnés Premium sans curateur. | Un compte gratuit n'a jamais de curateur ; l'inclure rendrait le filtre inutilisable. |
| 2026-11-30 | Le catalogue vu pour un abonné par la curation est trié comme celui de l'abonné (disponibles dans ses tailles, puis les plus récents), et non par nombre de conflits comme dans la démo du back office. | Trier par conflits obligerait à charger tout le catalogue en mémoire pour paginer ; les conflits restent affichés sur chaque article. |
| 2026-11-30 | Un brouillon vide ou réordonné garde les identifiants de ses articles : un article retrouvé d'un enregistrement à l'autre conserve son identifiant. | Le front du back office peut suivre un article pendant l'enregistrement automatique. |
