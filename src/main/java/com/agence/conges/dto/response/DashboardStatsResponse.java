package com.agence.conges.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Statistiques du dashboard")
public class DashboardStatsResponse {

    @Schema(description = "Nombre total d'employés", example = "150")
    private Long totalEmployes;

    @Schema(description = "Nombre de sous-directions", example = "5")
    private Long totalSousDirections;

    @Schema(description = "Nombre de services", example = "25")
    private Long totalServices;

    @Schema(description = "Nombre de demandes de congés en attente", example = "12")
    private Long demandesEnAttente;

    @Schema(description = "Nombre de demandes approuvées ce mois", example = "45")
    private Long demandesApprouveesCeMois;

    @Schema(description = "Nombre d'employés éligibles ICA cette année", example = "75")
    private Long employesEligiblesICA;

    @Schema(description = "Total de jours de congés pris cette année", example = "3250.5")
    private BigDecimal totalJoursCongesPris;

    @Schema(description = "Moyenne de jours de congés par employé", example = "21.67")
    private BigDecimal moyenneJoursParEmploye;

    @Schema(description = "Répartition des demandes par statut")
    private Map<String, Long> repartitionParStatut;

    @Schema(description = "Répartition des employés par rôle")
    private Map<String, Long> repartitionParRole;
}
