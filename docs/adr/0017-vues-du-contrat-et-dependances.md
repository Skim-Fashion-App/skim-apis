# ADR 0017 — Vues du contrat partagées entre modules, dépendances finales

- **Statut** : acceptée (déléguée) ; complète l'ADR 0004 ; graphe des dépendances remplacé par l'ADR 0018 (`team → profile`)
- **Date** : 2026-11-30

## Contexte

L'ADR 0004 réserve les DTO générés à la couche web de chaque module. À l'implémentation, trois vues du contrat sont produites par un module et renvoyées par un autre : l'utilisateur courant (après la fin du quiz ou un changement de langue), le profil complet (affiché au curateur), et l'article enrichi pour un profil (dans un drop, dans la curation). Les recopier dans chaque module dupliquerait des règles (tailles du profil, disponibilité) qui doivent rester uniques.

## Décision

1. **Le module propriétaire d'une donnée produit sa vue du contrat** ; un autre module peut la renvoyer telle quelle dans sa couche web. Jamais une entité, jamais un enregistrement interne.

   | Vue | Produite par | Utilisée par |
   | --- | --- | --- |
   | `CurrentUser` | `identity` (`CurrentUserViews`) | `profile` |
   | `Profile` | `profile` (`ProfileQueries.contractView`) | `curation` |
   | `ProductForUser` | `catalog` (`ProductViews`) | `drops`, `curation` |

2. **Dépendances déclarées** (vérifiées par `ModularityTest`) :

   | Module | Dépend de |
   | --- | --- |
   | `shared` | — |
   | `identity` | `shared` |
   | `profile` | `shared`, `identity` |
   | `catalog` | `shared`, `identity`, `profile` |
   | `drops` | `shared`, `identity`, `profile`, `catalog` |
   | `team` | `shared`, `identity`, **`identity :: admin`**, `drops` |
   | `curation` | `shared`, `identity`, `profile`, `catalog`, `drops`, `team` |

   `catalog` dépend d'`identity`, pour l'utilisateur de la session, et `team` de `drops`, pour l'avancement de la semaine des curateurs : ces deux dépendances ne figuraient pas dans l'ADR 0004. Aucune ne crée de cycle.

3. **Interface nommée `identity :: admin`** : les seules lectures de comptes qui contiennent l'e-mail d'un abonné (`AccountAdministration`) vivent dans ce sous-paquet, déclaré `@NamedInterface("admin")`. Seul `team` le déclare. L'annuaire ouvert aux autres modules (`AccountDirectory`, `AccountSummary`, `SessionUser`) ne contient pas d'e-mail.

4. **Persistance** : `JdbcClient` et du SQL explicite pour les modules `profile` (jsonb), `catalog` (recherche), `drops` (déclencheurs) et `team` ; JPA pour `identity`. Chaque module reste seul à lire et écrire ses tables.

## Conséquences

- Une évolution d'une de ces vues dans le contrat ne touche que son module producteur.
- Un essai d'accès à `identity :: admin` depuis `curation` fait échouer le test d'architecture, qui nomme la classe en cause ; ce comportement a été vérifié.
