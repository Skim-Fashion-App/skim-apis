# ADR 0002 — Contrat d'abord : OpenAPI 3.0.3, génération et validation

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

`openapi.yaml` est la source de vérité. Les interfaces des contrôleurs et les DTO Java en sont générés ; les deux fronts en génèrent leur client TypeScript ; les tests d'intégration vérifient que les réponses respectent le contrat.

## Décision

1. **OpenAPI 3.0.3**, et non 3.1. Le générateur Spring et les validateurs prennent mieux en charge la 3.0. Les champs nullables s'écrivent `type` + `allOf` + `nullable: true`.
2. **Génération Java** : plugin `openapi-generator-maven-plugin` 7.28.0, générateur `spring`, options `interfaceOnly=true`, `useSpringBoot4=true`, `useJackson3=true`, `useTags=true` (une interface par module), `skipDefaultInterface=true`, `useBeanValidation=true`, `openApiNullable=false`. Cette dernière option est obligatoire avec `useJackson3`, et n'est pas nécessaire ici car le contrat n'utilise aucun `PATCH` à trois états. Le code est généré dans `target/generated-sources`, jamais versionné, jamais modifié à la main.
3. **Paquets générés** : `app.skim.contract.api` et `app.skim.contract.model`, **hors** du paquet de l'application (`app.skim.api`). Spring Modulith traite chaque sous-paquet direct de l'application comme un module : placé dessous, le code généré deviendrait un module dont tous les autres utiliseraient les sous-paquets internes, ce qui est interdit. Hors de ce paquet, il est traité comme une bibliothèque. Les contrôleurs de chaque module implémentent l'interface de leur tag. *(Amendé le 2026-11-29, à l'étape 0, avant tout contrôleur : la première version prévoyait `app.skim.api.generated.*`.)*
4. **Exposition** : le fichier est servi tel quel sur `GET /openapi.yaml` (ressource statique copiée au build, accessible sans session).
5. **Validation des réponses** : `swagger-request-validator-core` d'Atlassian (3.0.0), appliqué à **chaque** appel du client HTTP de test (`ApiClient`), sauf pour les routes hors contrat, marquées explicitement. Compatibilité vérifiée à l'étape 0 : le validateur utilise Jackson 2, qui cohabite avec le Jackson 3 de Spring Boot 4 (paquets distincts). Un test (`ContractValidatorTest`) prouve qu'il rejette une réponse non conforme : champ manquant, valeur d'énumération inconnue, statut non documenté, erreur sans `code`.
6. **Contrôles du contrat en CI** : lint Redocly, génération du client TypeScript avec `openapi-typescript`, puis compilation stricte de ce client.

## Conséquences

- Le test `ContractImplementationTest` liste les interfaces du contrat non encore implémentées. La liste se vide module après module, et le test échoue si une interface n'est ni implémentée ni en attente.

- Toute évolution de l'API commence par une modification de `openapi.yaml` ; le code qui ne correspond plus au contrat ne compile plus.
- Le contrat a été validé le 2026-11-29 : lint sans erreur, client TypeScript compilé en mode strict, génération Java réussie avec les options ci-dessus.

## Alternatives écartées

- **Code d'abord avec springdoc** : le contrat dériverait du code, ce qui est l'inverse de l'objectif.
- **OpenAPI 3.1** : prise en charge partielle par les outils retenus.
