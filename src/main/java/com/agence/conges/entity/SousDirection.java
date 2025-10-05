package com.agence.conges.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sous_directions", uniqueConstraints = {
    @UniqueConstraint(name = "uk_sous_direction_code", columnNames = "code")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SousDirection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    @Column(nullable = false, length = 100)
    private String nom;

    @NotBlank(message = "Le libellé est obligatoire")
    @Size(min = 2, max = 200, message = "Le libellé doit contenir entre 2 et 200 caractères")
    @Column(nullable = false, length = 200)
    private String libelle;

    @NotBlank(message = "Le code est obligatoire")
    @Size(min = 2, max = 20, message = "Le code doit contenir entre 2 et 20 caractères")
    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @OneToMany(mappedBy = "sousDirection", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Service> services = new ArrayList<>();

    @OneToMany(mappedBy = "sousDirection")
    private List<Employe> employes = new ArrayList<>();

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Méthodes utilitaires
    public void addService(Service service) {
        services.add(service);
        service.setSousDirection(this);
    }

    public void removeService(Service service) {
        services.remove(service);
        service.setSousDirection(null);
    }
}
