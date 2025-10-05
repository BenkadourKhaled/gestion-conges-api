package com.agence.conges.dto.response;

import com.agence.conges.entity.DemandeConge;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse contenant les informations d'une demande de congé")
public class DemandeCongeResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Informations de l'employé")
    private EmployeSimpleResponse employe;

    @Schema(description = "Date de début du congé", example = "2024-07-01")
    private LocalDate dateDebut;

    @Schema(description = "Date de fin du congé", example = "2024-07-15")
    private LocalDate dateFin;

    @Schema(description = "Nombre de jours", example = "15.0")
    private BigDecimal nombreJours;

    @Schema(description = "Statut de la demande", example = "EN_ATTENTE")
    private DemandeConge.StatutDemande statut;

    @Schema(description = "Motif de la demande")
    private String motif;

    @Schema(description = "Commentaire de validation")
    private String commentaireValidation;

    @Schema(description = "Date de validation")
    private LocalDateTime dateValidation;

    @Schema(description = "Validateur")
    private EmployeSimpleResponse validateur;

    @Schema(description = "Historiques de congés utilisés")
    private List<HistoriqueSimpleResponse> historiquesUtilises;

    @Schema(description = "Date de création")
    private LocalDateTime createdAt;

    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EmployeSimpleResponse {
        private Long id;
        private String matricule;
        private String nomComplet;
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HistoriqueSimpleResponse {
        private Long id;
        private Integer anneeConge;
        private BigDecimal nombreJoursUtilises;
    }
}
