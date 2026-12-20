# Déployer Skim sur un VPS OVHcloud avec Coolify

Guide pas à pas, du VPS nu à l'application en ligne. Décision et raisons : [ADR 0029](adr/0029-deploiement-vps-coolify.md).

Les libellés de l'interface de Coolify cités ici sont ceux de la version 4. Ils peuvent changer d'une version à l'autre : en cas de doute, voir la [documentation de Coolify](https://coolify.io/docs).

## Ce qu'on obtient

| Adresse | Contenu | Construit depuis |
| --- | --- | --- |
| `https://app.<domaine>` | Application client | `skim-mvp`, branche `main` |
| `https://admin.<domaine>` | Back office | `skim-backoffice-mvp`, branche `main` |
| `https://api.<domaine>` | API | `skim-apis`, branche `main` |
| `https://coolify.<domaine>` | Tableau de bord Coolify | — |

Chaque fusion dans `main` redéploie l'application concernée. La base PostgreSQL est sauvegardée chaque nuit hors du serveur.

## 0. Prérequis

- **Un domaine** (dans ce guide : `skim.example`) dont vous gérez les DNS.
- **Un fournisseur d'e-mail transactionnel** avec accès SMTP (Brevo, Postmark, Mailjet…).
  - L'API refuse de démarrer en production sans lui ([ADR 0027](adr/0027-envoi-des-e-mails-par-smtp.md)).
  - Il faut aussi les enregistrements SPF, DKIM et DMARC qu'il fournit pour le domaine d'expédition.
- **Un compte OVHcloud**, avec un projet *Public Cloud* pour le stockage des sauvegardes (étape 7).
- **Facultatif** : un client OAuth Google, pour « Continuer avec Google » ([ADR 0008](adr/0008-connexion-google.md)).

## 1. Commander le VPS

1. OVHcloud → VPS → **VPS-2** (4 vCores, 8 Go, voir l'ADR 0029 pour la taille). Choisir un centre de données en France (Gravelines, Roubaix ou Strasbourg) et le système **Ubuntu 24.04**.
2. Ajouter votre clé SSH publique à la commande.
   - Sans clé, OVHcloud envoie un mot de passe par e-mail : l'ajouter dès la première connexion (`ssh-copy-id`).
3. Noter l'adresse IPv4 et l'adresse IPv6 du VPS : espace client → VPS → *Accueil*.

## 2. DNS

Chez le gestionnaire du domaine, créer quatre enregistrements `A` vers l'IPv4 du VPS : `app`, `admin`, `api` et `coolify`.
- Un TTL court (300 s) pendant l'installation permet de corriger vite.
- Enregistrements `AAAA` (IPv6) : seulement après avoir vérifié l'étape 9 en IPv6.

Let's Encrypt ne délivre un certificat que si le nom pointe déjà vers le serveur. Le vérifier avec `dig +short api.skim.example`.

## 3. Préparer le serveur

Se connecter (`ssh ubuntu@<ipv4>`), puis :

```bash
sudo apt update && sudo apt full-upgrade -y
sudo apt install -y unattended-upgrades        # mises à jour de sécurité automatiques
sudo dpkg-reconfigure -plow unattended-upgrades

# Swap de 4 Go : marge pour les builds (Maven, Vite) qui s'ajoutent aux services en cours
sudo fallocate -l 4G /swapfile && sudo chmod 600 /swapfile
sudo mkswap /swapfile && sudo swapon /swapfile
echo '/swapfile none swap sw 0 0' | sudo tee -a /etc/fstab
```

SSH : connexion par clé seulement.

Dans `/etc/ssh/sshd_config`, régler `PasswordAuthentication no` et `PermitRootLogin prohibit-password`. Coolify se connecte à son propre serveur en `root`, par clé : ne pas interdire `root` complètement. Puis `sudo systemctl restart ssh`.

Avant de fermer la session, vérifier depuis un autre terminal que la connexion par clé fonctionne toujours.

## 4. Installer Coolify

```bash
curl -fsSL https://cdn.coollabs.io/coolify/install.sh | sudo bash
```

Le script installe Docker et Coolify ([documentation](https://coolify.io/docs)).
1. Ouvrir **tout de suite** `http://<ipv4>:8000` et créer le compte administrateur : le premier venu le crée.
2. Activer la double authentification : *Profile* → *Two-factor authentication*.
3. *Settings* → *Instance's Domain* : `https://coolify.skim.example`, puis enregistrer.
4. Vérifier que `https://coolify.skim.example` s'ouvre, avec un certificat valide.

À partir de là, n'utiliser que cette adresse. Le port 8000 sera fermé à l'étape 9.

## 5. Relier GitHub

Les dépôts sont privés : Coolify y accède par une application GitHub.

1. *Sources* → *+ Add* → *GitHub App*. Suivre l'assistant : il crée l'application sur GitHub.
2. L'installer sur l'organisation **Skim-Fashion-App**, avec accès aux trois dépôts : `skim-apis`, `skim-mvp`, `skim-backoffice-mvp`.

L'application GitHub prévient Coolify à chaque fusion dans `main` : c'est ce qui déclenche les déploiements automatiques.

## 6. Créer le projet et la base

1. *Projects* → *+ Add* → projet **Skim**, environnement `production`.
2. *+ New* → *Database* → **PostgreSQL**, avec l'image `postgres:17-alpine` (même version qu'en développement et dans les tests).
   - Utilisateur `skim`, base `skim`, mot de passe généré par Coolify.
   - **Ne pas** cocher *Make it publicly available* : la base reste sur le réseau interne.
3. Démarrer la base.
4. Noter l'adresse interne (*Postgres URL (internal)*), de la forme `postgres://skim:<mot de passe>@<identifiant>:5432/skim`. L'API en a besoin à l'étape 8.

## 7. Sauvegardes hors du serveur

1. **Stockage chez OVHcloud** : *Public Cloud* → *Object Storage*.
   - Créer un conteneur S3 `skim-backups`, dans la même région que le VPS (par exemple `GRA`).
   - Créer un utilisateur S3 et noter sa clé d'accès et sa clé secrète.
   - Le point d'accès est de la forme `https://s3.gra.io.cloud.ovh.net` (région `gra`).
2. **Dans Coolify** : *Storages* → *+ Add* → saisir point d'accès, région, conteneur et clés → *Validate Connection*.
3. **Sur la base** : onglet *Backups* → nouvelle planification.
   - Fréquence `0 3 * * *` (chaque nuit à 3 h).
   - Activer l'envoi vers le stockage S3 créé ci-dessus.
   - Rétention : 7 sauvegardes sur le serveur, 30 dans le stockage S3.
4. **Lancer une sauvegarde à la main**, puis vérifier que le fichier apparaît dans le conteneur S3.
5. **Tester une restauration** dès que des données existent : une sauvegarde jamais restaurée ne prouve rien. Restaurer dans une seconde base PostgreSQL temporaire, avec *Import Backup*, ou `pg_restore`.

## 8. Déployer l'API

*+ New* → *Private Repository (with GitHub App)* → `skim-apis`, branche `main`, *Build Pack* **Dockerfile**.

**Configuration**

| Réglage | Valeur |
| --- | --- |
| *Domains* | `https://api.skim.example` |
| *Ports Exposes* | `8080` |
| *Health check* | activé, chemin `/actuator/health/liveness`, port `8080` |
| *Resource Limits* → mémoire maximale | `1536m` (le tas Java prend 75 % de cette limite, voir le `Dockerfile` ; sans limite, il se calerait sur la mémoire du serveur) |

**Variables d'environnement** (onglet *Environment Variables*)

L'API n'en a besoin qu'à l'exécution. Pour chacune, décocher *Available during build*. Verrouiller les secrets (cadenas) : ils sont alors masqués dans l'interface et dans les journaux.

| Variable | Valeur |
| --- | --- |
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `SKIM_DB_URL` | `jdbc:postgresql://<identifiant interne de la base>:5432/skim` |
| `SKIM_DB_USER` | `skim` |
| `SKIM_DB_PASSWORD` | mot de passe de la base (secret) |
| `SKIM_ALLOWED_ORIGINS` | `https://app.skim.example,https://admin.skim.example` |
| `SKIM_CLIENT_APP_URL` | `https://app.skim.example` |
| `SKIM_BACKOFFICE_APP_URL` | `https://admin.skim.example` |
| `SKIM_COOKIE_DOMAIN` | `skim.example` |
| `SKIM_MAIL_HOST`, `SKIM_MAIL_PORT` | serveur SMTP du fournisseur, port `587` (STARTTLS exigé) |
| `SKIM_MAIL_USERNAME`, `SKIM_MAIL_PASSWORD` | identifiants SMTP (secret) |
| `SKIM_MAIL_FROM` | `Skim <bonjour@skim.example>` |
| `SKIM_BOOTSTRAP_ADMIN_EMAIL` | votre adresse : premier administrateur, invité par e-mail au premier démarrage ([ADR 0009](adr/0009-comptes-equipe-amorcage.md)) |
| `SKIM_BOOTSTRAP_ADMIN_FIRST_NAME` | votre prénom |
| `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` | facultatives (secret) ; vides, la connexion Google est désactivée |

Toutes les variables sont décrites dans le [README](../README.md#variables-denvironnement). S'il en manque une obligatoire, l'API refuse de démarrer et nomme celles qui manquent : voir les journaux du déploiement.

*Deploy*.
- Le premier build prend quelques minutes (dépendances Maven).
- Les migrations Flyway créent le schéma au démarrage.
- Vérifier : `curl https://api.skim.example/actuator/health` doit répondre `"status":"UP"`.

**Google** : dans la console Google Cloud, ajouter l'URI de redirection `https://api.skim.example/api/v1/auth/oauth2/callback/google`.

## 9. Fermer les ports d'installation

Une fois `https://coolify.skim.example` fonctionnel, seuls 22, 80 et 443 doivent rester ouverts. Coolify déconseille de compter sur `ufw` seul : Docker contourne ses règles pour les ports qu'il publie ([Coolify, sécuriser le serveur](https://coolify.io/docs/knowledge-base/how-to/secure-your-server)).

**IPv4 : Edge Network Firewall d'OVHcloud**

Espace client → *Bare Metal Cloud* → *Network* → *Public IP Addresses* → `…` à côté de l'IPv4 du VPS → *Edge Network Firewall configuration* ([guide OVHcloud](https://docs.ovhcloud.com/fr/guides/bare-metal-cloud/dedicated-servers/firewall-network)).

Ce pare-feu est sans état et lit les règles dans l'ordre : la première qui correspond s'applique.

| Priorité | Action | Protocole | Détail |
| --- | --- | --- | --- |
| 0 | Autoriser | TCP | option *established* (réponses aux connexions sortantes : GitHub, Docker Hub, SMTP, Let's Encrypt) |
| 1 | Autoriser | TCP | port de destination 22 (idéalement : source = votre IP fixe) |
| 2 | Autoriser | TCP | port de destination 80 |
| 3 | Autoriser | TCP | port de destination 443 |
| 4 | Autoriser | UDP | port de destination 443 (HTTP/3) |
| 5 | Autoriser | UDP | port **source** 53 (réponses DNS) |
| 6 | Autoriser | UDP | port **source** 123 (réponses NTP : l'heure du serveur) |
| 7 | Autoriser | ICMP | — |
| 19 | Refuser | IPv4 | tout le reste |

Activer le pare-feu.

Piège fréquent : saisir 80 ou 443 dans le champ *port source* au lieu du *port de destination*. La règle ne correspond alors à rien, et tout est refusé.

**IPv6 : ufw**

Le pare-feu d'OVHcloud ne filtre que l'IPv4. Sans Docker IPv6, les ports publiés en IPv6 passent par le pare-feu de l'hôte, que `ufw` contrôle :

```bash
sudo ufw default deny incoming
sudo ufw default allow outgoing
sudo ufw allow 22/tcp && sudo ufw allow 80/tcp && sudo ufw allow 443/tcp && sudo ufw allow 443/udp
sudo ufw enable
```

**Vérifier depuis votre poste**, pas depuis le serveur :

```bash
for port in 8000 6001 6002 5432; do nc -zv -w 3 <ipv4> $port; nc -6 -zv -w 3 <ipv6> $port; done   # tous doivent échouer
curl -sI https://coolify.skim.example | head -1                                                     # doit répondre
```

Si un port répond encore en IPv6, ne pas publier d'enregistrement `AAAA` tant que ce n'est pas corrigé.

## 10. Déployer les fronts

Pour chacun : *+ New* → *Private Repository (with GitHub App)* → dépôt, branche `main`, *Build Pack* **Dockerfile**.

| Réglage | Client (`skim-mvp`) | Back office (`skim-backoffice-mvp`) |
| --- | --- | --- |
| *Domains* | `https://app.skim.example` | `https://admin.skim.example` |
| *Ports Exposes* | `80` | `80` |
| *Health check* | chemin `/`, port `80` | chemin `/`, port `80` |
| Variable `VITE_API_URL` | `https://api.skim.example`, **Available during build** coché | idem |

L'URL de l'API est figée dans les fichiers JavaScript au moment du build : changer `VITE_API_URL` impose un nouveau déploiement. Sans elle, le build échoue volontairement.

*Deploy*, puis ouvrir `https://app.skim.example` et `https://admin.skim.example`.

## 11. Premier administrateur et contrôle de bout en bout

1. L'e-mail d'invitation (adresse `SKIM_BOOTSTRAP_ADMIN_EMAIL`) mène au back office : choisir un mot de passe.
   - Rien reçu : vérifier les journaux de l'API dans Coolify (erreur SMTP ?) et le dossier indésirables (SPF et DKIM ?).
2. Back office : inviter les curateurs.
3. Client : créer un compte, faire le quiz, parcourir le catalogue.
4. Le catalogue est vide en production : les données de démonstration ne sont chargées qu'en `dev` (ADR 0015).

## Exploitation

- **Mettre en production** : fusionner `develop` dans `main` (sur décision explicite). Coolify reconstruit et redéploie les applications concernées. Avec le *health check*, l'ancienne version sert jusqu'à ce que la nouvelle réponde.
- **Revenir en arrière** : application → *Rollback* → choisir une image précédente.
  - Attention : une migration Flyway déjà passée ne se défait pas.
  - Avant une version qui en contient une, lancer une sauvegarde à la main.
- **Journaux** : application → *Logs*. L'API ne journalise ni mot de passe, ni jeton, ni adresse e-mail.
- **Mettre à jour Coolify** : *Settings* → mise à jour automatique, ou bouton *Upgrade* quand une version paraît.
- **Restaurer la base** : base → *Backups* → choisir une sauvegarde → restaurer (ou *Import Backup* depuis le stockage S3). Arrêter l'API pendant l'opération.
- **Surveiller** : *Notifications* (e-mail, Discord, Telegram…) pour les déploiements ratés, les sauvegardes en échec et les conteneurs arrêtés. À configurer dès le premier jour.
