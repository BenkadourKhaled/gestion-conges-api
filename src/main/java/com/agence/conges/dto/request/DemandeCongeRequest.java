package com.agence.conges.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requête pour créer une demande de congé")
public class DemandeCongeRequest {

    @NotNull(message = "La date de début est obligatoire")
    @Schema(description = "Date de début du congé", example = "2024-07-01")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    @Schema(description = "Date de fin du congé", example = "2024-07-15")
    private LocalDate dateFin;

    @Schema(description = "Motif de la demande de congé", example = "Congés annuels")
    private String motif;
}
