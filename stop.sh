#!/bin/bash

# Script pour arrêter l'application Gestion des Congés

set -e

echo "=========================================="
echo "Arrêt de l'application..."
echo "=========================================="

# Couleurs
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m'

log_info() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Vérifier si l'application tourne avec Docker
if docker ps | grep -q "gestion-conges-app"; then
    log_info "Arrêt des conteneurs Docker..."
    docker-compose down
    log_info "Conteneurs arrêtés avec succès !"
fi

# Vérifier si l'application tourne en local
if [ -f "app.pid" ]; then
    PID=$(cat app.pid)
    if ps -p $PID > /dev/null 2>&1; then
        log_info "Arrêt de l'application (PID: $PID)..."
        kill $PID
        rm app.pid
        log_info "Application arrêtée avec succès !"
    else
        log_error "Le processus avec PID $PID n'existe pas."
        rm app.pid
    fi
else
    log_info "Aucune application en cours d'exécution trouvée."
fi

echo "=========================================="
log_info "Arrêt terminé !"
echo "=========================================="
