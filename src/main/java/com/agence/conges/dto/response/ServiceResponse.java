package com.agence.conges.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse contenant les informations d'un service")
public class ServiceResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Nom du service", example = "Service Paie")
    private String nom;

    @Schema(description = "Code unique", example = "SRV-PAIE")
    private String code;

    @Schema(description = "Informations de la sous-direction parente")
    private SousDirectionSimpleResponse sousDirection;

    @Schema(description = "Statut actif", example = "true")
    private Boolean active;

    @Schema(description = "Nombre d'employés", example = "10")
    private Integer nombreEmployes;

    @Schema(description = "Date de création")
    private LocalDateTime createdAt;

    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SousDirectionSimpleResponse {
        private Long id;
        private String nom;
        private String code;
    }
}
