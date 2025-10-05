package com.agence.conges.mapper;

import com.agence.conges.dto.request.EmployeRequest;
import com.agence.conges.dto.response.EmployeResponse;
import com.agence.conges.entity.Employe;
import com.agence.conges.entity.Service;
import com.agence.conges.entity.SousDirection;
import com.agence.conges.exception.ResourceNotFoundException;
import com.agence.conges.repository.ServiceRepository;
import com.agence.conges.repository.SousDirectionRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeMapper {

    private final ModelMapper modelMapper;
    private final ServiceRepository serviceRepository;
    private final SousDirectionRepository sousDirectionRepository;
    private final PasswordEncoder passwordEncoder;

    public Employe toEntity(EmployeRequest request) {
        Employe employe = new Employe();
        employe.setMatricule(request.getMatricule());
        employe.setNom(request.getNom());
        employe.setPrenom(request.getPrenom());
        employe.setEmail(request.getEmail());
        employe.setPassword(passwordEncoder.encode(request.getPassword()));
        employe.setDateNaissance(request.getDateNaissance());
        employe.setDateRecrutement(request.getDateRecrutement());
        employe.setRole(request.getRole());
        
        // Définir le service
        if (request.getServiceId() != null) {
            Service service = serviceRepository.findById(request.getServiceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + request.getServiceId()));
            employe.setService(service);
        }
        
        // Définir la sous-direction
        if (request.getSousDirectionId() != null) {
            SousDirection sousDirection = sousDirectionRepository.findById(request.getSousDirectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + request.getSousDirectionId()));
            employe.setSousDirection(sousDirection);
        }
        
        return employe;
    }

    public EmployeResponse toResponse(Employe employe) {
        EmployeResponse response = modelMapper.map(employe, EmployeResponse.class);
        response.setNomComplet(employe.getNomComplet());
        
        // Mapper le service
        if (employe.getService() != null) {
            EmployeResponse.ServiceSimpleResponse serviceResponse = new EmployeResponse.ServiceSimpleResponse();
            serviceResponse.setId(employe.getService().getId());
            serviceResponse.setNom(employe.getService().getNom());
            serviceResponse.setCode(employe.getService().getCode());
            response.setService(serviceResponse);
        }
        
        // Mapper la sous-direction
        if (employe.getSousDirection() != null) {
            EmployeResponse.SousDirectionSimpleResponse sdResponse = new EmployeResponse.SousDirectionSimpleResponse();
            sdResponse.setId(employe.getSousDirection().getId());
            sdResponse.setNom(employe.getSousDirection().getNom());
            sdResponse.setCode(employe.getSousDirection().getCode());
            response.setSousDirection(sdResponse);
        }
        
        return response;
    }

    public void updateEntityFromRequest(EmployeRequest request, Employe employe) {
        employe.setMatricule(request.getMatricule());
        employe.setNom(request.getNom());
        employe.setPrenom(request.getPrenom());
        employe.setEmail(request.getEmail());
        
        // Mettre à jour le mot de passe seulement s'il est fourni
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            employe.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        
        employe.setDateNaissance(request.getDateNaissance());
        employe.setDateRecrutement(request.getDateRecrutement());
        employe.setRole(request.getRole());
        
        // Mettre à jour le service
        if (request.getServiceId() != null) {
            Service service = serviceRepository.findById(request.getServiceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Service introuvable avec l'ID: " + request.getServiceId()));
            employe.setService(service);
        } else {
            employe.setService(null);
        }
        
        // Mettre à jour la sous-direction
        if (request.getSousDirectionId() != null) {
            SousDirection sousDirection = sousDirectionRepository.findById(request.getSousDirectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Sous-direction introuvable avec l'ID: " + request.getSousDirectionId()));
            employe.setSousDirection(sousDirection);
        } else {
            employe.setSousDirection(null);
        }
    }
}
