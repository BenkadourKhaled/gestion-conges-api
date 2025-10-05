package com.agence.conges.mapper;

import com.agence.conges.dto.response.DemandeCongeResponse;
import com.agence.conges.entity.DemandeConge;
import com.agence.conges.entity.HistoriqueConge;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DemandeCongeMapper {

    private final ModelMapper modelMapper;

    public DemandeCongeResponse toResponse(DemandeConge demande) {
        DemandeCongeResponse response = modelMapper.map(demande, DemandeCongeResponse.class);
        
        // Mapper l'employé
        if (demande.getEmploye() != null) {
            DemandeCongeResponse.EmployeSimpleResponse employeResponse = new DemandeCongeResponse.EmployeSimpleResponse();
            employeResponse.setId(demande.getEmploye().getId());
            employeResponse.setMatricule(demande.getEmploye().getMatricule());
            employeResponse.setNomComplet(demande.getEmploye().getNomComplet());
            employeResponse.setEmail(demande.getEmploye().getEmail());
            response.setEmploye(employeResponse);
        }
        
        // Mapper le validateur
        if (demande.getValidateur() != null) {
            DemandeCongeResponse.EmployeSimpleResponse validateurResponse = new DemandeCongeResponse.EmployeSimpleResponse();
            validateurResponse.setId(demande.getValidateur().getId());
            validateurResponse.setMatricule(demande.getValidateur().getMatricule());
            validateurResponse.setNomComplet(demande.getValidateur().getNomComplet());
            validateurResponse.setEmail(demande.getValidateur().getEmail());
            response.setValidateur(validateurResponse);
        }
        
        // Mapper les historiques utilisés
        if (demande.getHistoriquesUtilises() != null) {
            response.setHistoriquesUtilises(
                demande.getHistoriquesUtilises().stream()
                    .map(h -> new DemandeCongeResponse.HistoriqueSimpleResponse(
                        h.getId(),
                        h.getAnneeConge(),
                        h.getNombreJoursUtilises()
                    ))
                    .collect(Collectors.toList())
            );
        }
        
        return response;
    }
}
