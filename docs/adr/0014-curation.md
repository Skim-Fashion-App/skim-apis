# ADR 0014 — Curation : conflits, disponibilité et publication

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

Le back office bloque la publication tant qu'un conflit n'est pas accepté (« Garder quand même ») et simule une vérification des tailles auprès des enseignes. Le cahier des charges demande des conflits informatifs, sauf la taille.

## Décision

**Conflits** (calculés par le serveur, recalculés à chaque lecture)

| Type | Condition | Bloquant |
| --- | --- | --- |
| `AVOIDED_BRAND` | Marque présente dans les marques à éviter (casse ignorée) | non |
| `NEVER_WORN` | Un type de pièce de l'article figure dans les pièces jamais portées | non |
| `OVER_BUDGET` | Prix de l'article supérieur au budget mensuel de sa catégorie | non |
| `PREVIOUSLY_REMOVED` | Article retiré par l'abonné dans un drop publié antérieur (la date de retrait la plus récente est donnée) | non |
| `SIZE_UNAVAILABLE` | Toutes les tailles de l'abonné sont `UNAVAILABLE` | **oui** |

- Ces conflits figurent sur les articles du brouillon (`CuratedDropItem.conflicts`) et dans le catalogue vu pour l'abonné (`CatalogItemForSubscriber.conflicts`).
- Le champ `acknowledgedConflicts` et le code `UNRESOLVED_CONFLICT` du back office sont supprimés.
- Le **cumul** d'une catégorie qui dépasse son budget mensuel reste un simple avertissement (`budgetWarnings`), comme dans le back office.

**Disponibilité**
- La vérification en direct auprès des enseignes (`checkSizes`, absence de réponse simulée, vérification périmée après 24 h) est supprimée : sans collecte, elle n'a aucune source réelle.
- La disponibilité vient du catalogue (`sizeAvailability`) : `AVAILABLE` si au moins une taille de l'abonné est disponible, `UNAVAILABLE` si toutes sont indisponibles, `UNKNOWN` sinon.

**Conditions de publication** (refus `422 DROP_NOT_PUBLISHABLE`, `issues` listant les articles en cause)

| Code | Condition |
| --- | --- |
| `EMPTY` | Aucun article |
| `MISSING_EXPLANATION` | Explication vide (espaces non comptés) |
| `SIZE_UNAVAILABLE` | Article indisponible dans toutes les tailles de l'abonné |
| `SIZE_UNKNOWN` | Disponibilité inconnue dans les tailles de l'abonné (voir ci-dessous) |

- `SIZE_UNKNOWN` est **bloquant**, comme dans la décision n° 7 du back office : publier une taille non vérifiée expose l'abonné à commander un article en rupture. Le cahier des charges ne mentionnait que l'indisponibilité ; ce choix est le plus prudent et peut être assoupli.
- Tous les problèmes sont listés en une fois, pour éviter au curateur des allers-retours.

**Composition**
- `PUT …/draft` remplace le brouillon en entier (introduction, articles, ordre, explications). Ce choix correspond à l'enregistrement automatique du back office et rend la réorganisation atomique.
- Au-delà de 20 articles : `409 DROP_FULL`. Un article en double ou inconnu : `400 INVALID_INPUT`.
- **Concurrence optimiste** : `expectedVersion` vaut `null` pour créer le brouillon, puis la dernière `version` reçue ; sinon, `409 DRAFT_VERSION_CONFLICT`. Un administrateur et un curateur peuvent travailler sur le même abonné ; sans ce contrôle, l'enregistrement automatique de l'un écraserait le travail de l'autre sans le signaler.
- La publication exige aussi `expectedVersion`, pour qu'on ne puisse publier que ce que l'on a relu.
- La réattribution d'un abonné à un autre curateur ne touche pas au brouillon : il suit l'abonné, et le prénom figé à la publication sera celui du curateur attitré à ce moment-là.

## Conséquences

- Le back office doit retirer le bouton « Garder quand même », le bouton « Vérifier les tailles » et les états associés (ADR 0016).
