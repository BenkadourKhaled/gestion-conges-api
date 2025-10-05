package com.agence.conges.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requête pour créer ou modifier un service")
public class ServiceRequest {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Schema(description = "Nom du service", example = "Service Paie")
    private String nom;

    @NotBlank(message = "Le code est obligatoire")
    @Size(min = 2, max = 20, message = "Le code doit contenir entre 2 et 20 caractères")
    @Schema(description = "Code unique du service", example = "SRV-PAIE")
    private String code;

    @NotNull(message = "L'ID de la sous-direction est obligatoire")
    @Schema(description = "ID de la sous-direction parente", example = "1")
    private Long sousDirectionId;
}
