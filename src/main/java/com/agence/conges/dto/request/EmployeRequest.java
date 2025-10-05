package com.agence.conges.dto.request;

import com.agence.conges.entity.Employe;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requête pour créer ou modifier un employé")
public class EmployeRequest {

    @NotBlank(message = "Le matricule est obligatoire")
    @Size(min = 5, max = 20, message = "Le matricule doit contenir entre 5 et 20 caractères")
    @Schema(description = "Matricule unique de l'employé", example = "EMP-2024-001")
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
    @Schema(description = "Nom de famille", example = "Benali")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
    @Schema(description = "Prénom", example = "Ahmed")
    private String prenom;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Schema(description = "Adresse email professionnelle", example = "ahmed.benali@agence.dz")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
    @Schema(description = "Mot de passe (min 8 caractères)", example = "Password123!")
    private String password;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    @Schema(description = "Date de naissance", example = "1990-05-15")
    private LocalDate dateNaissance;

    @NotNull(message = "La date de recrutement est obligatoire")
    @PastOrPresent(message = "La date de recrutement ne peut pas être dans le futur")
    @Schema(description = "Date de recrutement", example = "2020-01-10")
    private LocalDate dateRecrutement;

    @Schema(description = "ID du service (optionnel)", example = "1")
    private Long serviceId;

    @Schema(description = "ID de la sous-direction (optionnel)", example = "1")
    private Long sousDirectionId;

    @NotNull(message = "Le rôle est obligatoire")
    @Schema(description = "Rôle de l'employé", example = "EMPLOYEE_RH")
    private Employe.Role role;
}
