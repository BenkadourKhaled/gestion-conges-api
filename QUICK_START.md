# Guide de Démarrage Rapide

## Option 1: Démarrage Rapide avec H2 (Base de données en mémoire)

### 1. Lancer l'application en mode développement

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 2. Accéder aux interfaces

- **API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **Console H2**: http://localhost:8080/api/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (laisser vide)

## Option 2: Démarrage avec PostgreSQL

### 1. Installer PostgreSQL

```bash
# Sur Ubuntu/Debian
sudo apt-get install postgresql postgresql-contrib

# Sur macOS avec Homebrew
brew install postgresql
```

### 2. Créer la base de données

```bash
# Se connecter à PostgreSQL
psql -U postgres

# Créer la base de données
CREATE DATABASE gestion_conges;

# Créer un utilisateur (optionnel)
CREATE USER gestion_user WITH PASSWORD 'gestion_pass';
GRANT ALL PRIVILEGES ON DATABASE gestion_conges TO gestion_user;
```

### 3. Configurer et lancer

```bash
# Modifier src/main/resources/application.yml avec vos credentials

# Lancer l'application
mvn spring-boot:run
```

## Premiers Pas

### 1. Se connecter

**Endpoint**: `POST /api/auth/login`

```json
{
  "email": "admin@agence.dz",
  "password": "Password123!"
}
```

**Réponse**:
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

### 2. Utiliser le token

Ajouter le header dans toutes les requêtes suivantes:
```
Authorization: Bearer <votre_token>
```

### 3. Créer une sous-direction

**Endpoint**: `POST /api/sous-directions`

```json
{
  "nom": "Direction Technique",
  "libelle": "Sous-Direction des Services Techniques",
  "code": "SD-TECH"
}
```

### 4. Créer un service

**Endpoint**: `POST /api/services`

```json
{
  "nom": "Service Maintenance",
  "code": "SRV-MAINT",
  "sousDirectionId": 1
}
```

### 5. Créer un employé

**Endpoint**: `POST /api/employes`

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

### 6. Créer une demande de congé

**Endpoint**: `POST /api/demandes-conges`

```json
{
  "dateDebut": "2024-07-15",
  "dateFin": "2024-07-30",
  "motif": "Congés annuels"
}
```

### 7. Consulter les statistiques

**Endpoint**: `GET /api/dashboard/stats`

## Exemples de Requêtes cURL

### Connexion
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@agence.dz",
    "password": "Password123!"
  }'
```

### Créer une demande de congé
```bash
curl -X POST http://localhost:8080/api/demandes-conges \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <votre_token>" \
  -d '{
    "dateDebut": "2024-07-15",
    "dateFin": "2024-07-30",
    "motif": "Congés annuels"
  }'
```

### Lister les demandes en attente
```bash
curl -X GET "http://localhost:8080/api/demandes-conges/statut/EN_ATTENTE?page=0&size=20" \
  -H "Authorization: Bearer <votre_token>"
```

## Comptes de Test Disponibles

| Rôle | Email | Password | Matricule |
|------|-------|----------|-----------|
| Admin | admin@agence.dz | Password123! | ADMIN-001 |
| Manager RH | manager@agence.dz | Password123! | MGR-RH-001 |
| Employé RH | employe@agence.dz | Password123! | EMP-RH-001 |

## Résolution de Problèmes

### Erreur de connexion à la base de données

Vérifier que PostgreSQL est lancé:
```bash
# Sur Linux
sudo systemctl status postgresql

# Sur macOS
brew services list
```

### Port déjà utilisé

Changer le port dans `application.yml`:
```yaml
server:
  port: 8081
```

### Problème de JWT

Vérifier que le secret JWT est configuré et suffisamment long (au moins 256 bits).

## Ressources Utiles

- **Documentation Swagger**: http://localhost:8080/api/swagger-ui.html
- **Logs**: `logs/gestion-conges.log`
- **Configuration**: `src/main/resources/application.yml`

## Support

Pour toute question, consulter:
- Le fichier README.md principal
- La documentation Swagger
- Les logs de l'application
