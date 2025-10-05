package com.agence.conges.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse contenant l'éligibilité ICA d'un employé")
public class EligibiliteICAResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Année", example = "2024")
    private Integer annee;

    @Schema(description = "Éligible à la prime ICA", example = "true")
    private Boolean eligible;

    @Schema(description = "Jours consommés", example = "30.0")
    private BigDecimal joursConsommes;

    @Schema(description = "Jours requis", example = "30.0")
    private BigDecimal joursRequis;

    @Schema(description = "Motif d'inéligibilité")
    private String motifIneligibilite;

    @Schema(description = "Date de calcul")
    private LocalDateTime dateCalcul;

    @Schema(description = "Notifié", example = "false")
    private Boolean notifie;

    @Schema(description = "Date de notification")
    private LocalDateTime dateNotification;
}
