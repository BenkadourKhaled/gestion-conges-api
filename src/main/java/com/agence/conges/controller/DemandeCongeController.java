package com.agence.conges.controller;

import com.agence.conges.dto.request.DemandeCongeRequest;
import com.agence.conges.dto.request.ValidationDemandeRequest;
import com.agence.conges.dto.response.DemandeCongeResponse;
import com.agence.conges.entity.DemandeConge;
import com.agence.conges.service.impl.DemandeCongeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/demandes-conges")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Demandes de Congés", description = "Gestion des demandes de congés annuels")
public class DemandeCongeController {

    private final DemandeCongeService demandeCongeService;

    @PostMapping
    @Operation(summary = "Créer une demande de congé", description = "Permet à un employé de soumettre une demande de congé")
    public ResponseEntity<DemandeCongeResponse> creerDemande(@Valid @RequestBody DemandeCongeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(demandeCongeService.creerDemande(request));
    }

    @GetMapping("/mes-demandes")
    @Operation(summary = "Mes demandes", description = "Récupère toutes les demandes de l'employé connecté")
    public ResponseEntity<Page<DemandeCongeResponse>> getMesDemandes(
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(demandeCongeService.getMesDemandes(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détails d'une demande", description = "Récupère les détails d'une demande de congé")
    public ResponseEntity<DemandeCongeResponse> getDemandeById(@PathVariable Long id) {
        return ResponseEntity.ok(demandeCongeService.getDemandeById(id));
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Demandes par statut", description = "Récupère toutes les demandes avec un statut donné")
    public ResponseEntity<Page<DemandeCongeResponse>> getDemandesByStatut(
            @PathVariable DemandeConge.StatutDemande statut,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(demandeCongeService.getDemandesByStatut(statut, pageable));
    }

    @PutMapping("/{id}/valider")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Valider une demande", description = "Approuve ou rejette une demande de congé")
    public ResponseEntity<DemandeCongeResponse> validerDemande(
            @PathVariable Long id,
            @Valid @RequestBody ValidationDemandeRequest request) {
        return ResponseEntity.ok(demandeCongeService.validerDemande(id, request));
    }

    @DeleteMapping("/{id}/annuler")
    @Operation(summary = "Annuler une demande", description = "Annule une demande de congé")
    public ResponseEntity<Void> annulerDemande(@PathVariable Long id) {
        demandeCongeService.annulerDemande(id);
        return ResponseEntity.noContent().build();
    }
}
