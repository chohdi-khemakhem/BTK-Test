# API REST de gestion des clients – BTK

## Description

Ce projet consiste en le développement d’une API REST permettant la gestion des clients.
L’application a été réalisée avec Spring Boot, en respectant une architecture en couches et en intégrant des mécanismes de validation, de gestion des erreurs et de sécurisation via JWT.

---

## Stack technique

* Java 17
* Spring Boot 3
* Spring Data JPA
* Spring Validation
* Spring Security
* JWT (Json Web Token)
* Base de données H2
* Maven
* WildFly 27
* Docker (préparé)

---

## Architecture du projet

L’application suit une architecture en couches :

* controller : gestion des requêtes HTTP
* service : logique métier
* repository : accès aux données (JPA)
* entity : entités métier
* exception : gestion globale des erreurs
* config : configuration Spring Security
* security : gestion du JWT

---

## Fonctionnalités implémentées

* Création d’un client
* Récupération de tous les clients
* Récupération d’un client par ID
* Validation des données
* Gestion des exceptions
* Tests unitaires et d’intégration
* Sécurisation de l’API avec JWT

---

## Sécurité (JWT)

L’API est sécurisée à l’aide de JSON Web Tokens.

### Authentification

Endpoint :

```http
POST /auth/login
```

Body :

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Réponse :

```json
{
  "token": "..."
}
```

---

### Accès aux endpoints protégés

Exemple :

```http
GET /clients
Authorization: Bearer <token>
```

Toute requête sans token retourne un statut 401 ou 403.

---
### Principe de fonctionnement

L’authentification repose sur un utilisateur configuré en mémoire (in-memory) via Spring Security.

* Username : admin
* Password : admin123

Cet utilisateur est chargé automatiquement au démarrage de l’application.

Le flux d’authentification est le suivant :

1. L’utilisateur envoie une requête `POST /auth/login` avec ses identifiants
2. Spring Security valide les informations via `AuthenticationManager`
3. Un token JWT est généré en cas de succès
4. Le token doit être transmis dans le header `Authorization: Bearer <token>` pour accéder aux endpoints protégés
5. Un filtre (`JwtAuthenticationFilter`) intercepte chaque requête et valide le token

Toute requête sans token ou avec un token invalide est rejetée.

Remarque :
Dans un contexte réel, les utilisateurs seraient stockés en base de données avec une gestion des rôles et des permissions.

## Tests

Des tests ont été implémentés pour :

* le contrôleur (ClientControllerTest)
* la couche service

Les tests utilisent MockMvc et Spring Security Test.

---

## Base de données

* Base utilisée : H2 (in-memory)
* Configuration via application.properties

---

## Exécution de l’application

### Lancer en local

```bash
mvn spring-boot:run
```

Accès :

```text
http://localhost:8099/clients
```

---

## Packaging

Génération du WAR :

```bash
mvn clean package
```

Fichier généré :

```text
target/btk.war
```

---

## Déploiement sur WildFly 27

### Étapes

1. Générer le WAR :

```bash
mvn clean package
```

2. Copier le fichier :

```text
target/btk.war
```

dans :

```text
wildfly/standalone/deployments/
```

3. Démarrer WildFly :

```bash
standalone.bat -Djboss.http.port=8081
```

4. Accéder à l’application :

```text
http://localhost:8081/btk/clients
```

---

## Déploiement Docker

Un fichier Dockerfile est fourni à la racine du projet afin de permettre la conteneurisation de l’application.

### Construction de l’image

```bash
docker build -t btk-client-api .
```

### Exécution du conteneur

```bash
docker run -p 8099:8099 btk-client-api
```

Remarque :
La conteneurisation est préparée dans le projet. Le moteur Docker n’était pas actif sur l’environnement local au moment du test.

---
## Limites et améliorations possiblzes
-Gestion des rôles (ADMIN / USER)
-Stockage des utilisateurs en base
-Rafraîchissement de token (refresh token)
-Documentation API avec Swagger/OpenAPI
-Déploiement sur un serveur distant
-CI/CD (GitHub Actions, GitLab CI)

## Auteur

Chohdi
Candidat – Test technique Développeur Web
