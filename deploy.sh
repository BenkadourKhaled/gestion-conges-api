#!/bin/bash

# Script de déploiement pour l'application Gestion des Congés
# Usage: ./deploy.sh [dev|prod]

set -e

ENV=${1:-dev}
echo "=========================================="
echo "Déploiement de l'application en mode: $ENV"
echo "=========================================="

# Couleurs pour les messages
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Fonction pour afficher les messages
log_info() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

log_warn() {
    echo -e "${YELLOW}[WARN]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Vérifier si Java est installé
if ! command -v java &> /dev/null; then
    log_error "Java n'est pas installé. Veuillez installer Java 17 ou supérieur."
    exit 1
fi

# Vérifier si Maven est installé
if ! command -v mvn &> /dev/null; then
    log_error "Maven n'est pas installé. Veuillez installer Maven 3.8 ou supérieur."
    exit 1
fi

# Nettoyage
log_info "Nettoyage des anciens builds..."
mvn clean

# Compilation
log_info "Compilation de l'application..."
if [ "$ENV" == "prod" ]; then
    mvn package -DskipTests -Pprod
else
    mvn package -DskipTests
fi

# Vérifier si le JAR a été créé
if [ ! -f "target/gestion-conges-api-1.0.0.jar" ]; then
    log_error "Le fichier JAR n'a pas été créé. La compilation a échoué."
    exit 1
fi

log_info "Compilation terminée avec succès !"

# Déploiement selon l'environnement
if [ "$ENV" == "prod" ]; then
    log_info "Déploiement en production avec Docker..."
    
    # Arrêter les conteneurs existants
    docker-compose down
    
    # Construire et démarrer les nouveaux conteneurs
    docker-compose up --build -d
    
    log_info "Attente du démarrage des services..."
    sleep 10
    
    # Vérifier l'état des conteneurs
    docker-compose ps
    
    log_info "Application déployée avec succès en production !"
    log_info "Accès API: http://localhost:8080/api"
    log_info "Accès Swagger: http://localhost:8080/api/swagger-ui.html"
    log_info "Accès PgAdmin: http://localhost:5050"
    
else
    log_info "Démarrage de l'application en mode développement..."
    
    # Démarrer l'application avec le profil dev
    java -jar -Dspring.profiles.active=dev target/gestion-conges-api-1.0.0.jar &
    
    APP_PID=$!
    echo $APP_PID > app.pid
    
    log_info "Application démarrée avec PID: $APP_PID"
    log_info "Pour arrêter l'application: kill $APP_PID ou ./stop.sh"
    log_info "Accès API: http://localhost:8080/api"
    log_info "Accès Swagger: http://localhost:8080/api/swagger-ui.html"
    log_info "Console H2: http://localhost:8080/api/h2-console"
fi

echo "=========================================="
log_info "Déploiement terminé !"
echo "=========================================="
