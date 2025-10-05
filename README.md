# API Gestion des Congés Annuels

## Description

API REST pour la gestion des congés annuels d'une agence de sécurité sociale, développée avec Spring Boot 3.2.0 et les meilleures pratiques.

## Fonctionnalités Principales

### 🏢 Gestion Organisationnelle
- Gestion des sous-directions et services
- Structure hiérarchique flexible
- Suivi des employés par service/sous-direction

### 👥 Gestion des Employés
- CRUD complet des employés
- Authentification sécurisée avec JWT
- Gestion des rôles (ADMIN, MANAGER_RH, EMPLOYEE_RH)
- Recherche et filtrage avancés

### 🏖️ Gestion des Congés
- Création et suivi des demandes de congés
- Validation/Rejet par les managers
- Calcul automatique des jours ouvrables
- Gestion du cumul des congés des années précédentes
- Vérification des conflits de dates

### 💰 Éligibilité ICA (Prime)
- Calcul automatique de l'éligibilité
- Suivi des jours consommés
- Notifications d'éligibilité
- Historique complet par employé

### 📊 Dashboard & Statistiques
- Indicateurs de performance (KPI)
- Statistiques en temps réel
- Répartition par statut et rôle

## Technologies Utilisées

- **Framework**: Spring Boot 3.2.0
- **Sécurité**: Spring Security + JWT (jjwt 0.12.3)
- **Base de données**: PostgreSQL (H2 pour les tests)
- **ORM**: Spring Data JPA / Hibernate
- **Mapping**: ModelMapper 3.2.0
- **Documentation**: SpringDoc OpenAPI 2.3.0
- **Validation**: Jakarta Bean Validation
- **Build**: Maven

## Architecture

```
src/main/java/com/agence/conges/
├── config/                 # Configurations (Security, ModelMapper, OpenAPI)
├── controller/             # Controllers REST
├── dto/
│   ├── request/           # DTOs de requête
│   └── response/          # DTOs de réponse
├── entity/                # Entités JPA
├── exception/             # Exceptions personnalisées
│   └── handler/           # Gestionnaire global d'exceptions
├── mapper/                # Mappers (Entity ↔ DTO)
├── repository/            # Repositories JPA
├── security/              # Composants de sécurité
│   └── jwt/              # Utilitaires JWT
└── service/
    └── impl/             # Implémentations des services métier
```

## Prérequis

- Java 17+
- Maven 3.8+
- PostgreSQL 14+
- Git

## Installation et Configuration

### 1. Cloner le projet

```bash
git clone <repository-url>
cd gestion-conges-api
```

### 2. Configuration de la base de données

Créer une base de données PostgreSQL:

```sql
CREATE DATABASE gestion_conges;
```

### 3. Configuration de l'application

Modifier `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/gestion_conges
    username: votre_username
    password: votre_password

jwt:
  secret: votre_secret_jwt_tres_long_et_securise
```

### 4. Compiler et lancer l'application

```bash
# Compiler
mvn clean install

# Lancer
mvn spring-boot:run
```

L'API sera accessible sur: `http://localhost:8080/api`

## Documentation API

Une fois l'application lancée, accéder à la documentation Swagger:

- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v3/api-docs

## Endpoints Principaux

### Authentification
- `POST /auth/login` - Connexion

### Employés
- `GET /employes` - Liste des employés
- `POST /employes` - Créer un employé (ADMIN/MANAGER)
- `GET /employes/{id}` - Détails d'un employé
- `PUT /employes/{id}` - Modifier un employé (ADMIN/MANAGER)
- `DELETE /employes/{id}` - Supprimer un employé (ADMIN)

### Demandes de Congés
- `POST /demandes-conges` - Créer une demande
- `GET /demandes-conges/mes-demandes` - Mes demandes
- `PUT /demandes-conges/{id}/valider` - Valider une demande (ADMIN/MANAGER)
- `DELETE /demandes-conges/{id}/annuler` - Annuler une demande

### Éligibilité ICA
- `POST /eligibilites-ica/calcul/employe/{employeId}` - Calculer éligibilité
- `GET /eligibilites-ica/eligibles` - Liste des éligibles
- `GET /eligibilites-ica/employe/{employeId}` - Historique d'éligibilité

### Dashboard
- `GET /dashboard/stats` - Statistiques générales (ADMIN/MANAGER)

## Règles Métier

### Congés Annuels
- **Droit**: 2.5 jours/mois = 30 jours/an
- **Période d'ouverture**: À partir de juillet
- **Cumul**: Gestion automatique des congés des années précédentes
- **Expiration**: Les congés non utilisés peuvent expirer selon la configuration

### Éligibilité ICA
- **Condition**: Consommation des 30 jours de congé annuel
- **Calcul automatique**: Service dédié au calcul de l'éligibilité
- **Notification**: Système de notification pour les employés éligibles

### Sécurité
- **Authentification**: JWT avec durée de validité configurable
- **Rôles**:
  - `ADMIN`: Accès complet
  - `MANAGER_RH`: Validation des demandes, gestion des employés
  - `EMPLOYEE_RH`: Consultation et création de demandes

## Tests

```bash
# Exécuter tous les tests
mvn test

# Exécuter les tests avec couverture
mvn clean test jacoco:report
```

## Données de Test

Pour initialiser avec des données de test, exécuter le script SQL fourni dans `src/main/resources/data.sql`

### Utilisateurs de test par défaut:

1. **Admin**
   - Email: admin@agence.dz
   - Password: Admin123!
   - Rôle: ADMIN

2. **Manager RH**
   - Email: manager@agence.dz
   - Password: Manager123!
   - Rôle: MANAGER_RH

3. **Employé RH**
   - Email: employe@agence.dz
   - Password: Employe123!
   - Rôle: EMPLOYEE_RH

## Structure de la Base de Données

### Entités Principales
- `sous_directions` - Sous-directions de l'agence
- `services` - Services rattachés aux sous-directions
- `employes` - Employés avec authentification
- `historiques_conges` - Historique des congés par année
- `demandes_conges` - Demandes de congés
- `eligibilites_ica` - Éligibilité à la prime ICA

## Bonnes Pratiques Implémentées

✅ Architecture en couches (Controller → Service → Repository)  
✅ DTOs séparés pour requêtes et réponses  
✅ Validation des données avec Bean Validation  
✅ Gestion centralisée des exceptions  
✅ Sécurité robuste avec JWT  
✅ Documentation complète avec Swagger/OpenAPI  
✅ Transactions gérées correctement  
✅ Pagination et tri pour toutes les listes  
✅ Queries optimisées (JPQL)  
✅ Mappers avec ModelMapper  
✅ Logs structurés  

## Support et Contribution

Pour toute question ou contribution:
- Email: support@agence.dz
- Documentation: Swagger UI

## Licence

Propriétaire - Agence de Sécurité Sociale
