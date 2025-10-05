package com.agence.conges.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "eligibilites_ica",
       uniqueConstraints = @UniqueConstraint(name = "uk_employe_annee_ica",
                                             columnNames = {"employe_id", "annee"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EligibiliteICA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'employé est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_eligibilite_employe"))
    private Employe employe;

    @NotNull(message = "L'année est obligatoire")
    @Min(value = 2000, message = "L'année doit être supérieure ou égale à 2000")
    @Column(nullable = false)
    private Integer annee;

    @Column(nullable = false)
    private Boolean eligible = false;

    @Column(name = "jours_consommes", precision = 5, scale = 2)
    private java.math.BigDecimal joursConsommes;

    @Column(name = "jours_requis", precision = 5, scale = 2)
    private java.math.BigDecimal joursRequis;

    @Column(name = "motif_ineligibilite", columnDefinition = "TEXT")
    private String motifIneligibilite;

    @NotNull(message = "La date de calcul est obligatoire")
    @Column(name = "date_calcul", nullable = false)
    private LocalDateTime dateCalcul;

    @Column(name = "notifie", nullable = false)
    private Boolean notifie = false;

    @Column(name = "date_notification")
    private LocalDateTime dateNotification;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Méthodes utilitaires
    public void marquerCommeNotifie() {
        this.notifie = true;
        this.dateNotification = LocalDateTime.now();
    }

    public boolean estEligible() {
        return eligible != null && eligible;
    }
}
