# ADR 0009 — Création des comptes de l'équipe et premier administrateur

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Contexte

Le cahier des charges ne dit pas comment naissent les curateurs et les administrateurs en production.

## Décision

1. **Amorçage** : au démarrage, si aucun `ADMIN` n'existe et que `SKIM_BOOTSTRAP_ADMIN_EMAIL` est défini, un administrateur est créé **sans mot de passe** et une invitation lui est envoyée. Aucun mot de passe ne transite par une variable d'environnement. L'opération est idempotente et sans effet dès qu'un administrateur existe.
2. **Création par un administrateur** : `POST /api/v1/admin/staff` (`email`, `firstName`, `role` `CURATOR` ou `ADMIN`) crée un compte sans mot de passe et envoie une invitation valable 72 heures (ADR 0007).
3. Un compte `USER` existant n'est **jamais** promu. Un membre de l'équipe qui veut aussi être abonné utilise une autre adresse : on évite ainsi qu'un compte mêle données personnelles d'abonné et accès au back office.
4. La désactivation d'un membre de l'équipe est hors périmètre pour cette itération.

## Conséquences

- Le contrat gagne la route `POST /api/v1/admin/staff` et les schémas `StaffMember`, `StaffRole` et `CreateStaffMemberRequest`.
- En `dev`, les comptes de l'équipe sont créés par les données de démonstration (ADR 0015).
