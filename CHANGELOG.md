# Changelog

Tous les changements notables de ce projet seront documentés dans ce fichier.

Le format est basé sur [Keep a Changelog](https://keepachangelog.com/fr/1.0.0/),
et ce projet adhère au [Semantic Versioning](https://semver.org/lang/fr/).

## [1.0.0] - 2024-12-XX

### Ajouté

#### Fonctionnalités Core
- ✅ Système d'authentification complet avec JWT
- ✅ Gestion des employés avec 3 rôles (ADMIN, MANAGER_RH, EMPLOYEE_RH)
- ✅ CRUD complet pour Sous-Directions et Services
- ✅ Gestion hiérarchique organisationnelle

#### Gestion des Congés
- ✅ Création de demandes de congés avec validation métier
- ✅ Calcul automatique des jours ouvrables
- ✅ Validation/Rejet des demandes par managers
- ✅ Annulation de demandes avec restitution des jours
- ✅ Gestion du cumul des congés sur plusieurs années
- ✅ Historiques de congés par employé et par année

#### Éligibilité ICA
- ✅ Calcul automatique de l'éligibilité à la prime ICA
- ✅ Suivi des jours consommés vs requis (30 jours)
- ✅ Historique complet d'éligibilité
- ✅ Système de notification

#### Dashboard et Statistiques
- ✅ Indicateurs de performance (KPI)
- ✅ Statistiques en temps réel
- ✅ Répartition par statut et rôle
- ✅ Compteurs et totaux

#### Technique
- ✅ Architecture en couches (Controller → Service → Repository)
- ✅ DTOs séparés pour requêtes et réponses
- ✅ Mapping automatique avec ModelMapper
- ✅ Validation des données avec Bean Validation
- ✅ Gestion globale des exceptions
- ✅ Pagination et tri pour toutes les listes
- ✅ Documentation API avec Swagger/OpenAPI
- ✅ Sécurité robuste avec Spring Security
- ✅ Queries optimisées avec JPQL
- ✅ Transactions gérées correctement
- ✅ Tests unitaires

#### DevOps
- ✅ Configuration Docker et Docker Compose
- ✅ Scripts de déploiement automatisés
- ✅ Profils d'environnement (dev, prod)
- ✅ Configuration externalisée
- ✅ Logs structurés

#### Documentation
- ✅ README complet avec guide d'installation
- ✅ Guide de démarrage rapide
- ✅ Documentation d'architecture
- ✅ Collection Postman pour tests
- ✅ Données de test SQL
- ✅ Exemples d'utilisation

### Règles Métier Implémentées
- 2.5 jours de congés par mois (30 jours/an)
- Période d'ouverture des congés à partir de juillet
- Gestion automatique du cumul des années précédentes
- Vérification des conflits de dates
- Calcul automatique des jours ouvrables (exclut weekends)
- Éligibilité ICA basée sur 30 jours consommés

### Sécurité
- Authentification JWT avec tokens sécurisés
- Hashage des mots de passe avec BCrypt
- Contrôle d'accès basé sur les rôles
- Protection CORS configurée
- Validation des entrées utilisateur

### Base de Données
- Modèle relationnel normalisé
- Contraintes d'intégrité
- Index pour optimisation
- Support de PostgreSQL et H2

### API REST
- 40+ endpoints REST
- Réponses JSON standardisées
- Codes HTTP appropriés
- Gestion des erreurs cohérente

## [Unreleased]

### À Venir
- [ ] Notifications par email
- [ ] Export PDF des demandes
- [ ] Calendrier visuel des congés
- [ ] Workflow d'approbation multiple
- [ ] Rapports personnalisables
- [ ] Intégration LDAP
- [ ] Application mobile

## Notes de Version

### Breaking Changes
Aucun (première version)

### Dépréciations
Aucune (première version)

### Correctifs de Sécurité
Aucun (première version)

### Migrations
- Script SQL d'initialisation fourni
- Schéma créé automatiquement par Hibernate

## Compatibilité

### Versions Supportées
- Java: 17+
- Spring Boot: 3.2.0
- PostgreSQL: 14+
- Maven: 3.8+

### Navigateurs (Swagger UI)
- Chrome 90+
- Firefox 88+
- Safari 14+
- Edge 90+

## Support
Pour toute question ou problème, consulter:
- Documentation: README.md
- Architecture: ARCHITECTURE.md
- Guide rapide: QUICK_START.md
- Email: support@agence.dz

---

**Légende**
- ✅ Implémenté et testé
- 🚧 En cours de développement
- 📝 Planifié
- ❌ Annulé ou reporté
