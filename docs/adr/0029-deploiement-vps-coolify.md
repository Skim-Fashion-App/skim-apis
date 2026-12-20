# ADR 0029 — Déploiement sur un VPS OVHcloud avec Coolify

- **Statut** : acceptée (choix de l'hébergeur et de Coolify par le product owner, 2026-12-20)
- **Date** : 2026-12-20

## Contexte

L'API, sa base et les deux fronts doivent être servis en HTTPS sous un domaine commun (ADR 0006). Le product owner a choisi un VPS OVHcloud et Coolify pour l'administrer.

## Décision

**Serveur**
- Un VPS OVHcloud **VPS-2** (4 vCores, 8 Go) dans un centre de données français, sous Ubuntu 24.04 LTS.
- 8 Go plutôt que 4 : Coolify construit les images sur le serveur (Maven, Vite) pendant que l'API, PostgreSQL et Coolify tournent.

**Coolify**
- Coolify construit chaque application depuis la branche `main` de son dépôt (application GitHub, déploiement automatique à chaque fusion), avec le `Dockerfile` du dépôt.
- Le proxy de Coolify (Traefik) sert `app.`, `admin.` et `api.` du domaine et gère les certificats Let's Encrypt.
- Il ne fait pas confiance aux en-têtes `X-Forwarded-*` envoyés par les clients, et remplace `X-Forwarded-For` par l'adresse réelle. Vérifié dans les sources de Coolify : `bootstrap/helpers/proxy.php`, sans `forwardedHeaders.insecure`.
- L'API, qui ne croit que les proxys des réseaux privés (DECISIONS, 2026-11-29), voit donc l'adresse réelle du client, ce qui garde la limitation par IP fiable (ADR 0007, 0028).
- PostgreSQL 17 est une ressource Coolify, sans port public. Il est sauvegardé chaque jour par Coolify vers un stockage objet S3 d'OVHcloud, hors du serveur.

**Fronts**
- Chaque front a un `Dockerfile` : build Vite, puis fichiers statiques servis par Caddy.
- L'URL de l'API est figée au build (`VITE_API_URL`, argument de build obligatoire).

**Réseau**
- Seuls 22, 80 et 443 sont ouverts.
- Les ports d'installation de Coolify (8000, 6001, 6002) sont fermés dès que le tableau de bord est servi par son domaine. Le filtrage passe par l'*Edge Network Firewall* d'OVHcloud pour l'IPv4, car Docker contourne `ufw` pour les ports qu'il publie, et par `ufw` pour l'IPv6.

Procédure : [docs/deploiement-coolify.md](../deploiement-coolify.md).

## Conséquences

- Un seul serveur : une panne l'arrête entièrement. La reprise passe par la sauvegarde S3, et la restauration doit être testée.
- Les builds consomment le processeur du serveur de production pendant quelques minutes à chaque fusion dans `main`.
- `main` est la production : `main` ne reçoit que des fusions depuis `develop`, sur demande explicite.

## Alternatives écartées

- **Compose et Caddy écrits à la main** : sauvegardes, certificats, redéploiements et retours arrière seraient à écrire et à maintenir, alors que Coolify les fournit.
- **Images publiées par la CI dans un registre** (GitHub Container Registry) : il faudrait un jeton de lecture sur le serveur et un stockage payant pour les dépôts privés. Le build sur le serveur suffit à cette échelle.
- **Fronts sur Vercel** : un fournisseur de plus, pour des fichiers statiques que le VPS sert sans peine.
