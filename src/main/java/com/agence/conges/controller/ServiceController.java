package com.agence.conges.controller;

import com.agence.conges.dto.request.ServiceRequest;
import com.agence.conges.dto.response.ServiceResponse;
import com.agence.conges.service.impl.ServiceService;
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
@RequestMapping("/services")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Services", description = "Gestion des services")
public class ServiceController {

    private final ServiceService serviceService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Créer un service", description = "Crée un nouveau service rattaché à une sous-direction")
    public ResponseEntity<ServiceResponse> creerService(@Valid @RequestBody ServiceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceService.creerService(request));
    }

    @GetMapping
    @Operation(summary = "Liste des services", description = "Récupère la liste paginée de tous les services")
    public ResponseEntity<Page<ServiceResponse>> getAllServices(
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(serviceService.getAllServices(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détails d'un service", description = "Récupère les détails d'un service par son ID")
    public ResponseEntity<ServiceResponse> getServiceById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceService.getServiceById(id));
    }

    @GetMapping("/sous-direction/{sousDirectionId}")
    @Operation(summary = "Services par sous-direction", description = "Récupère tous les services d'une sous-direction")
    public ResponseEntity<List<ServiceResponse>> getServicesBySousDirection(@PathVariable Long sousDirectionId) {
        return ResponseEntity.ok(serviceService.getServicesBySousDirection(sousDirectionId));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des services", description = "Recherche des services par nom ou code")
    public ResponseEntity<Page<ServiceResponse>> searchServices(
            @RequestParam String query,
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(serviceService.searchServices(query, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Modifier un service", description = "Modifie les informations d'un service")
    public ResponseEntity<ServiceResponse> modifierService(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequest request) {
        return ResponseEntity.ok(serviceService.modifierService(id, request));
    }

    @PatchMapping("/{id}/desactiver")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Désactiver un service", description = "Désactive un service sans le supprimer")
    public ResponseEntity<Void> desactiverService(@PathVariable Long id) {
        serviceService.desactiverService(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un service", description = "Supprime définitivement un service")
    public ResponseEntity<Void> supprimerService(@PathVariable Long id) {
        serviceService.supprimerService(id);
        return ResponseEntity.noContent().build();
    }
}
