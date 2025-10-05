package com.agence.conges.controller;

import com.agence.conges.dto.request.SousDirectionRequest;
import com.agence.conges.dto.response.SousDirectionResponse;
import com.agence.conges.service.impl.SousDirectionService;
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

import java.util.List;

@RestController
@RequestMapping("/sous-directions")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Sous-Directions", description = "Gestion des sous-directions")
public class SousDirectionController {

    private final SousDirectionService sousDirectionService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Créer une sous-direction", description = "Crée une nouvelle sous-direction")
    public ResponseEntity<SousDirectionResponse> creerSousDirection(@Valid @RequestBody SousDirectionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sousDirectionService.creerSousDirection(request));
    }

    @GetMapping
    @Operation(summary = "Liste des sous-directions", description = "Récupère la liste paginée de toutes les sous-directions")
    public ResponseEntity<Page<SousDirectionResponse>> getAllSousDirections(
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(sousDirectionService.getAllSousDirections(pageable));
    }

    @GetMapping("/actives")
    @Operation(summary = "Sous-directions actives", description = "Récupère toutes les sous-directions actives")
    public ResponseEntity<List<SousDirectionResponse>> getAllSousDirectionsActives() {
        return ResponseEntity.ok(sousDirectionService.getAllSousDirectionsActives());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détails d'une sous-direction", description = "Récupère les détails d'une sous-direction par son ID")
    public ResponseEntity<SousDirectionResponse> getSousDirectionById(@PathVariable Long id) {
        return ResponseEntity.ok(sousDirectionService.getSousDirectionById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des sous-directions", description = "Recherche des sous-directions par nom, code ou libellé")
    public ResponseEntity<Page<SousDirectionResponse>> searchSousDirections(
            @RequestParam String query,
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(sousDirectionService.searchSousDirections(query, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Modifier une sous-direction", description = "Modifie les informations d'une sous-direction")
    public ResponseEntity<SousDirectionResponse> modifierSousDirection(
            @PathVariable Long id,
            @Valid @RequestBody SousDirectionRequest request) {
        return ResponseEntity.ok(sousDirectionService.modifierSousDirection(id, request));
    }

    @PatchMapping("/{id}/desactiver")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Désactiver une sous-direction", description = "Désactive une sous-direction sans la supprimer")
    public ResponseEntity<Void> desactiverSousDirection(@PathVariable Long id) {
        sousDirectionService.desactiverSousDirection(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer une sous-direction", description = "Supprime définitivement une sous-direction")
    public ResponseEntity<Void> supprimerSousDirection(@PathVariable Long id) {
        sousDirectionService.supprimerSousDirection(id);
        return ResponseEntity.noContent().build();
    }
}
