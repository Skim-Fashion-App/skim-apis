# ADR 0002 — Contrat d'abord : OpenAPI 3.0.3, génération et validation

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

`openapi.yaml` est la source de vérité. Les interfaces des contrôleurs et les DTO Java en sont générés ; les deux fronts en génèrent leur client TypeScript ; les tests d'intégration vérifient que les réponses respectent le contrat.

## Décision

1. **OpenAPI 3.0.3**, et non 3.1. Le générateur Spring et les validateurs prennent mieux en charge la 3.0. Les champs nullables s'écrivent `type` + `allOf` + `nullable: true`.
2. **Génération Java** : plugin `openapi-generator-maven-plugin` 7.28.0, générateur `spring`, options `interfaceOnly=true`, `useSpringBoot4=true`, `useJackson3=true`, `useTags=true` (une interface par module), `skipDefaultInterface=true`, `useBeanValidation=true`, `openApiNullable=false`. Cette dernière option est obligatoire avec `useJackson3`, et n'est pas nécessaire ici car le contrat n'utilise aucun `PATCH` à trois états. Le code est généré dans `target/generated-sources`, jamais versionné, jamais modifié à la main.
3. **Paquets générés** : `app.skim.api.generated.api` et `app.skim.api.generated.model`. Les contrôleurs de chaque module implémentent l'interface de leur tag.
4. **Exposition** : le fichier est servi tel quel sur `GET /openapi.yaml` (ressource statique copiée au build, accessible sans session).
5. **Validation des réponses** : `swagger-request-validator` d'Atlassian (3.0.0), branché sur les tests d'intégration HTTP. Sa compatibilité avec le reste de la stack sera vérifiée à l'étape 0 ; en cas d'échec, le remplaçant sera choisi et consigné dans un nouvel ADR avant toute autre étape.
6. **Contrôles du contrat en CI** : lint Redocly, génération du client TypeScript avec `openapi-typescript`, puis compilation stricte de ce client.

## Conséquences

- Toute évolution de l'API commence par une modification de `openapi.yaml` ; le code qui ne correspond plus au contrat ne compile plus.
- Le contrat a été validé le 2026-11-29 : lint sans erreur, client TypeScript compilé en mode strict, génération Java réussie avec les options ci-dessus.

## Alternatives écartées

- **Code d'abord avec springdoc** : le contrat dériverait du code, ce qui est l'inverse de l'objectif.
- **OpenAPI 3.1** : prise en charge partielle par les outils retenus.
