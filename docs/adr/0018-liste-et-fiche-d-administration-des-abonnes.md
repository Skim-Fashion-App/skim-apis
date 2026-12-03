# ADR 0018 — État de la semaine et fiche dans l'administration des abonnés

- **Statut** : acceptée ; complète l'ADR 0010 et remplace la ligne `team` du graphe de l'ADR 0017
- **Date** : 2026-12-03

## Contexte

Le back office, branché sur l'API, a relevé deux manques dans les routes d'administration (ADR 0005 de `skim-backoffice-mvp`) :

- **A** : la liste d'administration (`GET /admin/subscribers`) ne dit pas où en est le drop de la semaine de chaque abonné Premium, et ne permet pas de filtrer sur cet état. L'administrateur doit passer par la liste de curation, qui ne montre ni l'e-mail ni les comptes gratuits.
- **B** : aucune route ne donne la fiche d'un compte gratuit. La seule fiche existante, `GET /curation/subscribers/{id}`, est réservée aux abonnés Premium, à juste titre (ADR 0010).

## Décision

**A — `weekDrop` et filtre `weekState` dans la liste d'administration.**
- `SubscriberForAdmin.weekDrop` reprend l'état de la semaine de la curation (`TODO`, `DRAFT`, `PUBLISHED`, nombre d'articles du brouillon). Il est calculé par `DropQueries.weekStatus`, la même règle que la liste de curation (ADR 0014).
- Il vaut `null` pour un compte gratuit, qui n'a pas de curation, même s'il garde un brouillon d'avant son passage en gratuit.
- Le champ est obligatoire et nullable. Son type est une variante `NullableWeekDropInfo`, selon la règle du contrat pour un objet nullable (`nullable` sur le composant référencé directement). `WeekDropInfo` reste non nullable dans les vues de curation.
- Le filtre `weekState` ne retient que les abonnés Premium dans cet état. Il se combine avec les autres filtres par intersection, comme `unassigned` et `curatorId`. Un compte gratuit ne correspond donc à aucun état.

**B — `GET /admin/subscribers/{subscriberId}` (`SubscriberDetailForAdmin`).**
- La fiche reprend la ligne de la liste (e-mail, forfait, curateur, état de la semaine) et y ajoute le profil de style.
- Elle vaut pour tout compte abonné, gratuit ou Premium. Un compte de l'équipe ou un identifiant inconnu renvoie `404 NOT_FOUND`, comme les autres routes `/admin/subscribers/{id}`.
- Le profil est la vue du contrat produite par le module `profile` (`ProfileQueries.contractView`, ADR 0017). Elle ne contient jamais l'adresse de livraison.
- La route est sous `/api/v1/admin/**`, donc réservée aux administrateurs (ADR 0010) : l'abonné lui-même et son curateur reçoivent `403`.

**Dépendance `team → profile`.** Le module `team` lit désormais le profil. Graphe des dépendances à jour (vérifié par `ModularityTest`) :

| Module | Dépend de |
| --- | --- |
| `shared` | — |
| `identity` | `shared` |
| `profile` | `shared`, `identity` |
| `catalog` | `shared`, `identity`, `profile` |
| `drops` | `shared`, `identity`, `profile`, `catalog` |
| `team` | `shared`, `identity`, **`identity :: admin`**, **`profile`**, `drops` |
| `curation` | `shared`, `identity`, `profile`, `catalog`, `drops`, `team` |

`profile` ne dépend ni de `team` ni d'aucun module qui en dépend : aucun cycle n'est créé.

## Conséquences

- Le back office affiche l'état du drop dans sa liste d'administration, peut la filtrer, et ouvre la fiche d'un compte gratuit. Ses versions dégradées A et B disparaissent.
- Le filtre `weekState` calcule l'état de la semaine de tous les abonnés Premium, comme le fait déjà la liste de curation d'un administrateur. Le coût est acceptable au volume actuel. Si le nombre d'abonnés le justifie, ce calcul passera en SQL dans le module `drops`.
- `weekDrop` est un nouveau champ obligatoire de `SubscriberForAdmin`. Seul le back office lit ce schéma, et il est régénéré dans le même mouvement.

## Alternatives écartées

- **Ouvrir `GET /curation/subscribers/{id}` aux comptes gratuits pour un administrateur** : cette route mélangerait deux périmètres, et sa vue est construite pour ne jamais contenir d'e-mail. Une fiche d'administration distincte garde la séparation entre `/curation` et `/admin`.
- **Placer la fiche dans le module `profile`** : il lui faudrait l'e-mail, donc `identity :: admin`, réservé au module `team`.
- **Rendre `WeekDropInfo` nullable** : les vues de curation, où l'état est toujours présent, deviendraient nullables elles aussi.
- **`dropId` dans `WeekDropInfo` (besoin C)** : non retenu pour l'instant. Le back office obtient le dernier drop publié en deux appels.
