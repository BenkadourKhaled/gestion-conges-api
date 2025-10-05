package com.agence.conges.service.impl;

import com.agence.conges.dto.request.ServiceRequest;
import com.agence.conges.dto.response.ServiceResponse;
import com.agence.conges.entity.Service;
import com.agence.conges.exception.DuplicateResourceException;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.mapper.ServiceMapper;
import com.agence.conges.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
@Transactional
public class ServiceService {

    private final ServiceRepository serviceRepository;
    private final ServiceMapper serviceMapper;

    public ServiceResponse creerService(ServiceRequest request) {
        if (serviceRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Un service avec ce code existe déjà");
        }

        Service service = serviceMapper.toEntity(request);
        service = serviceRepository.save(service);

        return serviceMapper.toResponse(service);
    }

    public ServiceResponse modifierService(Long id, ServiceRequest request) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + id));

        if (serviceRepository.existsByCodeAndIdNot(request.getCode(), id)) {
            throw new DuplicateResourceException("Un autre service avec ce code existe déjà");
        }

        serviceMapper.updateEntityFromRequest(request, service);
        service = serviceRepository.save(service);

        return serviceMapper.toResponse(service);
    }

    @Transactional(readOnly = true)
    public ServiceResponse getServiceById(Long id) {
        Service service = serviceRepository.findByIdWithSousDirection(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + id));

        return serviceMapper.toResponse(service);
    }

    @Transactional(readOnly = true)
    public Page<ServiceResponse> getAllServices(Pageable pageable) {
        return serviceRepository.findAll(pageable)
                .map(serviceMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> getServicesBySousDirection(Long sousDirectionId) {
        return serviceRepository.findBySousDirectionId(sousDirectionId)
                .stream()
                .map(serviceMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ServiceResponse> searchServices(String search, Pageable pageable) {
        return serviceRepository.searchServices(search, pageable)
                .map(serviceMapper::toResponse);
    }

    public void supprimerService(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + id));

        serviceRepository.delete(service);
    }

    public void desactiverService(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + id));

        service.setActive(false);
        serviceRepository.save(service);
    }
}
