package com.agence.conges.service.impl;

import com.agence.conges.dto.request.DemandeCongeRequest;
import com.agence.conges.dto.request.ValidationDemandeRequest;
import com.agence.conges.dto.response.DemandeCongeResponse;
import com.agence.conges.entity.DemandeConge;
import com.agence.conges.entity.Employe;
import com.agence.conges.entity.HistoriqueConge;
import com.agence.conges.exception.BusinessException;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.mapper.DemandeCongeMapper;
import com.agence.conges.repository.DemandeCongeRepository;
import com.agence.conges.repository.EmployeRepository;
import com.agence.conges.repository.HistoriqueCongeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DemandeCongeService {

    private final DemandeCongeRepository demandeCongeRepository;
    private final EmployeRepository employeRepository;
    private final HistoriqueCongeRepository historiqueCongeRepository;
    private final DemandeCongeMapper demandeCongeMapper;

    public DemandeCongeResponse creerDemande(DemandeCongeRequest request) {
        Employe employe = getCurrentEmploye();

        // Validations métier
        validateDates(request.getDateDebut(), request.getDateFin());
        validateNoConflict(employe.getId(), request.getDateDebut(), request.getDateFin(), null);

        // Calculer le nombre de jours ouvrables
        BigDecimal nombreJours = calculateWorkingDays(request.getDateDebut(), request.getDateFin());

        // Vérifier la disponibilité des congés
        BigDecimal joursDisponibles = historiqueCongeRepository.getTotalJoursRestants(employe.getId());
        if (joursDisponibles.compareTo(nombreJours) < 0) {
            throw new BusinessException("Solde de congés insuffisant. Disponible: " + joursDisponibles + " jours");
        }

        // Créer la demande
        DemandeConge demande = new DemandeConge();
        demande.setEmploye(employe);
        demande.setDateDebut(request.getDateDebut());
        demande.setDateFin(request.getDateFin());
        demande.setNombreJours(nombreJours);
        demande.setMotif(request.getMotif());
        demande.setStatut(DemandeConge.StatutDemande.EN_ATTENTE);

        demande = demandeCongeRepository.save(demande);

        return demandeCongeMapper.toResponse(demande);
    }

    public DemandeCongeResponse validerDemande(Long demandeId, ValidationDemandeRequest request) {
        DemandeConge demande = demandeCongeRepository.findById(demandeId)
                .orElseThrow(() -> new ResourceNotFoundException("Demande introuvable avec l'ID: " + demandeId));

        if (!demande.peutEtreModifiee()) {
            throw new BusinessException("Cette demande a déjà été traitée");
        }

        Employe validateur = getCurrentEmploye();

        if (request.getApprouver()) {
            approuverDemande(demande, validateur, request.getCommentaire());
        } else {
            rejeterDemande(demande, validateur, request.getCommentaire());
        }

        demande = demandeCongeRepository.save(demande);

        return demandeCongeMapper.toResponse(demande);
    }

    private void approuverDemande(DemandeConge demande, Employe validateur, String commentaire) {
        // Récupérer les historiques disponibles triés par année (ancien au récent)
        List<HistoriqueConge> historiquesDisponibles = historiqueCongeRepository
                .findAvailableByEmployeId(demande.getEmploye().getId());

        BigDecimal joursRestants = demande.getNombreJours();
        List<HistoriqueConge> historiquesUtilises = new ArrayList<>();

        // Déduire les jours des historiques disponibles
        for (HistoriqueConge historique : historiquesDisponibles) {
            if (joursRestants.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }

            BigDecimal joursADeduire = joursRestants.min(historique.getNombreJoursRestants());
            historique.deduireJours(joursADeduire);
            historiquesUtilises.add(historique);

            joursRestants = joursRestants.subtract(joursADeduire);
        }

        if (joursRestants.compareTo(BigDecimal.ZERO) > 0) {
            throw new BusinessException("Solde de congés insuffisant pour approuver cette demande");
        }

        demande.setHistoriquesUtilises(historiquesUtilises);
        demande.approuver(validateur, commentaire);
    }

    private void rejeterDemande(DemandeConge demande, Employe validateur, String commentaire) {
        demande.rejeter(validateur, commentaire);
    }

    public void annulerDemande(Long demandeId) {
        DemandeConge demande = demandeCongeRepository.findById(demandeId)
                .orElseThrow(() -> new ResourceNotFoundException("Demande introuvable avec l'ID: " + demandeId));

        Employe currentEmploye = getCurrentEmploye();

        // Vérifier les permissions
        if (!demande.getEmploye().getId().equals(currentEmploye.getId()) && 
            !currentEmploye.hasRole(Employe.Role.ADMIN, Employe.Role.MANAGER_RH)) {
            throw new BusinessException("Vous n'êtes pas autorisé à annuler cette demande");
        }

        if (!demande.peutEtreAnnulee()) {
            throw new BusinessException("Cette demande ne peut pas être annulée");
        }

        // Si la demande était approuvée, restituer les jours
        if (demande.getStatut() == DemandeConge.StatutDemande.APPROUVEE) {
            for (HistoriqueConge historique : demande.getHistoriquesUtilises()) {
                BigDecimal joursARestituer = demande.getNombreJours()
                        .min(historique.getNombreJoursUtilises());
                historique.restituerJours(joursARestituer);
            }
        }

        demande.annuler();
        demandeCongeRepository.save(demande);
    }

    @Transactional(readOnly = true)
    public Page<DemandeCongeResponse> getMesDemandes(Pageable pageable) {
        Employe employe = getCurrentEmploye();
        return demandeCongeRepository.findByEmployeId(employe.getId(), pageable)
                .map(demandeCongeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<DemandeCongeResponse> getDemandesByStatut(DemandeConge.StatutDemande statut, Pageable pageable) {
        return demandeCongeRepository.findByStatut(statut, pageable)
                .map(demandeCongeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public DemandeCongeResponse getDemandeById(Long id) {
        DemandeConge demande = demandeCongeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande introuvable avec l'ID: " + id));
        return demandeCongeMapper.toResponse(demande);
    }

    // Méthodes utilitaires
    private void validateDates(LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut.isAfter(dateFin)) {
            throw new BusinessException("La date de début doit être antérieure à la date de fin");
        }

        if (dateDebut.isBefore(LocalDate.now())) {
            throw new BusinessException("La date de début ne peut pas être dans le passé");
        }

        // Vérifier que la période de congés commence à partir de juillet
        if (dateDebut.getMonthValue() < 7 && dateDebut.getYear() == LocalDate.now().getYear()) {
            throw new BusinessException("Les congés annuels ne sont disponibles qu'à partir de juillet");
        }
    }

    private void validateNoConflict(Long employeId, LocalDate dateDebut, LocalDate dateFin, Long excludeDemandeId) {
        List<DemandeConge> conflictingDemandes = demandeCongeRepository
                .findConflictingDemandes(employeId, dateDebut, dateFin);

        if (excludeDemandeId != null) {
            conflictingDemandes.removeIf(d -> d.getId().equals(excludeDemandeId));
        }

        if (!conflictingDemandes.isEmpty()) {
            throw new BusinessException("Une demande de congé existe déjà pour cette période");
        }
    }

    private BigDecimal calculateWorkingDays(LocalDate startDate, LocalDate endDate) {
        long totalDays = 0;
        LocalDate date = startDate;

        while (!date.isAfter(endDate)) {
            if (date.getDayOfWeek() != DayOfWeek.SATURDAY && date.getDayOfWeek() != DayOfWeek.SUNDAY) {
                totalDays++;
            }
            date = date.plusDays(1);
        }

        return BigDecimal.valueOf(totalDays);
    }

    private Employe getCurrentEmploye() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (Employe) authentication.getPrincipal();
    }
}
