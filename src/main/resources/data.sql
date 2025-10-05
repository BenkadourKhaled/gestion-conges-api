-- Script d'initialisation de la base de données Gestion des Congés

-- ===================================
-- 1. SOUS-DIRECTIONS
-- ===================================
INSERT INTO sous_directions (id, nom, libelle, code, active, created_at, updated_at) VALUES
(1, 'Direction RH', 'Sous-Direction de la Gestion des Ressources Humaines', 'SD-RH', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Direction Financière', 'Sous-Direction de la Gestion Financière', 'SD-FIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Direction IT', 'Sous-Direction des Systèmes d''Information', 'SD-IT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Direction Prestations', 'Sous-Direction de la Gestion des Prestations', 'SD-PREST', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ===================================
-- 2. SERVICES
-- ===================================
INSERT INTO services (id, nom, code, sous_direction_id, active, created_at, updated_at) VALUES
(1, 'Service Paie', 'SRV-PAIE', 1, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Service Recrutement', 'SRV-RECR', 1, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Service Comptabilité', 'SRV-COMPTA', 2, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Service Budget', 'SRV-BUDG', 2, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'Service Développement', 'SRV-DEV', 3, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'Service Support', 'SRV-SUPP', 3, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'Service Retraite', 'SRV-RET', 4, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ===================================
-- 3. EMPLOYÉS
-- Note: Les mots de passe sont encodés en BCrypt
-- Mot de passe en clair pour tous: "Password123!"
-- ===================================

-- Admin principal
INSERT INTO employes (id, matricule, nom, prenom, email, password, date_naissance, date_recrutement, 
                      service_id, sous_direction_id, role, active, account_non_expired, 
                      account_non_locked, credentials_non_expired, enabled, created_at, updated_at) VALUES
(1, 'ADMIN-001', 'Benali', 'Ahmed', 'admin@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1980-05-15', '2010-01-10', NULL, 1, 'ADMIN', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Manager RH
INSERT INTO employes (id, matricule, nom, prenom, email, password, date_naissance, date_recrutement, 
                      service_id, sous_direction_id, role, active, account_non_expired, 
                      account_non_locked, credentials_non_expired, enabled, created_at, updated_at) VALUES
(2, 'MGR-RH-001', 'Khelifi', 'Fatima', 'manager@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1985-08-20', '2015-03-15', 1, 1, 'MANAGER_RH', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Employé RH Service Paie
INSERT INTO employes (id, matricule, nom, prenom, email, password, date_naissance, date_recrutement, 
                      service_id, sous_direction_id, role, active, account_non_expired, 
                      account_non_locked, credentials_non_expired, enabled, created_at, updated_at) VALUES
(3, 'EMP-RH-001', 'Amrani', 'Karim', 'employe@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1990-12-10', '2018-06-01', 1, NULL, 'EMPLOYEE_RH', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Autres employés
INSERT INTO employes (id, matricule, nom, prenom, email, password, date_naissance, date_recrutement, 
                      service_id, sous_direction_id, role, active, account_non_expired, 
                      account_non_locked, credentials_non_expired, enabled, created_at, updated_at) VALUES
(4, 'EMP-RH-002', 'Bouzid', 'Samira', 'samira.bouzid@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1988-03-25', '2017-09-12', 2, NULL, 'EMPLOYEE_RH', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),

(5, 'EMP-FIN-001', 'Mansouri', 'Rachid', 'rachid.mansouri@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1987-07-18', '2016-04-20', 3, NULL, 'EMPLOYEE_RH', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),

(6, 'EMP-IT-001', 'Hamidi', 'Yacine', 'yacine.hamidi@agence.dz', 
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 '1992-11-08', '2019-01-15', 5, NULL, 'EMPLOYEE_RH', true, true, true, true, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ===================================
-- 4. HISTORIQUES DE CONGÉS
-- ===================================

-- Historique 2024 pour employé 3 (Karim) - 30 jours
INSERT INTO historiques_conges (id, employe_id, annee_conge, nombre_jours_initial, nombre_jours_restants, 
                                nombre_jours_utilises, expire, date_expiration, created_at, updated_at) VALUES
(1, 3, 2024, 30.00, 30.00, 0.00, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Historique 2023 pour employé 3 (cumul) - 15 jours restants
INSERT INTO historiques_conges (id, employe_id, annee_conge, nombre_jours_initial, nombre_jours_restants, 
                                nombre_jours_utilises, expire, date_expiration, created_at, updated_at) VALUES
(2, 3, 2023, 30.00, 15.00, 15.00, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Historique 2024 pour employé 4 (Samira)
INSERT INTO historiques_conges (id, employe_id, annee_conge, nombre_jours_initial, nombre_jours_restants, 
                                nombre_jours_utilises, expire, date_expiration, created_at, updated_at) VALUES
(3, 4, 2024, 30.00, 20.00, 10.00, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Historique 2024 pour employé 5 (Rachid)
INSERT INTO historiques_conges (id, employe_id, annee_conge, nombre_jours_initial, nombre_jours_restants, 
                                nombre_jours_utilises, expire, date_expiration, created_at, updated_at) VALUES
(4, 5, 2024, 30.00, 25.00, 5.00, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Historique 2024 pour employé 6 (Yacine)
INSERT INTO historiques_conges (id, employe_id, annee_conge, nombre_jours_initial, nombre_jours_restants, 
                                nombre_jours_utilises, expire, date_expiration, created_at, updated_at) VALUES
(5, 6, 2024, 30.00, 30.00, 0.00, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ===================================
-- 5. DEMANDES DE CONGÉS (Exemples)
-- ===================================

-- Demande approuvée pour employé 4
INSERT INTO demandes_conges (id, employe_id, date_debut, date_fin, nombre_jours, statut, motif, 
                             commentaire_validation, date_validation, validateur_id, created_at, updated_at) VALUES
(1, 4, '2024-07-15', '2024-07-25', 10.00, 'APPROUVEE', 'Congés annuels été', 
 'Approuvé', '2024-07-10 10:00:00', 2, '2024-07-01 09:00:00', '2024-07-10 10:00:00');

-- Demande en attente pour employé 3
INSERT INTO demandes_conges (id, employe_id, date_debut, date_fin, nombre_jours, statut, motif, 
                             commentaire_validation, date_validation, validateur_id, created_at, updated_at) VALUES
(2, 3, '2024-12-20', '2025-01-05', 15.00, 'EN_ATTENTE', 'Congés de fin d''année', 
 NULL, NULL, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Demande rejetée pour employé 5
INSERT INTO demandes_conges (id, employe_id, date_debut, date_fin, nombre_jours, statut, motif, 
                             commentaire_validation, date_validation, validateur_id, created_at, updated_at) VALUES
(3, 5, '2024-08-01', '2024-08-05', 5.00, 'REJETEE', 'Congés urgents', 
 'Période de forte activité', '2024-07-28 14:30:00', 2, '2024-07-25 16:00:00', '2024-07-28 14:30:00');

-- ===================================
-- 6. ÉLIGIBILITÉS ICA
-- ===================================

-- Employé 4 - Éligible (a consommé plus de 30 jours)
INSERT INTO eligibilites_ica (id, employe_id, annee, eligible, jours_consommes, jours_requis, 
                              motif_ineligibilite, date_calcul, notifie, date_notification, 
                              created_at, updated_at) VALUES
(1, 4, 2024, true, 30.00, 30.00, NULL, CURRENT_TIMESTAMP, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Employé 3 - Non éligible (n'a pas encore consommé 30 jours)
INSERT INTO eligibilites_ica (id, employe_id, annee, eligible, jours_consommes, jours_requis, 
                              motif_ineligibilite, date_calcul, notifie, date_notification, 
                              created_at, updated_at) VALUES
(2, 3, 2024, false, 15.00, 30.00, 
 'L''employé n''a consommé que 15.00 jours sur les 30.00 requis. Il manque 15.00 jours.', 
 CURRENT_TIMESTAMP, false, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ===================================
-- Réinitialisation des séquences (PostgreSQL)
-- ===================================
SELECT setval('sous_directions_id_seq', (SELECT MAX(id) FROM sous_directions));
SELECT setval('services_id_seq', (SELECT MAX(id) FROM services));
SELECT setval('employes_id_seq', (SELECT MAX(id) FROM employes));
SELECT setval('historiques_conges_id_seq', (SELECT MAX(id) FROM historiques_conges));
SELECT setval('demandes_conges_id_seq', (SELECT MAX(id) FROM demandes_conges));
SELECT setval('eligibilites_ica_id_seq', (SELECT MAX(id) FROM eligibilites_ica));

SELECT * FROM employes;
-- ===================================
-- Fin du script
-- ===================================
