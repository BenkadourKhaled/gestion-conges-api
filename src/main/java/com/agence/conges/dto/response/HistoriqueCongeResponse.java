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
@Schema(description = "Réponse contenant l'historique des congés d'un employé")
public class HistoriqueCongeResponse {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Année du congé", example = "2024")
    private Integer anneeConge;

    @Schema(description = "Nombre de jours initial", example = "30.0")
    private BigDecimal nombreJoursInitial;

    @Schema(description = "Nombre de jours restants", example = "15.0")
    private BigDecimal nombreJoursRestants;

    @Schema(description = "Nombre de jours utilisés", example = "15.0")
    private BigDecimal nombreJoursUtilises;

    @Schema(description = "Expiré", example = "false")
    private Boolean expire;

    @Schema(description = "Date d'expiration")
    private LocalDateTime dateExpiration;

    @Schema(description = "Date de création")
    private LocalDateTime createdAt;
}
