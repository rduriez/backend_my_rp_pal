# 🎲 My RP Pal - Backend API

API REST Spring Boot pour la gestion de campagnes de jeu de rôle.
My RP Pal permet aux joueurs de consulter des règles, sorts, objets, monstres et PNJ liés à leurs systèmes de jeu favoris, de créer des campagnes et de gérer leurs fiches de personnage.

---

## 🚀 Technologies

- **Java 25**
- **Spring Boot 3.x**
- **Spring Security** avec authentification **JWT**
- **Spring Data JPA** / **Hibernate**
- **Base de données H2** (en mémoire pour le développement)
- **Lombok**
- **Swagger / OpenAPI 3**

---

## ⚙️ Installation & Lancement

### Prérequis
- Java 25
- Maven

### Lancer le projet
```bash
mvn spring-boot:run
```

L'API sera disponible sur : `http://localhost:9000`

La documentation Swagger sera disponible sur : `http://localhost:9000/swagger-ui.html`

La console H2 sera disponible sur : `http://localhost:9000/h2-console`
- **JDBC URL** : `jdbc:h2:mem:my_rp_pal`

---

## 🔐 Authentification

L'API utilise JWT avec un système de double token :

| Token | Durée de vie | Utilisation |
|-------|-------------|-------------|
| `access_token` | 15 minutes | À envoyer dans le header `Authorization: Bearer <token>` |
| `refresh_token` | 7 jours | À envoyer sur `POST /auth/refresh` pour obtenir un nouvel access token |

### Rôles disponibles

| Rôle | Description |
|------|-------------|
| `USER` | Joueur standard — assigné par défaut à l'inscription |
| `GAME_MASTER` | Maître du jeu — peut être défini manuellement dans le profil |
| `ADMIN` | Accès total à la gestion de l'application |

---

## 📋 Features

- ✅ Inscription et connexion avec JWT
- ✅ Refresh token automatique
- ✅ Gestion des rôles USER / GAME_MASTER / ADMIN
- ✅ Consultation des systèmes de jeu de rôle
- ✅ Consultation des règles, sorts, objets, monstres et PNJ par système
- ✅ Création et gestion de campagnes
- ✅ Gestion des membres d'une campagne
- ✅ Création et gestion des fiches de personnage
- ✅ Validation des données
- ✅ Gestion centralisée des erreurs
- ✅ Pagination et tri sur les listes
- ✅ Documentation Swagger

---

## 📡 Endpoints

### 🔑 Authentification `/auth`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `POST` | `/auth/register` | Créer un compte | ❌ |
| `POST` | `/auth/login` | Se connecter | ❌ |
| `POST` | `/auth/refresh` | Rafraîchir le token | ❌ |

---

### 👤 Utilisateurs `/users`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/users` | Récupérer tous les utilisateurs | ✅ |
| `GET` | `/users/{id}` | Récupérer un utilisateur | ✅ |
| `POST` | `/users` | Créer un utilisateur | ✅ |
| `PUT` | `/users/{id}` | Mettre à jour un utilisateur | ✅ |
| `DELETE` | `/users/{id}` | Supprimer un utilisateur | ✅ ADMIN |

---

### 🎮 Systèmes de jeu `/systems`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/systems` | Récupérer tous les systèmes | ✅ |
| `GET` | `/systems/{id}` | Récupérer un système | ✅ |
| `POST` | `/systems` | Créer un système | ✅ ADMIN |
| `PUT` | `/systems/{id}` | Mettre à jour un système | ✅ ADMIN |
| `DELETE` | `/systems/{id}` | Supprimer un système | ✅ ADMIN |

---

### 📖 Règles `/rules`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/rules?page=0&size=20&sortBy=title&direction=asc` | Récupérer toutes les règles (paginé) | ✅ |
| `GET` | `/rules/{id}` | Récupérer une règle | ✅ |
| `POST` | `/rules` | Créer une règle | ✅ ADMIN |
| `PUT` | `/rules/{id}` | Mettre à jour une règle | ✅ ADMIN |
| `DELETE` | `/rules/{id}` | Supprimer une règle | ✅ ADMIN |

---

### ✨ Sorts `/spells`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/spells?page=0&size=20&sortBy=name&direction=asc` | Récupérer tous les sorts (paginé) | ✅ |
| `GET` | `/spells/{id}` | Récupérer un sort | ✅ |
| `POST` | `/spells` | Créer un sort | ✅ ADMIN |
| `PUT` | `/spells/{id}` | Mettre à jour un sort | ✅ ADMIN |
| `DELETE` | `/spells/{id}` | Supprimer un sort | ✅ ADMIN |

---

### 🗡️ Objets `/items`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/items?page=0&size=20&sortBy=name&direction=asc` | Récupérer tous les objets (paginé) | ✅ |
| `GET` | `/items/{id}` | Récupérer un objet | ✅ |
| `POST` | `/items` | Créer un objet | ✅ ADMIN |
| `PUT` | `/items/{id}` | Mettre à jour un objet | ✅ ADMIN |
| `DELETE` | `/items/{id}` | Supprimer un objet | ✅ ADMIN |

---

### 👹 Monstres `/monsters`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/monsters?page=0&size=20&sortBy=name&direction=asc` | Récupérer tous les monstres (paginé) | ✅ |
| `GET` | `/monsters/{id}` | Récupérer un monstre | ✅ |
| `POST` | `/monsters` | Créer un monstre | ✅ ADMIN |
| `PUT` | `/monsters/{id}` | Mettre à jour un monstre | ✅ ADMIN |
| `DELETE` | `/monsters/{id}` | Supprimer un monstre | ✅ ADMIN |

---

### 🧙 PNJ `/npcs`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/npcs?page=0&size=20&sortBy=name&direction=asc` | Récupérer tous les PNJ (paginé) | ✅ |
| `GET` | `/npcs/{id}` | Récupérer un PNJ | ✅ |
| `POST` | `/npcs` | Créer un PNJ | ✅ ADMIN |
| `PUT` | `/npcs/{id}` | Mettre à jour un PNJ | ✅ ADMIN |
| `DELETE` | `/npcs/{id}` | Supprimer un PNJ | ✅ ADMIN |

---

### ⚔️ Campagnes `/campaigns`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/campaigns` | Récupérer toutes les campagnes | ✅ |
| `GET` | `/campaigns/{id}` | Récupérer une campagne | ✅ |
| `POST` | `/campaigns` | Créer une campagne | ✅ |
| `PUT` | `/campaigns/{id}` | Mettre à jour une campagne | ✅ |
| `DELETE` | `/campaigns/{id}` | Supprimer une campagne | ✅ |

---

### 👥 Membres de campagne `/campaign-users`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/campaign-users` | Récupérer tous les membres | ✅ |
| `GET` | `/campaign-users/{id}` | Récupérer un membre | ✅ |
| `GET` | `/campaign-users/campaign/{campaignId}` | Membres d'une campagne | ✅ |
| `GET` | `/campaign-users/user/{userId}` | Campagnes d'un utilisateur | ✅ |
| `POST` | `/campaign-users` | Ajouter un membre | ✅ |
| `PUT` | `/campaign-users/{id}` | Mettre à jour le rôle | ✅ |
| `DELETE` | `/campaign-users/{id}` | Retirer un membre | ✅ |

---

### 🧝 Personnages `/characters`

| Méthode | Route | Description | Auth |
|---------|-------|-------------|------|
| `GET` | `/characters` | Récupérer tous les personnages | ✅ |
| `GET` | `/characters/{id}` | Récupérer un personnage | ✅ |
| `POST` | `/characters` | Créer un personnage | ✅ |
| `PUT` | `/characters/{id}` | Mettre à jour un personnage | ✅ |
| `DELETE` | `/characters/{id}` | Supprimer un personnage | ✅ |

---

## 📁 Structure du projet

```
src/main/java/com/my_rp_pal/backend_my_rp_pal/
├── config/          # Configuration Spring Security et Swagger
├── controller/      # Controllers REST
├── dto/             # Objets de transfert de données
├── exception/       # Exceptions personnalisées et GlobalExceptionHandler
├── mapper/          # Convertisseurs Model <-> DTO
├── middleware/      # Filtres JWT
├── model/           # Entités JPA
├── repository/      # Interfaces Spring Data
├── service/         # Logique métier
└── utils/           # Utilitaires JWT
```

---

## 🛠️ Variables d'environnement

| Propriété | Description | Valeur par défaut |
|-----------|-------------|-------------------|
| `server.port` | Port du serveur | `9000` |
| `jwt.secret` | Clé secrète JWT | À définir |
| `jwt.expiration` | Durée access token (ms) | `900000` (15 min) |
| `jwt.refresh-expiration` | Durée refresh token (ms) | `604800000` (7 jours) |
| `spring.datasource.url` | URL de la base de données | `jdbc:h2:mem:my_rp_pal` |

---

## 📌 Prochaines étapes

- [ ] Migration vers MySQL / PostgreSQL
- [ ] Tests unitaires avec JUnit et Mockito
- [ ] Déploiement sur un serveur