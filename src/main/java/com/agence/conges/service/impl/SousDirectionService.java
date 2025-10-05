package com.agence.conges.service.impl;

import com.agence.conges.dto.request.SousDirectionRequest;
import com.agence.conges.dto.response.SousDirectionResponse;
import com.agence.conges.entity.SousDirection;
import com.agence.conges.exception.DuplicateResourceException;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.mapper.SousDirectionMapper;
import com.agence.conges.repository.SousDirectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SousDirectionService {

    private final SousDirectionRepository sousDirectionRepository;
    private final SousDirectionMapper sousDirectionMapper;

    public SousDirectionResponse creerSousDirection(SousDirectionRequest request) {
        if (sousDirectionRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Une sous-direction avec ce code existe déjà");
        }

        SousDirection sousDirection = sousDirectionMapper.toEntity(request);
        sousDirection = sousDirectionRepository.save(sousDirection);

        return sousDirectionMapper.toResponse(sousDirection);
    }

    public SousDirectionResponse modifierSousDirection(Long id, SousDirectionRequest request) {
        SousDirection sousDirection = sousDirectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + id));

        if (sousDirectionRepository.existsByCodeAndIdNot(request.getCode(), id)) {
            throw new DuplicateResourceException("Une autre sous-direction avec ce code existe déjà");
        }

        sousDirectionMapper.updateEntityFromRequest(request, sousDirection);
        sousDirection = sousDirectionRepository.save(sousDirection);

        return sousDirectionMapper.toResponse(sousDirection);
    }

    @Transactional(readOnly = true)
    public SousDirectionResponse getSousDirectionById(Long id) {
        SousDirection sousDirection = sousDirectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + id));

        return sousDirectionMapper.toResponse(sousDirection);
    }

    @Transactional(readOnly = true)
    public Page<SousDirectionResponse> getAllSousDirections(Pageable pageable) {
        return sousDirectionRepository.findAll(pageable)
                .map(sousDirectionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<SousDirectionResponse> getAllSousDirectionsActives() {
        return sousDirectionRepository.findByActiveTrue()
                .stream()
                .map(sousDirectionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<SousDirectionResponse> searchSousDirections(String search, Pageable pageable) {
        return sousDirectionRepository.searchSousDirections(search, pageable)
                .map(sousDirectionMapper::toResponse);
    }

    public void supprimerSousDirection(Long id) {
        SousDirection sousDirection = sousDirectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + id));

        sousDirectionRepository.delete(sousDirection);
    }

    public void desactiverSousDirection(Long id) {
        SousDirection sousDirection = sousDirectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + id));

        sousDirection.setActive(false);
        sousDirectionRepository.save(sousDirection);
    }
}
