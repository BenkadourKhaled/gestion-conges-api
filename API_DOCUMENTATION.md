# Documentation des APIs

## Vue d'ensemble

L'API Gestion des Congés expose des endpoints REST pour gérer les congés annuels d'une agence de sécurité sociale.

**Base URL**: `http://localhost:8080/api`

**Format des données**: JSON

**Authentification**: Bearer JWT Token

## Authentification

### POST /auth/login

Authentifie un utilisateur et retourne un token JWT.

**Requête**:
```json
{
  "email": "admin@agence.dz",
  "password": "Password123!"
}
```

**Réponse 200**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "user": {
    "id": 1,
    "matricule": "ADMIN-001",
    "nomComplet": "Ahmed Benali",
    "email": "admin@agence.dz",
    "role": "ADMIN"
  }
}
```

**Utilisation du token**:
```bash
Authorization: Bearer <token>
```

## Endpoints Principaux

### Sous-Directions

#### GET /sous-directions
Liste toutes les sous-directions (paginé)

**Paramètres**:
- `page`: Numéro de page (défaut: 0)
- `size`: Taille de la page (défaut: 20)
- `sort`: Champ de tri (défaut: nom)

**Réponse 200**:
```json
{
  "content": [
    {
      "id": 1,
      "nom": "Direction RH",
      "libelle": "Sous-Direction de la Gestion des Ressources Humaines",
      "code": "SD-RH",
      "active": true,
      "nombreServices": 2,
      "nombreEmployes": 5,
      "createdAt": "2024-01-01T10:00:00",
      "updatedAt": "2024-01-01T10:00:00"
    }
  ],
  "pageable": {...},
  "totalElements": 1,
  "totalPages": 1
}
```

#### POST /sous-directions
Crée une nouvelle sous-direction (ADMIN uniquement)

**Requête**:
```json
{
  "nom": "Direction Technique",
  "libelle": "Sous-Direction des Services Techniques",
  "code": "SD-TECH"
}
```

**Réponse 201**: Objet SousDirection créé

#### GET /sous-directions/{id}
Récupère une sous-direction par ID

**Réponse 200**: Objet SousDirection

#### PUT /sous-directions/{id}
Modifie une sous-direction (ADMIN uniquement)

#### DELETE /sous-directions/{id}
Supprime une sous-direction (ADMIN uniquement)

### Services

#### GET /services
Liste tous les services (paginé)

#### POST /services
Crée un nouveau service (ADMIN uniquement)

**Requête**:
```json
{
  "nom": "Service Maintenance",
  "code": "SRV-MAINT",
  "sousDirectionId": 1
}
```

#### GET /services/sous-direction/{sousDirectionId}
Liste les services d'une sous-direction

### Employés

#### POST /employes
Crée un employé (ADMIN/MANAGER_RH)

**Requête**:
```json
{
  "matricule": "EMP-2024-001",
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@agence.dz",
  "password": "Password123!",
  "dateNaissance": "1990-01-15",
  "dateRecrutement": "2020-06-01",
  "serviceId": 1,
  "role": "EMPLOYEE_RH"
}
```

**Réponse 201**:
```json
{
  "id": 10,
  "matricule": "EMP-2024-001",
  "nom": "Dupont",
  "prenom": "Jean",
  "nomComplet": "Jean Dupont",
  "email": "jean.dupont@agence.dz",
  "dateNaissance": "1990-01-15",
  "dateRecrutement": "2020-06-01",
  "service": {
    "id": 1,
    "nom": "Service Paie",
    "code": "SRV-PAIE"
  },
  "role": "EMPLOYEE_RH",
  "active": true
}
```

#### GET /employes
Liste tous les employés (paginé)

#### GET /employes/{id}
Détails d'un employé

#### GET /employes/search?query=nom
Recherche d'employés

#### GET /employes/service/{serviceId}
Employés d'un service

### Demandes de Congés

#### POST /demandes-conges
Crée une demande de congé

**Requête**:
```json
{
  "dateDebut": "2024-07-15",
  "dateFin": "2024-07-30",
  "motif": "Congés annuels"
}
```

**Réponse 201**:
```json
{
  "id": 1,
  "employe": {
    "id": 3,
    "matricule": "EMP-RH-001",
    "nomComplet": "Karim Amrani",
    "email": "employe@agence.dz"
  },
  "dateDebut": "2024-07-15",
  "dateFin": "2024-07-30",
  "nombreJours": 11.00,
  "statut": "EN_ATTENTE",
  "motif": "Congés annuels",
  "createdAt": "2024-06-15T09:00:00"
}
```

#### GET /demandes-conges/mes-demandes
Mes demandes de congés (paginé)

#### GET /demandes-conges/{id}
Détails d'une demande

#### GET /demandes-conges/statut/{statut}
Demandes par statut (ADMIN/MANAGER_RH)

Statuts possibles:
- `EN_ATTENTE`
- `APPROUVEE`
- `REJETEE`
- `ANNULEE`

#### PUT /demandes-conges/{id}/valider
Valide ou rejette une demande (ADMIN/MANAGER_RH)

**Requête**:
```json
{
  "approuver": true,
  "commentaire": "Demande approuvée"
}
```

#### DELETE /demandes-conges/{id}/annuler
Annule une demande

### Historiques de Congés

#### POST /historiques-conges/initialiser/employe/{employeId}
Initialise l'historique de congés pour une année

**Paramètres**:
- `annee`: Année du congé (ex: 2024)

#### GET /historiques-conges/employe/{employeId}
Tous les historiques d'un employé

**Réponse 200**:
```json
[
  {
    "id": 1,
    "anneeConge": 2024,
    "nombreJoursInitial": 30.00,
    "nombreJoursRestants": 15.00,
    "nombreJoursUtilises": 15.00,
    "expire": false,
    "createdAt": "2024-01-01T00:00:00"
  }
]
```

#### GET /historiques-conges/employe/{employeId}/annee/{annee}
Historique pour une année spécifique

#### GET /historiques-conges/employe/{employeId}/solde
Solde total de jours disponibles

**Réponse 200**: `45.00`

### Éligibilité ICA

#### POST /eligibilites-ica/calcul/employe/{employeId}
Calcule l'éligibilité ICA

**Paramètres**:
- `annee`: Année (optionnel, défaut: année courante)

**Réponse 200**:
```json
{
  "id": 1,
  "annee": 2024,
  "eligible": true,
  "joursConsommes": 30.00,
  "joursRequis": 30.00,
  "motifIneligibilite": null,
  "dateCalcul": "2024-12-31T10:00:00",
  "notifie": false
}
```

#### POST /eligibilites-ica/calcul/tous
Calcule pour tous les employés (ADMIN)

#### GET /eligibilites-ica/employe/{employeId}/annee/{annee}
Éligibilité pour un employé et une année

#### GET /eligibilites-ica/employe/{employeId}
Historique d'éligibilité d'un employé

#### GET /eligibilites-ica/eligibles
Liste des employés éligibles (paginé)

**Paramètres**:
- `annee`: Année (optionnel)

### Dashboard

#### GET /dashboard/stats
Statistiques globales (ADMIN/MANAGER_RH)

**Réponse 200**:
```json
{
  "totalEmployes": 150,
  "totalSousDirections": 5,
  "totalServices": 25,
  "demandesEnAttente": 12,
  "demandesApprouveesCeMois": 45,
  "employesEligiblesICA": 75,
  "totalJoursCongesPris": 3250.50,
  "moyenneJoursParEmploye": 21.67,
  "repartitionParStatut": {
    "EN_ATTENTE": 12,
    "APPROUVEE": 145,
    "REJETEE": 8,
    "ANNULEE": 3
  },
  "repartitionParRole": {
    "ADMIN": 2,
    "MANAGER_RH": 15,
    "EMPLOYEE_RH": 133
  }
}
```

## Codes de Statut HTTP

| Code | Signification | Utilisation |
|------|---------------|-------------|
| 200 | OK | Requête réussie |
| 201 | Created | Ressource créée |
| 204 | No Content | Suppression réussie |
| 400 | Bad Request | Validation échouée |
| 401 | Unauthorized | Non authentifié |
| 403 | Forbidden | Non autorisé |
| 404 | Not Found | Ressource introuvable |
| 409 | Conflict | Ressource dupliquée |
| 500 | Internal Server Error | Erreur serveur |

## Format des Erreurs

**Validation Error (400)**:
```json
{
  "status": 400,
  "message": "Erreur de validation",
  "timestamp": "2024-01-15T10:00:00",
  "path": "/api/employes",
  "errors": {
    "email": "L'email doit être valide",
    "matricule": "Le matricule est obligatoire"
  }
}
```

**Business Error (400)**:
```json
{
  "status": 400,
  "message": "Solde de congés insuffisant. Disponible: 10.0 jours",
  "timestamp": "2024-01-15T10:00:00",
  "path": "/api/demandes-conges"
}
```

**Resource Not Found (404)**:
```json
{
  "status": 404,
  "message": "Employé introuvable avec l'ID: 999",
  "timestamp": "2024-01-15T10:00:00",
  "path": "/api/employes/999"
}
```

## Pagination

Tous les endpoints retournant des listes supportent la pagination.

**Paramètres**:
- `page`: Numéro de page (0-based, défaut: 0)
- `size`: Taille de la page (défaut: 20, max: 100)
- `sort`: Champ(s) de tri avec direction (ex: `nom,asc` ou `createdAt,desc`)

**Exemple**:
```
GET /api/employes?page=0&size=10&sort=nom,asc
```

**Réponse**:
```json
{
  "content": [...],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10,
    "sort": {...}
  },
  "totalElements": 150,
  "totalPages": 15,
  "last": false,
  "first": true
}
```

## Tri

Format: `champ,direction`

**Exemples**:
- `?sort=nom,asc` - Tri par nom ascendant
- `?sort=createdAt,desc` - Tri par date de création descendant
- `?sort=nom,asc&sort=prenom,asc` - Tri multiple

## Filtrage

### Par Service
```
GET /api/employes/service/1
```

### Par Sous-Direction
```
GET /api/employes/sous-direction/1
```

### Recherche Textuelle
```
GET /api/employes/search?query=benali
```

### Par Statut
```
GET /api/demandes-conges/statut/EN_ATTENTE
```

## Rate Limiting

| Endpoint | Limite |
|----------|--------|
| /auth/login | 5 req/min |
| /api/** (autres) | 100 req/min |

**Header de réponse**:
```
X-RateLimit-Limit: 100
X-RateLimit-Remaining: 95
X-RateLimit-Reset: 1609459200
```

## Exemples Complets

### Workflow Création d'une Demande de Congé

```bash
# 1. Se connecter
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"employe@agence.dz","password":"Password123!"}'

# Réponse: {"token":"eyJ...","type":"Bearer",...}

# 2. Vérifier le solde
curl -X GET http://localhost:8080/api/historiques-conges/employe/3/solde \
  -H "Authorization: Bearer eyJ..."

# Réponse: 45.00

# 3. Créer la demande
curl -X POST http://localhost:8080/api/demandes-conges \
  -H "Authorization: Bearer eyJ..." \
  -H "Content-Type: application/json" \
  -d '{
    "dateDebut":"2024-07-15",
    "dateFin":"2024-07-30",
    "motif":"Congés annuels"
  }'

# 4. Valider (en tant que manager)
curl -X PUT http://localhost:8080/api/demandes-conges/1/valider \
  -H "Authorization: Bearer <manager_token>" \
  -H "Content-Type: application/json" \
  -d '{
    "approuver":true,
    "commentaire":"Approuvé"
  }'
```

## Documentation Interactive

Swagger UI disponible à: http://localhost:8080/api/swagger-ui.html

OpenAPI JSON disponible à: http://localhost:8080/api/v3/api-docs

## Support

Pour toute question sur l'API:
- Documentation: README.md
- Email: support@agence.dz
- Issues: GitHub Repository
