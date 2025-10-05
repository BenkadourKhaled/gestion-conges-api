package com.agence.conges.service.impl;

import com.agence.conges.dto.response.DashboardStatsResponse;
import com.agence.conges.entity.DemandeConge;
import com.agence.conges.entity.Employe;
import com.agence.conges.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final EmployeRepository employeRepository;
    private final SousDirectionRepository sousDirectionRepository;
    private final ServiceRepository serviceRepository;
    private final DemandeCongeRepository demandeCongeRepository;
    private final EligibiliteICARepository eligibiliteICARepository;

    public DashboardStatsResponse getStatistics() {
        DashboardStatsResponse stats = new DashboardStatsResponse();

        // Statistiques de base
        stats.setTotalEmployes(employeRepository.countActiveEmployes());
        stats.setTotalSousDirections(sousDirectionRepository.count());
        stats.setTotalServices(serviceRepository.count());

        // Demandes de congés
        stats.setDemandesEnAttente(demandeCongeRepository.countByStatut(DemandeConge.StatutDemande.EN_ATTENTE));
        stats.setDemandesApprouveesCeMois(demandeCongeRepository.countByStatutThisMonth(DemandeConge.StatutDemande.APPROUVEE));

        // Éligibilité ICA
        Integer currentYear = Year.now().getValue();
        stats.setEmployesEligiblesICA(eligibiliteICARepository.countEligibleByAnnee(currentYear));

        // Total des jours de congés pris cette année
        BigDecimal totalJours = demandeCongeRepository.getTotalJoursThisYear();
        stats.setTotalJoursCongesPris(totalJours);

        // Moyenne de jours par employé
        if (stats.getTotalEmployes() > 0) {
            BigDecimal moyenne = totalJours.divide(
                    BigDecimal.valueOf(stats.getTotalEmployes()), 
                    2, 
                    RoundingMode.HALF_UP
            );
            stats.setMoyenneJoursParEmploye(moyenne);
        } else {
            stats.setMoyenneJoursParEmploye(BigDecimal.ZERO);
        }

        // Répartition des demandes par statut
        Map<String, Long> repartitionStatut = new HashMap<>();
        List<Object[]> statutCounts = demandeCongeRepository.countByStatutGrouped();
        for (Object[] row : statutCounts) {
            DemandeConge.StatutDemande statut = (DemandeConge.StatutDemande) row[0];
            Long count = (Long) row[1];
            repartitionStatut.put(statut.name(), count);
        }
        stats.setRepartitionParStatut(repartitionStatut);

        // Répartition des employés par rôle
        Map<String, Long> repartitionRole = new HashMap<>();
        for (Employe.Role role : Employe.Role.values()) {
            Long count = employeRepository.countByRole(role);
            repartitionRole.put(role.name(), count);
        }
        stats.setRepartitionParRole(repartitionRole);

        return stats;
    }
}
