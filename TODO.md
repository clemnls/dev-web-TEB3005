## Routes publiques

| Méthode | Route                 | Rôle                                                      | Avancement |
|---------|-----------------------|-----------------------------------------------------------|------------|
| GET     | `/`                   | Accueil                                                   | ✅         |
| GET     | `/about`              | Présentation                                              | ✅         |
| GET     | `/catalog`            | Catalogue des **catégories**                              | ✅         |
| GET     | `/catalog/{category}` | Liste des produits d'une catégorie en recherche           | ✅         |
| GET     | `/models/{ref}`       | Détail d'un modèle de vélo + bouton « Ajouter au panier » | ✅         |
| GET     | `/accessories/{ref}`  | Détail d'un accessoire + bouton « Ajouter au panier »     | ✅         |

## Panier

| Méthode | Route          | Rôle                              | Avancement |
|---------|----------------|-----------------------------------|------------|
| GET     | `/cart`        | Contenu du panier + total         | 🔄         | 
| POST    | `/cart/add`    | Ajouter un produit au panier      | 🔄         | ️
| POST    | `/cart/update` | Modifier la quantité d'un article | 🔄️         |
| POST    | `/cart/remove` | Supprimer un article              | 🔄️         |

## Authentification et compte

| Méthode | Route       | Rôle                                 | Avancement |
|---------|-------------|--------------------------------------|------------|
| GET     | `/login`    | Formulaire de connexion              | ✅         |
| POST    | `/logout`   | Déconnexion                          | ✅         |
| GET     | `/register` | Formulaire d'inscription             | ✅         |
| POST    | `/register` | Validation d'inscription             | ✅         |
| GET     | `/account`  | Voir/modifier son compte             |            |
| POST    | `/account`  | Enregistrer les modifications compte |            |

## Commande et paiement

| Méthode | Route                 | Rôle                                                | Avancement |
|---------|-----------------------|-----------------------------------------------------|------------|
| GET     | `/order/confirm`      | Page de récapitulatif avant confirmation            |            |
| POST    | `/order`              | Enregistre la commande en base (**avant** paiement) |            |
| GET     | `/order/{id}/payment` | Choix/lancement du paiement                         |            |
| POST    | `/order/{id}/pay`     | Paiement PayPal                                     |            |
| GET     | `/order/{id}/success` | Confirmation de paiement + création de la facture   |            |
| GET     | `/orders`             | (_optionnel_) Historique des commandes du client    |            |