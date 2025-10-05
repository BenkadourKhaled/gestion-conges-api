package com.agence.conges.controller;

import com.agence.conges.dto.response.DashboardStatsResponse;
import com.agence.conges.service.impl.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Dashboard", description = "Statistiques et indicateurs de performance")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER_RH')")
    @Operation(summary = "Statistiques générales", 
               description = "Récupère toutes les statistiques et KPI du système")
    public ResponseEntity<DashboardStatsResponse> getStatistics() {
        return ResponseEntity.ok(dashboardService.getStatistics());
    }
}
