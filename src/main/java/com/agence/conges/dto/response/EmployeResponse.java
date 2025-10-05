package com.agence.conges.dto.response;

import com.agence.conges.entity.Employe;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse contenant les informations d'un employé")
public class EmployeResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Matricule", example = "EMP-2024-001")
    private String matricule;

    @Schema(description = "Nom de famille", example = "Benali")
    private String nom;

    @Schema(description = "Prénom", example = "Ahmed")
    private String prenom;

    @Schema(description = "Nom complet", example = "Ahmed Benali")
    private String nomComplet;

    @Schema(description = "Email", example = "ahmed.benali@agence.dz")
    private String email;

    @Schema(description = "Date de naissance", example = "1990-05-15")
    private LocalDate dateNaissance;

    @Schema(description = "Date de recrutement", example = "2020-01-10")
    private LocalDate dateRecrutement;

    @Schema(description = "Service")
    private ServiceSimpleResponse service;

    @Schema(description = "Sous-direction")
    private SousDirectionSimpleResponse sousDirection;

    @Schema(description = "Rôle", example = "EMPLOYEE_RH")
    private Employe.Role role;

    @Schema(description = "Statut actif", example = "true")
    private Boolean active;

    @Schema(description = "Date de création")
    private LocalDateTime createdAt;

    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ServiceSimpleResponse {
        private Long id;
        private String nom;
        private String code;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SousDirectionSimpleResponse {
        private Long id;
        private String nom;
        private String code;
    }
}
