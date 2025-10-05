package com.agence.conges.controller;

import com.agence.conges.dto.response.HistoriqueCongeResponse;
import com.agence.conges.service.impl.HistoriqueCongeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/historiques-conges")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Historiques Congés", description = "Gestion des historiques de congés annuels")
public class HistoriqueCongeController {

    private final HistoriqueCongeService historiqueCongeService;

    @PostMapping("/initialiser/employe/{employeId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Initialiser historique pour un employé", 
               description = "Initialise l'historique de congés d'un employé pour une année donnée")
    public ResponseEntity<HistoriqueCongeResponse> initialiserHistorique(
            @PathVariable Long employeId,
            @RequestParam Integer annee) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(historiqueCongeService.initialiserHistoriqueAnnuel(employeId, annee));
    }

    @PostMapping("/initialiser/tous")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Initialiser historiques pour tous", 
               description = "Initialise les historiques de congés pour tous les employés actifs")
    public ResponseEntity<Void> initialiserHistoriquesPourTous(@RequestParam Integer annee) {
        historiqueCongeService.initialiserHistoriquesAnnuelsPourTous(annee);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/employe/{employeId}")
    @Operation(summary = "Historiques d'un employé", 
               description = "Récupère tous les historiques de congés d'un employé")
    public ResponseEntity<List<HistoriqueCongeResponse>> getHistoriquesEmploye(@PathVariable Long employeId) {
        return ResponseEntity.ok(historiqueCongeService.getHistoriquesEmploye(employeId));
    }

    @GetMapping("/employe/{employeId}/annee/{annee}")
    @Operation(summary = "Historique par année", 
               description = "Récupère l'historique de congés d'un employé pour une année spécifique")
    public ResponseEntity<HistoriqueCongeResponse> getHistoriqueByEmployeAndAnnee(
            @PathVariable Long employeId,
            @PathVariable Integer annee) {
        return ResponseEntity.ok(historiqueCongeService.getHistoriqueByEmployeAndAnnee(employeId, annee));
    }

    @GetMapping("/employe/{employeId}/solde")
    @Operation(summary = "Solde total de congés", 
               description = "Récupère le solde total de jours de congés disponibles pour un employé")
    public ResponseEntity<BigDecimal> getSoldeTotal(@PathVariable Long employeId) {
        return ResponseEntity.ok(historiqueCongeService.getSoldeTotal(employeId));
    }

    @GetMapping("/employe/{employeId}/disponibles")
    @Operation(summary = "Historiques disponibles", 
               description = "Récupère les historiques de congés disponibles (non expirés) pour un employé")
    public ResponseEntity<List<HistoriqueCongeResponse>> getHistoriquesDisponibles(@PathVariable Long employeId) {
        return ResponseEntity.ok(historiqueCongeService.getHistoriquesDisponibles(employeId));
    }

    @PostMapping("/expirer")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Expirer les anciens historiques", 
               description = "Marque comme expirés les historiques de congés dont la date d'expiration est dépassée")
    public ResponseEntity<Void> expirerHistoriquesAnciens() {
        historiqueCongeService.expirerHistoriquesAnciens();
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{historiqueId}/ajouter-jours")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Ajouter des jours", 
               description = "Ajoute des jours de congés à un historique existant")
    public ResponseEntity<HistoriqueCongeResponse> ajouterJours(
            @PathVariable Long historiqueId,
            @RequestParam BigDecimal jours,
            @RequestParam(required = false) String motif) {
        return ResponseEntity.ok(historiqueCongeService.ajouterJours(historiqueId, jours, motif));
    }
}
