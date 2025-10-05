package com.agence.conges.service.impl;

import com.agence.conges.dto.request.EmployeRequest;
import com.agence.conges.dto.response.EmployeResponse;
import com.agence.conges.entity.Employe;
import com.agence.conges.exception.DuplicateResourceException;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.mapper.EmployeMapper;
import com.agence.conges.repository.EmployeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeService {

    private final EmployeRepository employeRepository;
    private final EmployeMapper employeMapper;

    public EmployeResponse creerEmploye(EmployeRequest request) {
        // Vérifier les doublons
        if (employeRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Un employé avec cet email existe déjà");
        }

        if (employeRepository.existsByMatricule(request.getMatricule())) {
            throw new DuplicateResourceException("Un employé avec ce matricule existe déjà");
        }

        Employe employe = employeMapper.toEntity(request);
        employe = employeRepository.save(employe);

        return employeMapper.toResponse(employe);
    }

    public EmployeResponse modifierEmploye(Long id, EmployeRequest request) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + id));

        // Vérifier les doublons (en excluant l'employé actuel)
        if (employeRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new DuplicateResourceException("Un autre employé avec cet email existe déjà");
        }

        if (employeRepository.existsByMatriculeAndIdNot(request.getMatricule(), id)) {
            throw new DuplicateResourceException("Un autre employé avec ce matricule existe déjà");
        }

        employeMapper.updateEntityFromRequest(request, employe);
        employe = employeRepository.save(employe);

        return employeMapper.toResponse(employe);
    }

    @Transactional(readOnly = true)
    public EmployeResponse getEmployeById(Long id) {
        Employe employe = employeRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + id));

        return employeMapper.toResponse(employe);
    }

    @Transactional(readOnly = true)
    public Page<EmployeResponse> getAllEmployes(Pageable pageable) {
        return employeRepository.findAll(pageable)
                .map(employeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<EmployeResponse> searchEmployes(String search, Pageable pageable) {
        return employeRepository.searchEmployes(search, pageable)
                .map(employeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<EmployeResponse> getEmployesByService(Long serviceId, Pageable pageable) {
        return employeRepository.findByServiceId(serviceId, pageable)
                .map(employeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<EmployeResponse> getEmployesBySousDirection(Long sousDirectionId, Pageable pageable) {
        return employeRepository.findBySousDirectionId(sousDirectionId, pageable)
                .map(employeMapper::toResponse);
    }

    public void supprimerEmploye(Long id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + id));

        employeRepository.delete(employe);
    }

    public void desactiverEmploye(Long id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + id));

        employe.setActive(false);
        employeRepository.save(employe);
    }

    public void activerEmploye(Long id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable avec l'ID: " + id));

        employe.setActive(true);
        employeRepository.save(employe);
    }
}
