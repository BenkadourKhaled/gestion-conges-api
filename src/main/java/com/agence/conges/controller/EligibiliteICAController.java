package com.agence.conges.controller;

import com.agence.conges.dto.response.EligibiliteICAResponse;
import com.agence.conges.service.impl.EligibiliteICAService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eligibilites-ica")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Éligibilité ICA", description = "Gestion et calcul de l'éligibilité à la prime ICA")
public class EligibiliteICAController {

    private final EligibiliteICAService eligibiliteICAService;

    @PostMapping("/calcul/employe/{employeId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Calculer éligibilité pour un employé", 
               description = "Calcule l'éligibilité ICA d'un employé pour une année donnée")
    public ResponseEntity<EligibiliteICAResponse> calculerEligibilite(
            @PathVariable Long employeId,
            @RequestParam(required = false) Integer annee) {
        return ResponseEntity.ok(eligibiliteICAService.calculerEligibilite(employeId, annee));
    }

    @PostMapping("/calcul/tous")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Calculer éligibilité pour tous", 
               description = "Calcule l'éligibilité ICA pour tous les employés actifs")
    public ResponseEntity<List<EligibiliteICAResponse>> calculerEligibilitePourTous(
            @RequestParam(required = false) Integer annee) {
        return ResponseEntity.ok(eligibiliteICAService.calculerEligibilitePourTous(annee));
    }

    @GetMapping("/employe/{employeId}/annee/{annee}")
    @Operation(summary = "Éligibilité par employé et année", 
               description = "Récupère l'éligibilité ICA d'un employé pour une année spécifique")
    public ResponseEntity<EligibiliteICAResponse> getEligibiliteByEmployeAndAnnee(
            @PathVariable Long employeId,
            @PathVariable Integer annee) {
        return ResponseEntity.ok(eligibiliteICAService.getEligibiliteByEmployeAndAnnee(employeId, annee));
    }

    @GetMapping("/employe/{employeId}")
    @Operation(summary = "Historique d'éligibilité", 
               description = "Récupère l'historique complet d'éligibilité ICA d'un employé")
    public ResponseEntity<List<EligibiliteICAResponse>> getEligibilitesByEmploye(@PathVariable Long employeId) {
        return ResponseEntity.ok(eligibiliteICAService.getEligibilitesByEmploye(employeId));
    }

    @GetMapping("/eligibles")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Liste des employés éligibles", 
               description = "Récupère la liste paginée des employés éligibles à la prime ICA")
    public ResponseEntity<Page<EligibiliteICAResponse>> getEligibilitesEligibles(
            @RequestParam(required = false) Integer annee,
            @PageableDefault(size = 20, sort = "dateCalcul", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(eligibiliteICAService.getEligibilitesEligibles(annee, pageable));
    }

    @GetMapping("/count-eligibles")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Nombre d'employés éligibles", 
               description = "Compte le nombre d'employés éligibles pour une année")
    public ResponseEntity<Long> countEligibles(@RequestParam(required = false) Integer annee) {
        return ResponseEntity.ok(eligibiliteICAService.countEligibles(annee));
    }

    @PatchMapping("/{id}/notifier")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Marquer comme notifié", 
               description = "Marque une éligibilité comme ayant été notifiée à l'employé")
    public ResponseEntity<Void> marquerCommeNotifie(@PathVariable Long id) {
        eligibiliteICAService.marquerCommeNotifie(id);
        return ResponseEntity.noContent().build();
    }
}
