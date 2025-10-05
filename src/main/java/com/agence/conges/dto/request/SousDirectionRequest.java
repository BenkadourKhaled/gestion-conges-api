package com.agence.conges.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requête pour créer ou modifier une sous-direction")
public class SousDirectionRequest {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Schema(description = "Nom de la sous-direction", example = "Direction des Ressources Humaines")
    private String nom;

    @NotBlank(message = "Le libellé est obligatoire")
    @Size(min = 2, max = 200, message = "Le libellé doit contenir entre 2 et 200 caractères")
    @Schema(description = "Libellé complet", example = "Sous-Direction de la Gestion des Ressources Humaines")
    private String libelle;

    @NotBlank(message = "Le code est obligatoire")
    @Size(min = 2, max = 20, message = "Le code doit contenir entre 2 et 20 caractères")
    @Schema(description = "Code unique de la sous-direction", example = "SD-RH")
    private String code;
}
