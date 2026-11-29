# ADR 0015 — Données de démonstration (profil `dev`)

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Mécanisme**
- Un rappel Flyway `afterMigrate`, placé dans `classpath:db/dev`. Ce dossier n'est ajouté à `spring.flyway.locations` que dans le profil `dev` : le script n'existe pas pour la production.
- Le script est idempotent (`INSERT … ON CONFLICT DO NOTHING`) et rejoué sans effet à chaque démarrage.
- Les migrations versionnées de `db/migration` ne contiennent **jamais** de données de démonstration. Mélanger des migrations versionnées réservées au `dev` avec celles du schéma créerait des numéros de version manquants en production.

**Contenu**

| Données | Source |
| --- | --- |
| 60 articles, tailles et ruptures | `skim-mvp/src/services/mock/seed/catalog.data.ts` |
| Types de pièce | Table de correspondance de `skim-backoffice-mvp/src/services/mock/curation.ts` |
| Tenues du quiz, marques suggérées | `skim-mvp` (`OUTFITS`, `BRAND_SUGGESTIONS`) |
| Équipe (Cédric, Axel, Léa, Sacha) | `skim-backoffice-mvp/src/services/mock/seed/people.ts` |
| Abonnés (Inès, Nora, Malik, Jeanne, Hugo, Léonie, Yanis, Ambre, testeurs, comptes gratuits) et attributions | idem |
| Drops d'Inès (en cours et historique, retraits d'exemple) | `skim-mvp/src/services/mock/seed/drops.ts` (c'est ce qu'Inès voit dans son application) |
| Drops et brouillons des autres abonnés | `skim-backoffice-mvp/src/services/mock/seed/curation.ts` |

- **Mot de passe commun** `skim1234`, stocké sous forme d'empreinte bcrypt. C'est un identifiant de démonstration public, déjà documenté dans les deux dépôts, et non un secret.
- **Identifiants** : UUID version 5 dérivés des identifiants des démos (par exemple `uuidv5(NS_SKIM, 'product:a01')`). Ils sont stables d'un environnement à l'autre, ce qui facilite les tests manuels et les liens partagés.
- **Dates** : relatives à la date du premier chargement (`now() - interval …`), pour que la démo reste actuelle. Elles sont ensuite stockées en absolu, comme toute donnée.
- Les tests d'intégration ne dépendent pas de ces données : chaque test crée ce dont il a besoin.

## Conséquences

- Les deux démos racontent la même histoire qu'aujourd'hui, à une différence près : c'est le contenu du client qui fait foi pour l'historique d'Inès.
