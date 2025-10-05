package com.agence.conges.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "historiques_conges", 
       uniqueConstraints = @UniqueConstraint(name = "uk_employe_annee", 
                                             columnNames = {"employe_id", "annee_conge"})
      )
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriqueConge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'employé est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_historique_employe"))
    private Employe employe;

    @NotNull(message = "L'année de congé est obligatoire")
    @Min(value = 2000, message = "L'année doit être supérieure ou égale à 2000")
    @Column(name = "annee_conge", nullable = false)
    private Integer anneeConge;

    @NotNull(message = "Le nombre de jours initial est obligatoire")
    @Column(name = "nombre_jours_initial", nullable = false, precision = 5, scale = 2)
    private BigDecimal nombreJoursInitial;

    @NotNull(message = "Le nombre de jours restants est obligatoire")
    @Column(name = "nombre_jours_restants", nullable = false, precision = 5, scale = 2)
    private BigDecimal nombreJoursRestants;

    @Column(name = "nombre_jours_utilises", nullable = false, precision = 5, scale = 2)
    private BigDecimal nombreJoursUtilises = BigDecimal.ZERO;

    @Column(name = "expire", nullable = false)
    private Boolean expire = false;

    @Column(name = "date_expiration")
    private LocalDateTime dateExpiration;

    @ManyToMany(mappedBy = "historiquesUtilises")
    private List<DemandeConge> demandesConges = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Méthodes utilitaires
    public void deduireJours(BigDecimal jours) {
        this.nombreJoursRestants = this.nombreJoursRestants.subtract(jours);
        this.nombreJoursUtilises = this.nombreJoursUtilises.add(jours);
    }

    public void restituerJours(BigDecimal jours) {
        this.nombreJoursRestants = this.nombreJoursRestants.add(jours);
        this.nombreJoursUtilises = this.nombreJoursUtilises.subtract(jours);
    }

    public boolean peutUtiliser(BigDecimal jours) {
        return !expire && nombreJoursRestants.compareTo(jours) >= 0;
    }
}
