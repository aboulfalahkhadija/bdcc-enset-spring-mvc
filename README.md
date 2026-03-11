# SDIA ENSET — Spring MVC Product Manager

Application web de gestion de produits développée dans le cadre des travaux pratiques **Architecture JEE et Middlewate** à l'**ENSET**, utilisant **Spring Boot 3**, **Spring MVC**, **Spring Security** et **Thymeleaf**.

---

## Fonctionnalités

- **Affichage** de la liste des produits (tous les utilisateurs connectés)
- **Ajout** d'un nouveau produit avec validation des champs (ADMIN uniquement)
- **Suppression** d'un produit (ADMIN uniquement)
- **Authentification** via une page de login personnalisée
- **Contrôle d'accès** basé sur les rôles (`USER`, `ADMIN`)
- **Page "Non autorisé"** pour les accès refusés

---

##  Architecture

```
src/main/java/com/jee/bdccensetspringmvc/
├── BdccEnsetSpringMvcApplication.java   # Point d'entrée Spring Boot
├── entities/
│   └── Product.java                     # Entité JPA (id, name, price, quantity)
├── repository/
│   └── ProductRepository.java           # Repository Spring Data JPA
├── web/
│   └── ProductController.java           # Contrôleur MVC (routes HTTP)
└── sec/
    └── SecurityConfig.java              # Configuration Spring Security

src/main/resources/
├── application.properties               # Configuration (BDD, port)
└── templates/
    ├── layout1.html                     # Template de mise en page principal
    ├── products.html                    # Liste des produits
    ├── new-product.html                 # Formulaire d'ajout
    ├── login.html                       # Page de connexion
    └── notAuthorized.html               # Page accès refusé
```

---

##  Routes disponibles

| Méthode | URL | Rôle requis | Description |
|---------|-----|-------------|-------------|
| `GET` | `/` | Authentifié | Redirige vers `/user/index` |
| `GET` | `/user/index` | `USER` | Liste des produits |
| `GET` | `/admin/newProduct` | `ADMIN` | Formulaire d'ajout |
| `POST` | `/admin/saveProduct` | `ADMIN` | Enregistrer un produit |
| `POST` | `/admin/delete` | `ADMIN` | Supprimer un produit |
| `GET` | `/login` | Public | Page de connexion |
| `GET` | `/notAuthorized` | Public | Page accès refusé |

---

##  Comptes utilisateurs (In-Memory)

| Identifiant | Mot de passe | Rôles |
|-------------|-------------|-------|
| `user1` | `1234` | `USER` |
| `user2` | `1234` | `USER` |
| `admin` | `1234` | `USER`, `ADMIN` |

>  Ces comptes sont définis en mémoire dans `SecurityConfig.java` à des fins de démonstration.

---

##  Prérequis

- **Java 21**
- **Maven 3.8+**
- **MySQL** (port `3307` par défaut dans la config)

---

##  Lancer le projet

### 1. Créer la base de données MySQL

```sql
CREATE DATABASE products_db;
```

### 2. Configurer `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/products_db
spring.datasource.username=root
spring.datasource.password=      # Mettre votre mot de passe MySQL ici
spring.jpa.hibernate.ddl-auto=create
server.port=8084
```

>  Si vous utilisez MySQL sur le port par défaut (`3306`), modifiez `3307` en conséquence.

### 3. Compiler et démarrer

```bash
./mvnw spring-boot:run
```

L'application sera accessible sur : **http://localhost:8084**

---

##  Technologies utilisées

| Technologie | Version | Rôle |
|-------------|---------|------|
| Spring Boot | 3.4.5 | Framework principal |
| Spring MVC | — | Couche web (contrôleurs) |
| Spring Security | 6.x | Authentification & autorisation |
| Spring Data JPA | — | Accès base de données |
| Thymeleaf | — | Moteur de templates |
| Thymeleaf Layout Dialect | — | Mise en page partagée |
| Bootstrap | 5.3.5 | Interface utilisateur (via WebJars) |
| Lombok | 1.18.38 | Réduction du code boilerplate |
| MySQL | — | Base de données principale |
| H2 | — | Base de données embarquée (dev) |
| Java | 21 | Langage |

---

##  Validation des données

L'entité `Product` est validée avec **Jakarta Validation** :

- `name` : non vide, entre 3 et 50 caractères
- `price` : ≥ 0
- `quantity` : ≥ 1

---

##  Contexte pédagogique

Ce projet est réalisé dans le cadre du cours **Architecture JEE et Middlewate** à l'**École Normale Supérieure de l'Enseignement Technique (ENSET)**. Il illustre les concepts fondamentaux de l'architecture **Spring MVC** : contrôleurs, vues Thymeleaf, persistance JPA et sécurité.
