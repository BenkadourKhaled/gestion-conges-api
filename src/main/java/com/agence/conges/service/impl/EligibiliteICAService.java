package com.agence.conges.service.impl;

import com.agence.conges.dto.response.EligibiliteICAResponse;
import com.agence.conges.entity.EligibiliteICA;
import com.agence.conges.entity.Employe;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.repository.DemandeCongeRepository;
import com.agence.conges.repository.EligibiliteICARepository;
import com.agence.conges.repository.EmployeRepository;
import com.agence.conges.repository.HistoriqueCongeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EligibiliteICAService {

    private final EligibiliteICARepository eligibiliteICARepository;
    private final DemandeCongeRepository demandeCongeRepository;
    private final HistoriqueCongeRepository historiqueCongeRepository;
    private final EmployeRepository employeRepository;
    private final ModelMapper modelMapper;

    private static final BigDecimal JOURS_REQUIS = BigDecimal.valueOf(30);

    public EligibiliteICAResponse calculerEligibilite(Long employeId, Integer annee) {
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + employeId));

        if (annee == null) {
            annee = Year.now().getValue();
        }

        // Vérifier si l'éligibilité existe déjà
        EligibiliteICA eligibilite = eligibiliteICARepository
                .findByEmployeIdAndAnnee(employeId, annee)
                .orElse(new EligibiliteICA());

        // Calculer les jours consommés pour l'année
        BigDecimal joursConsommes = demandeCongeRepository
                .getTotalJoursApprouvesForYear(employeId, annee);

        // Déterminer l'éligibilité
        boolean eligible = joursConsommes.compareTo(JOURS_REQUIS) >= 0;
        String motifIneligibilite = null;

        if (!eligible) {
            BigDecimal joursManquants = JOURS_REQUIS.subtract(joursConsommes);
            motifIneligibilite = String.format(
                    "L'employé n'a consommé que %s jours sur les %s requis. Il manque %s jours.",
                    joursConsommes, JOURS_REQUIS, joursManquants
            );
        }

        // Mettre à jour ou créer l'éligibilité
        eligibilite.setEmploye(employe);
        eligibilite.setAnnee(annee);
        eligibilite.setEligible(eligible);
        eligibilite.setJoursConsommes(joursConsommes);
        eligibilite.setJoursRequis(JOURS_REQUIS);
        eligibilite.setMotifIneligibilite(motifIneligibilite);
        eligibilite.setDateCalcul(LocalDateTime.now());

        eligibilite = eligibiliteICARepository.save(eligibilite);

        return modelMapper.map(eligibilite, EligibiliteICAResponse.class);
    }

    public List<EligibiliteICAResponse> calculerEligibilitePourTous(Integer annee) {
        if (annee == null) {
            annee = Year.now().getValue();
        }

        List<Employe> employes = employeRepository.findByActiveTrue();
        Integer finalAnnee = annee;

        return employes.stream()
                .map(employe -> calculerEligibilite(employe.getId(), finalAnnee))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EligibiliteICAResponse getEligibiliteByEmployeAndAnnee(Long employeId, Integer annee) {
        if (annee == null) {
            annee = Year.now().getValue();
        }

        Integer finalAnnee = annee;
        EligibiliteICA eligibilite = eligibiliteICARepository
                .findByEmployeIdAndAnnee(employeId, annee)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucune éligibilité ICA trouvée pour l'employé " + employeId + " et l'année " + finalAnnee
                ));

        return modelMapper.map(eligibilite, EligibiliteICAResponse.class);
    }

    @Transactional(readOnly = true)
    public Page<EligibiliteICAResponse> getEligibilitesEligibles(Integer annee, Pageable pageable) {
        if (annee == null) {
            annee = Year.now().getValue();
        }

        return eligibiliteICARepository.findEligibleByAnnee(annee, pageable)
                .map(eligibilite -> modelMapper.map(eligibilite, EligibiliteICAResponse.class));
    }

    @Transactional(readOnly = true)
    public Long countEligibles(Integer annee) {
        if (annee == null) {
            annee = Year.now().getValue();
        }

        return eligibiliteICARepository.countEligibleByAnnee(annee);
    }

    @Transactional(readOnly = true)
    public List<EligibiliteICAResponse> getEligibilitesByEmploye(Long employeId) {
        return eligibiliteICARepository.findByEmployeIdOrderByAnneeDesc(employeId)
                .stream()
                .map(eligibilite -> modelMapper.map(eligibilite, EligibiliteICAResponse.class))
                .collect(Collectors.toList());
    }

    public void marquerCommeNotifie(Long eligibiliteId) {
        EligibiliteICA eligibilite = eligibiliteICARepository.findById(eligibiliteId)
                .orElseThrow(() -> new ResourceNotFoundException("Éligibilité ICA introuvable avec l'ID: " + eligibiliteId));

        eligibilite.marquerCommeNotifie();
        eligibiliteICARepository.save(eligibilite);
    }
}
