package com.agence.conges.service.impl;

import com.agence.conges.dto.response.HistoriqueCongeResponse;
import com.agence.conges.entity.Employe;
import com.agence.conges.entity.HistoriqueConge;
import com.agence.conges.exception.BusinessException;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.repository.EmployeRepository;
import com.agence.conges.repository.HistoriqueCongeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class HistoriqueCongeService {

    private final HistoriqueCongeRepository historiqueCongeRepository;
    private final EmployeRepository employeRepository;
    private final ModelMapper modelMapper;

    private static final BigDecimal JOURS_PAR_MOIS = BigDecimal.valueOf(2.5);
    private static final BigDecimal JOURS_ANNUELS = BigDecimal.valueOf(30);
    private static final int MOIS_OUVERTURE = 7; // Juillet

    public HistoriqueCongeResponse initialiserHistoriqueAnnuel(Long employeId, Integer annee) {
        // Vérifier que l'employé existe
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + employeId));

        // Vérifier si l'historique existe déjà pour cette année
        if (historiqueCongeRepository.existsByEmployeIdAndAnneeConge(employeId, annee)) {
            throw new BusinessException("Un historique existe déjà pour l'employé " + employeId + " et l'année " + annee);
        }

        // Calculer le nombre de jours en fonction de la date de recrutement
        BigDecimal nombreJours = calculerJoursDisponibles(employe.getDateRecrutement(), annee);

        // Créer l'historique
        HistoriqueConge historique = new HistoriqueConge();
        historique.setEmploye(employe);
        historique.setAnneeConge(annee);
        historique.setNombreJoursInitial(nombreJours);
        historique.setNombreJoursRestants(nombreJours);
        historique.setNombreJoursUtilises(BigDecimal.ZERO);
        historique.setExpire(false);

        historique = historiqueCongeRepository.save(historique);

        return modelMapper.map(historique, HistoriqueCongeResponse.class);
    }

    public void initialiserHistoriquesAnnuelsPourTous(Integer annee) {
        List<Employe> employes = employeRepository.findByActiveTrue();

        for (Employe employe : employes) {
            if (!historiqueCongeRepository.existsByEmployeIdAndAnneeConge(employe.getId(), annee)) {
                initialiserHistoriqueAnnuel(employe.getId(), annee);
            }
        }
    }

    @Transactional(readOnly = true)
    public List<HistoriqueCongeResponse> getHistoriquesEmploye(Long employeId) {
        return historiqueCongeRepository.findByEmployeIdOrderByAnneeCongeDesc(employeId)
                .stream()
                .map(h -> modelMapper.map(h, HistoriqueCongeResponse.class))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public HistoriqueCongeResponse getHistoriqueByEmployeAndAnnee(Long employeId, Integer annee) {
        HistoriqueConge historique = historiqueCongeRepository.findByEmployeIdAndAnneeConge(employeId, annee)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun historique trouvé pour l'employé " + employeId + " et l'année " + annee
                ));

        return modelMapper.map(historique, HistoriqueCongeResponse.class);
    }

    @Transactional(readOnly = true)
    public BigDecimal getSoldeTotal(Long employeId) {
        return historiqueCongeRepository.getTotalJoursRestants(employeId);
    }

    @Transactional(readOnly = true)
    public List<HistoriqueCongeResponse> getHistoriquesDisponibles(Long employeId) {
        return historiqueCongeRepository.findAvailableByEmployeId(employeId)
                .stream()
                .map(h -> modelMapper.map(h, HistoriqueCongeResponse.class))
                .collect(Collectors.toList());
    }

    public void expirerHistoriquesAnciens() {
        List<HistoriqueConge> historiquesExpires = historiqueCongeRepository.findExpiredHistoriques();

        for (HistoriqueConge historique : historiquesExpires) {
            historique.setExpire(true);
            historiqueCongeRepository.save(historique);
        }
    }

    public HistoriqueCongeResponse ajouterJours(Long historiqueId, BigDecimal jours, String motif) {
        HistoriqueConge historique = historiqueCongeRepository.findById(historiqueId)
                .orElseThrow(() -> new ResourceNotFoundException("Historique introuvable avec l'ID: " + historiqueId));

        if (jours.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Le nombre de jours doit être positif");
        }

        historique.setNombreJoursInitial(historique.getNombreJoursInitial().add(jours));
        historique.setNombreJoursRestants(historique.getNombreJoursRestants().add(jours));

        historique = historiqueCongeRepository.save(historique);

        return modelMapper.map(historique, HistoriqueCongeResponse.class);
    }

    // Méthode utilitaire pour calculer les jours disponibles
    private BigDecimal calculerJoursDisponibles(LocalDate dateRecrutement, Integer annee) {
        LocalDate debutAnnee = LocalDate.of(annee, 1, 1);
        LocalDate debutPeriode = LocalDate.of(annee, MOIS_OUVERTURE, 1);

        // Si recruté après le début de l'année, calculer au prorata
        if (dateRecrutement.getYear() == annee && dateRecrutement.isAfter(debutAnnee)) {
            int moisTravailles = 12 - dateRecrutement.getMonthValue() + 1;
            if (dateRecrutement.getMonthValue() >= MOIS_OUVERTURE) {
                moisTravailles = 12 - dateRecrutement.getMonthValue() + 1;
            } else {
                moisTravailles = 12;
            }
            return JOURS_PAR_MOIS.multiply(BigDecimal.valueOf(moisTravailles));
        }

        // Si recruté avant ou pendant l'année, 30 jours complets
        return JOURS_ANNUELS;
    }
}
