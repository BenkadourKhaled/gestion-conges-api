package com.agence.conges.mapper;

import com.agence.conges.dto.request.ServiceRequest;
import com.agence.conges.dto.response.ServiceResponse;
import com.agence.conges.entity.Service;
import com.agence.conges.entity.SousDirection;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.repository.SousDirectionRepository;
import com.agence.conges.repository.EmployeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ServiceMapper {

    private final ModelMapper modelMapper;
    private final SousDirectionRepository sousDirectionRepository;
    private final EmployeRepository employeRepository;

    public Service toEntity(ServiceRequest request) {
        Service service = new Service();
        service.setNom(request.getNom());
        service.setCode(request.getCode());
        
        SousDirection sousDirection = sousDirectionRepository.findById(request.getSousDirectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + request.getSousDirectionId()));
        service.setSousDirection(sousDirection);
        
        return service;
    }

    public ServiceResponse toResponse(Service service) {
        ServiceResponse response = modelMapper.map(service, ServiceResponse.class);
        
        // Mapper la sous-direction
        if (service.getSousDirection() != null) {
            ServiceResponse.SousDirectionSimpleResponse sdResponse = new ServiceResponse.SousDirectionSimpleResponse();
            sdResponse.setId(service.getSousDirection().getId());
            sdResponse.setNom(service.getSousDirection().getNom());
            sdResponse.setCode(service.getSousDirection().getCode());
            response.setSousDirection(sdResponse);
        }
        
        // Ajouter le compteur d'employés
        response.setNombreEmployes(employeRepository.countEmployesByServiceId(service.getId()));
        
        return response;
    }

    public void updateEntityFromRequest(ServiceRequest request, Service service) {
        service.setNom(request.getNom());
        service.setCode(request.getCode());
        
        if (!service.getSousDirection().getId().equals(request.getSousDirectionId())) {
            SousDirection sousDirection = sousDirectionRepository.findById(request.getSousDirectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + request.getSousDirectionId()));
            service.setSousDirection(sousDirection);
        }
    }
}
