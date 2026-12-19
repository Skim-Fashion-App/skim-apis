# ADR 0028 — Limitation des tentatives partagée en base

- **Statut** : acceptée (remplace la partie « en mémoire » de l'ADR 0007)
- **Date** : 2026-12-19

## Contexte

Les compteurs de tentatives de l'ADR 0007 (connexion, réinitialisation, inscription) vivaient dans la mémoire de chaque instance. Avec plusieurs instances, la limite était multipliée par leur nombre ; un redémarrage la remettait à zéro.

## Décision

- Les compteurs sont conservés dans PostgreSQL, la base déjà utilisée par l'API, avec l'intégration officielle de Bucket4j (`bucket4j_jdk17-postgresql`, même version que le cœur).
- Variante `SELECT … FOR UPDATE` : la ligne du compteur est verrouillée le temps de la mise à jour. Elle accepte une clé texte ; la variante par verrou consultatif ne prend qu'une clé numérique.
- Table `attempt_bucket` (V13) : l'identifiant est l'**empreinte SHA-256** de la clé, pour ne stocker ni e-mail ni adresse IP en clair.
- Une ligne expire une minute après que son seau est redevenu plein. Une tâche planifiée (toutes les 10 minutes) supprime les lignes expirées par lots ; plusieurs instances peuvent la lancer en même temps (`SKIP LOCKED`).
- Les limites, le code `429 TOO_MANY_ATTEMPTS` et l'en-tête `Retry-After` de l'ADR 0007 sont inchangés. L'interface d'`AttemptLimiter` aussi.

## Conséquences

- Chaque tentative limitée coûte une transaction courte en base (un verrou de ligne, une mise à jour).
- Caffeine n'est plus une dépendance.

## Alternatives écartées

- **Redis** : un service de plus à héberger et à surveiller, pour un débit (quelques tentatives par seconde au plus) que PostgreSQL absorbe sans peine.
- **Garder la mémoire et une seule instance** : la mise à l'échelle et les redémarrages affaibliraient la protection sans que rien ne le signale.
