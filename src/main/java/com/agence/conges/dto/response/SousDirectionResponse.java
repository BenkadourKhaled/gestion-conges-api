package com.agence.conges.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse contenant les informations d'une sous-direction")
public class SousDirectionResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Nom de la sous-direction", example = "Direction des Ressources Humaines")
    private String nom;

    @Schema(description = "Libellé complet", example = "Sous-Direction de la Gestion des Ressources Humaines")
    private String libelle;

    @Schema(description = "Code unique", example = "SD-RH")
    private String code;

    @Schema(description = "Statut actif", example = "true")
    private Boolean active;

    @Schema(description = "Nombre de services", example = "5")
    private Integer nombreServices;

    @Schema(description = "Nombre d'employés", example = "25")
    private Integer nombreEmployes;

    @Schema(description = "Date de création")
    private LocalDateTime createdAt;

    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;
}
