# ADR 0004 — Monolithe modulaire et règles de dépendance

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

Un paquet par module sous `app.skim.api` : `identity`, `profile`, `catalog`, `drops`, `curation`, `team`, plus `shared`, réservé aux éléments transverses (format d'erreur, pagination, horloge, configuration).

| Module | Responsabilité | API interne exposée |
| --- | --- | --- |
| `identity` | Comptes, rôles, forfait, sessions, Google, mots de passe, invitations | `UserDirectory`, `CurrentUserProvider` |
| `profile` | Quiz, adresse de livraison | `ProfileQueries` (profil de style, **sans** adresse) |
| `catalog` | Articles, déclinaisons, recherche, disponibilité par taille | `ProductQueries`, `ProfileSizeMatcher` |
| `drops` | Brouillons, drops publiés, retraits | `DropCommands`, `DropQueries`, `RemovalHistory` |
| `curation` | Orchestration de la composition : périmètre, conflits, publication | aucune |
| `team` | Attribution des abonnés, forfait attribué par l'administrateur, comptes de l'équipe | `CuratorScope` |

Règles :

- L'API interne d'un module est formée des types publics de son paquet racine ; tout le reste vit dans des sous-paquets internes.
- Les entités JPA et les dépôts sont internes : ils ne sortent jamais du module. Entre modules ne circulent que des identifiants et des enregistrements Java immuables.
- Les contrôleurs implémentent les interfaces générées et délèguent aux services ; ils ne contiennent aucune règle métier.
- En base, un module ne lit ni n'écrit les tables d'un autre. Les clés étrangères entre modules restent autorisées, car elles protègent l'intégrité sans créer de dépendance dans le code.
- **Vérification** : un test Spring Modulith (`ApplicationModules.of(SkimApiApplication.class).verify()`) refuse les dépendances vers les sous-paquets internes et les cycles. Les dépendances autorisées sont déclarées dans les `package-info.java` (`@ApplicationModule(allowedDependencies = …)`).

## Conséquences

- Le test fait échouer `mvn verify`, donc la CI et la fusion. Il ne fait pas échouer `javac` à proprement parler : aucun outil standard ne le permet sans complexifier le build. L'effet recherché, bloquer la fusion, est atteint.
- `curation` dépend de `identity`, `profile`, `catalog`, `drops` et `team`. Aucun autre module ne dépend de `curation`.

## Alternatives écartées

- **ArchUnit seul** : il faudrait réécrire les règles que Spring Modulith fournit déjà. On pourra l'ajouter pour des règles spécifiques, par exemple « aucun contrôleur n'utilise de dépôt ».
- **Modules Maven séparés** : vérification à la compilation, mais un build plus lourd, prématuré à ce stade.
