package com.agence.conges.mapper;

import com.agence.conges.dto.request.SousDirectionRequest;
import com.agence.conges.dto.response.SousDirectionResponse;
import com.agence.conges.entity.SousDirection;
import com.agence.conges.repository.ServiceRepository;
import com.agence.conges.repository.EmployeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SousDirectionMapper {

    private final ModelMapper modelMapper;
    private final ServiceRepository serviceRepository;
    private final EmployeRepository employeRepository;

    public SousDirection toEntity(SousDirectionRequest request) {
        return modelMapper.map(request, SousDirection.class);
    }

    public SousDirectionResponse toResponse(SousDirection sousDirection) {
        SousDirectionResponse response = modelMapper.map(sousDirection, SousDirectionResponse.class);
        
        // Ajouter les compteurs
        response.setNombreServices(serviceRepository.countServicesBySousDirectionId(sousDirection.getId()));
        response.setNombreEmployes(employeRepository.countEmployesBySousDirectionId(sousDirection.getId()));
        
        return response;
    }

    public void updateEntityFromRequest(SousDirectionRequest request, SousDirection sousDirection) {
        modelMapper.map(request, sousDirection);
    }
}
