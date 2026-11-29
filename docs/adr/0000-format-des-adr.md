# ADR 0000 — Consigner les décisions d'architecture

- **Statut** : acceptée
- **Date** : 2026-11-29

## Contexte

Le cahier des charges laisse plusieurs choix ouverts et contient quelques contradictions avec les deux fronts existants. Le product owner a délégué ces arbitrages ; ils doivent rester traçables et révisables.

## Décision

Chaque décision structurante fait l'objet d'un fichier `docs/adr/NNNN-titre.md` comprenant : statut, date, contexte, décision, conséquences et alternatives écartées. Une décision n'est jamais réécrite : on la marque « remplacée par ADR NNNN » et on en rédige une nouvelle. `DECISIONS.md`, à la racine, sert d'index et consigne les décisions mineures qui ne justifient pas un ADR.

Statuts possibles : `proposée`, `acceptée`, `remplacée`, `abandonnée`. Les décisions prises par délégation du product owner sont `acceptée (déléguée)` : elles s'appliquent, mais sont explicitement ouvertes à révision.

## Conséquences

Une session ultérieure (humaine ou Claude Code) peut savoir pourquoi le code est tel qu'il est avant de le modifier. `CLAUDE.md` renverra vers ce dossier.
