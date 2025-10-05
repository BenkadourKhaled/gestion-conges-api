# Architecture et Choix Techniques

## Vue d'ensemble

L'API Gestion des Congés est construite avec une architecture en couches (layered architecture) suivant les principes SOLID et les meilleures pratiques Spring Boot.

## Architecture en Couches

```
┌─────────────────────────────────────────────┐
│           Presentation Layer                │
│         (REST Controllers)                  │
├─────────────────────────────────────────────┤
│           Service Layer                     │
│         (Business Logic)                    │
├─────────────────────────────────────────────┤
│           Persistence Layer                 │
│      (Repositories + Entities)              │
├─────────────────────────────────────────────┤
│           Database                          │
│         (PostgreSQL)                        │
└─────────────────────────────────────────────┘
```

## Composants Principaux

### 1. Controllers (Couche Présentation)
**Responsabilité**: Gérer les requêtes HTTP et les réponses

- Validation des données entrantes avec Bean Validation
- Documentation automatique avec Swagger/OpenAPI
- Gestion des autorisations avec Spring Security
- Conversion des DTOs vers/depuis les entités

**Exemples**:
- `AuthController`: Authentification
- `EmployeController`: Gestion des employés
- `DemandeCongeController`: Gestion des demandes de congés

### 2. Services (Couche Métier)
**Responsabilité**: Implémenter la logique métier

- Validation métier complexe
- Orchestration des transactions
- Gestion des règles métier
- Calculs et algorithmes métier

**Exemples**:
- `DemandeCongeService`: Logique de création et validation des demandes
- `EligibiliteICAService`: Calcul de l'éligibilité à la prime
- `HistoriqueCongeService`: Gestion des soldes de congés

### 3. Repositories (Couche Persistance)
**Responsabilité**: Accès aux données

- Requêtes JPQL personnalisées
- Méthodes de recherche dérivées
- Optimisation des requêtes avec fetch joins
- Gestion des transactions

### 4. Entities (Modèle de Données)
**Responsabilité**: Représenter les données métier

- Annotations JPA pour le mapping
- Relations entre entités
- Validation au niveau entité
- Méthodes utilitaires

### 5. DTOs (Data Transfer Objects)
**Responsabilité**: Transférer les données entre couches

- **Request DTOs**: Données entrantes
- **Response DTOs**: Données sortantes
- Séparation claire entre le modèle de domaine et l'API

### 6. Mappers
**Responsabilité**: Conversion entités ↔ DTOs

- Utilisation de ModelMapper
- Configuration personnalisée si nécessaire
- Logique de mapping métier

## Choix Techniques et Justifications

### Spring Boot 3.2.0
✅ **Pourquoi?**
- Framework mature et bien documenté
- Excellent écosystème
- Configuration par convention
- Facilite le développement rapide

### Spring Security + JWT
✅ **Pourquoi?**
- Sécurité robuste et éprouvée
- JWT pour stateless authentication
- Contrôle d'accès basé sur les rôles
- Facilement extensible

**Configuration**:
- Token JWT avec expiration configurable
- Refresh tokens pour sessions longues
- Rôles hiérarchiques (ADMIN > MANAGER_RH > EMPLOYEE_RH)

### PostgreSQL
✅ **Pourquoi?**
- Base de données relationnelle robuste
- Support excellent des transactions ACID
- Performance pour les requêtes complexes
- Open source et gratuit

### ModelMapper
✅ **Pourquoi?**
- Réduction du code boilerplate
- Mapping automatique avec configuration
- Performance acceptable
- Maintenance simplifiée

**Alternative considérée**: MapStruct (plus performant mais nécessite génération de code)

### Bean Validation (Jakarta)
✅ **Pourquoi?**
- Validation déclarative
- Réutilisable entre couches
- Messages d'erreur personnalisables
- Standard Java

### SpringDoc OpenAPI
✅ **Pourquoi?**
- Documentation API automatique
- Interface Swagger UI intégrée
- Support des schémas de sécurité
- Génération de clients API

## Patterns et Principes Appliqués

### 1. Repository Pattern
- Abstraction de la couche d'accès aux données
- Facilite les tests unitaires
- Changement de base de données transparent

### 2. Service Layer Pattern
- Séparation de la logique métier
- Transactions gérées au niveau service
- Réutilisabilité du code métier

### 3. DTO Pattern
- Protection du modèle de domaine
- Contrôle de l'exposition des données
- Versioning de l'API facilité

### 4. Dependency Injection
- Couplage faible entre composants
- Tests unitaires simplifiés
- Configuration flexible

### 5. SOLID Principles

**S - Single Responsibility**
- Chaque classe a une seule responsabilité
- Services métier focalisés

**O - Open/Closed**
- Extensible via interfaces
- Fermé aux modifications directes

**L - Liskov Substitution**
- Utilisation d'interfaces et abstractions
- Implémentations interchangeables

**I - Interface Segregation**
- Interfaces spécifiques et ciblées
- Pas de méthodes inutiles

**D - Dependency Inversion**
- Dépendance sur les abstractions
- Injection de dépendances

## Gestion des Transactions

### Stratégie
- `@Transactional` au niveau service
- Read-only pour les opérations de lecture
- Propagation REQUIRED par défaut
- Rollback sur RuntimeException

### Exemple
```java
@Transactional
public DemandeCongeResponse validerDemande(Long id, ValidationDemandeRequest request) {
    // La transaction englobe toutes les opérations
    // Rollback automatique en cas d'exception
}

@Transactional(readOnly = true)
public Page<DemandeCongeResponse> getMesDemandes(Pageable pageable) {
    // Optimisation pour les lectures
}
```

## Gestion des Exceptions

### Hiérarchie
```
RuntimeException
├── ResourceNotFoundException (404)
├── DuplicateResourceException (409)
└── BusinessException (400)
```

### Global Exception Handler
- Gestion centralisée avec `@RestControllerAdvice`
- Réponses JSON cohérentes
- Messages d'erreur localisés
- Stack traces masquées en production

## Sécurité

### Authentification
1. Login avec email/password
2. Validation des credentials
3. Génération du token JWT
4. Retour du token au client

### Autorisation
- Contrôle d'accès basé sur les rôles
- Annotations `@PreAuthorize`
- Vérification au niveau méthode

### Protection
- CORS configuré
- CSRF désactivé (API stateless)
- Mots de passe hashés avec BCrypt
- Headers de sécurité

## Performance

### Optimisations
1. **Pagination**: Toutes les listes sont paginées
2. **Fetch Joins**: Éviter le problème N+1
3. **Lazy Loading**: Chargement à la demande
4. **Connection Pool**: HikariCP pour PostgreSQL
5. **Caching**: Potentiel pour les données statiques

### Monitoring
- Actuator endpoints pour métriques
- Logs structurés
- Health checks

## Tests

### Stratégie de Test
```
Tests Unitaires
├── Services (logique métier)
├── Mappers (conversions)
└── Utilitaires

Tests d'Intégration
├── Controllers (REST API)
├── Repositories (accès données)
└── Security (authentification)
```

### Outils
- JUnit 5
- Mockito
- Spring Boot Test
- H2 pour tests

## Déploiement

### Options

**1. Développement**
- H2 en mémoire
- Profil `dev`
- Hot reload

**2. Production**
- PostgreSQL
- Docker + Docker Compose
- Profil `prod`
- Load balancing possible

### CI/CD (Recommandations)
```
1. Build → Maven
2. Tests → JUnit + Jacoco
3. Quality → SonarQube
4. Package → Docker Image
5. Deploy → Kubernetes/Docker Swarm
```

## Évolutions Futures

### Court Terme
- [ ] Notifications par email
- [ ] Export PDF des demandes
- [ ] Calendrier des congés
- [ ] Statistiques avancées

### Moyen Terme
- [ ] Workflow d'approbation multiple
- [ ] Intégration avec annuaire LDAP
- [ ] Application mobile
- [ ] Rapports personnalisables

### Long Terme
- [ ] Machine Learning pour prédictions
- [ ] Intégration avec système de paie
- [ ] API GraphQL
- [ ] Microservices si nécessaire

## Maintenance

### Bonnes Pratiques
- Code reviews systématiques
- Documentation à jour
- Tests automatisés
- Monitoring continu
- Logs centralisés

### Versioning
- Semantic Versioning (MAJOR.MINOR.PATCH)
- Changelog maintenu
- Migrations de base de données versionnées

## Ressources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [JWT.io](https://jwt.io/)
- [OpenAPI Specification](https://swagger.io/specification/)
