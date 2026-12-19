# ADR 0027 — Envoi des e-mails par SMTP

- **Statut** : acceptée
- **Date** : 2026-12-19

## Contexte

L'API n'envoyait d'e-mails qu'en `dev` (journaux, ADR 0007). Aucune implémentation n'existait en `prod`, où l'API refusait donc de démarrer. Le fournisseur d'e-mail n'est pas encore choisi.

## Décision

**SMTP** avec `spring-boot-starter-mail`, en profil `prod` seulement (`SmtpEmailSender`). Tous les fournisseurs transactionnels (Brevo, Postmark, Mailjet, SES…) acceptent le SMTP : le choix du fournisseur ne change que la configuration.

**Configuration**, obligatoire en `prod` (`RequiredSettingsCheck`) : `SKIM_MAIL_HOST`, `SKIM_MAIL_USERNAME`, `SKIM_MAIL_PASSWORD` (secret), `SKIM_MAIL_FROM` (adresse d'expédition, éventuellement « Nom <adresse> ») ; `SKIM_MAIL_PORT` vaut 587 par défaut. STARTTLS est exigé ; délais de connexion, de lecture et d'écriture de 10 s.

**Message** : texte brut, tel que l'API le compose. L'envoi reste asynchrone et postérieur à la transaction (`AccountEmailDispatcher`) ; un échec est journalisé sans destinataire ni corps.

## Conséquences

- Le domaine d'expédition devra être authentifié (SPF, DKIM) chez le fournisseur choisi : hors du dépôt.
- Pas de nouvelle tentative en cas d'échec : un e-mail perdu se redemande (réinitialisation, invitation renvoyée par un administrateur).

## Alternatives écartées

- **API HTTP d'un fournisseur** : une dépendance propre au fournisseur, alors qu'il n'est pas choisi.
- **File d'envoi persistante avec nouvelles tentatives** : utile à fort volume ; les e-mails actuels se redemandent.
