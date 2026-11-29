# ADR 0011 — Profil de style, quiz, adresse et langue

- **Statut** : acceptée (déléguée)
- **Date** : 2026-11-29

## Décision

**Routes du quiz**
- Un `PUT` par section (`/me/profile/morphology`, `/sizes`, `/deal-breakers`, `/tastes`, `/lifestyle`, `/budget`, `/brands`), chacun avec un corps typé. Chaque appel renvoie le profil complet.
- Cela remplace le `saveStep(step, payload)` du client, dont le corps change de type selon l'étape et se génère mal.

**Ordre des étapes, contrôlé par le serveur**
- Tant que le quiz n'est pas terminé, une étape N n'est acceptée que si `onboardingStep ≥ N − 1` ; sinon, `409 STEP_OUT_OF_ORDER`. `onboardingStep` vaut le maximum des étapes enregistrées.
- Une fois le quiz terminé (`onboarding-completion`, qui exige les 7 étapes, sinon `409 ONBOARDING_INCOMPLETE`), toute section est modifiable dans n'importe quel ordre, depuis l'écran Profil.

**Règles de validation**

| Section | Règle |
| --- | --- |
| Morphologie | Taille de 120 à 230 cm, poids de 30 à 250 kg. |
| Tailles | Au moins une taille de haut, une de bas et une pointure. Pointures de 34 à 48. |
| Goûts | Au moins 5 tenues notées ; une tenue ne peut pas être à la fois aimée et rejetée ; identifiants de tenue connus. |
| Style de vie | Valeurs multiples de 10, somme égale à 100. |
| Budget | Une catégorie non visible pour le profil (robe ou jupe pour un profil homme) est refusée. |
| Marques | 30 au plus par liste ; comparaison insensible à la casse. |

**Stockage**
- Table `style_profile` (clé : identifiant de l'utilisateur), une colonne `jsonb` par section, `onboarding_step`, `version`.
- Les sections sont validées par le service (Bean Validation sur les DTO générés, plus les règles ci-dessus) avant d'être écrites.
- Le profil est toujours lu en entier, et aucune requête ne filtre les abonnés par taille ou par marque. Une normalisation (une table par liste) multiplierait les jointures sans bénéfice. Si un tel filtrage apparaît (par exemple, rechercher les abonnés en M), on ajoutera un index GIN ou une table dérivée.

**Adresse de livraison**
- Table `shipping_address`, une adresse par utilisateur pour cette itération, servie par `/me/shipping-address`. Le champ `line2` s'ajoute au type du client.
- Une adresse est un **instantané** au moment de la commande : le futur module de commandes la copiera, sans y faire référence.

**Langue**
- Stockée dans `app_user.language` (module `identity`), car elle sert aussi aux e-mails, y compris pour l'équipe.
- `PUT /me/preferences` est ouvert à tous les rôles. Le contrôleur, rattaché au tag `Profile`, délègue au module `identity`.
- L'inscription accepte la langue choisie avant la création du compte ; à défaut, `fr`.

**Données de référence**
- `GET /quiz/outfits` et `GET /quiz/brand-suggestions` (tableaux simples, ADR 0003).
- Les catégories du budget sont données par `GET /catalog/categories`, qui applique la même règle de visibilité.
