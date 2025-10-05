package com.agence.conges.controller;

import com.agence.conges.dto.request.EmployeRequest;
import com.agence.conges.dto.response.EmployeResponse;
import com.agence.conges.service.impl.EmployeService;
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
@RequestMapping("/employes")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Employés", description = "Gestion des employés")
public class EmployeController {

    private final EmployeService employeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Créer un employé", description = "Crée un nouvel employé dans le système")
    public ResponseEntity<EmployeResponse> creerEmploye(@Valid @RequestBody EmployeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeService.creerEmploye(request));
    }

    @GetMapping
    @Operation(summary = "Liste des employés", description = "Récupère la liste paginée de tous les employés")
    public ResponseEntity<Page<EmployeResponse>> getAllEmployes(
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(employeService.getAllEmployes(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détails d'un employé", description = "Récupère les détails d'un employé par son ID")
    public ResponseEntity<EmployeResponse> getEmployeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeService.getEmployeById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des employés", description = "Recherche des employés par nom, prénom, matricule ou email")
    public ResponseEntity<Page<EmployeResponse>> searchEmployes(
            @RequestParam String query,
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(employeService.searchEmployes(query, pageable));
    }

    @GetMapping("/service/{serviceId}")
    @Operation(summary = "Employés par service", description = "Récupère tous les employés d'un service")
    public ResponseEntity<Page<EmployeResponse>> getEmployesByService(
            @PathVariable Long serviceId,
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(employeService.getEmployesByService(serviceId, pageable));
    }

    @GetMapping("/sous-direction/{sousDirectionId}")
    @Operation(summary = "Employés par sous-direction", description = "Récupère tous les employés d'une sous-direction")
    public ResponseEntity<Page<EmployeResponse>> getEmployesBySousDirection(
            @PathVariable Long sousDirectionId,
            @PageableDefault(size = 20, sort = "nom", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(employeService.getEmployesBySousDirection(sousDirectionId, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Modifier un employé", description = "Modifie les informations d'un employé")
    public ResponseEntity<EmployeResponse> modifierEmploye(
            @PathVariable Long id,
            @Valid @RequestBody EmployeRequest request) {
        return ResponseEntity.ok(employeService.modifierEmploye(id, request));
    }

    @PatchMapping("/{id}/desactiver")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Désactiver un employé", description = "Désactive un employé sans le supprimer")
    public ResponseEntity<Void> desactiverEmploye(@PathVariable Long id) {
        employeService.desactiverEmploye(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activer")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activer un employé", description = "Réactive un employé désactivé")
    public ResponseEntity<Void> activerEmploye(@PathVariable Long id) {
        employeService.activerEmploye(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un employé", description = "Supprime définitivement un employé")
    public ResponseEntity<Void> supprimerEmploye(@PathVariable Long id) {
        employeService.supprimerEmploye(id);
        return ResponseEntity.noContent().build();
    }
}
