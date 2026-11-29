# ADR 0001 — Stack technique et versions

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

Le cahier des charges impose Java (dernière LTS prise en charge par la version stable courante de Spring Boot), Spring Boot, PostgreSQL, Flyway, Maven, JUnit 5 et Testcontainers. Versions relevées sur Maven Central le 2026-11-29.

## Décision

| Composant | Version |
| --- | --- |
| Java | 25 (LTS de septembre 2025 ; la suivante, Java 29, est attendue en septembre 2027) |
| Spring Boot | 4.2.0 (Spring Framework 7, Jackson 3) |
| Spring Modulith | 2.2.0 |
| Flyway | 13.x (version gérée par Spring Boot) |
| PostgreSQL | 17 (image officielle `postgres:17`) |
| OpenAPI Generator | 7.28.0 (plugin Maven) |
| Bucket4j | 8.23.0 |
| ArchUnit | 1.5.1 (si Spring Modulith ne suffit pas, voir ADR 0004) |

Les versions gérées par la nomenclature de Spring Boot ne sont pas surchargées. L'image Docker est construite en plusieurs étapes, sur une base Eclipse Temurin 25 JRE, et s'exécute avec un utilisateur non root.

## Conséquences

- Le conteneur de développement actuel ne dispose que du JDK 21 : il faut installer le JDK 25 pour compiler localement. La CI utilise `actions/setup-java` avec Temurin 25.
- Spring Boot 4 utilise Jackson 3 (`tools.jackson`) : le code généré et les bibliothèques de test doivent être compatibles (voir ADR 0002).

## Alternatives écartées

- **Java 21** : encore pris en charge, mais ce n'est plus la dernière LTS.
- **Spring Boot 3.5** : fin du support open source le 30 juin 2026.
