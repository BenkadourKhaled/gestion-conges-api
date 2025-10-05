package com.agence.conges.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "demandes_conges")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeConge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'employé est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_demande_employe"))
    private Employe employe;

    @NotNull(message = "La date de début est obligatoire")
    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @NotNull(message = "Le nombre de jours est obligatoire")
    @Column(name = "nombre_jours", nullable = false, precision = 5, scale = 2)
    private BigDecimal nombreJours;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutDemande statut = StatutDemande.EN_ATTENTE;

    @Column(name = "motif", columnDefinition = "TEXT")
    private String motif;

    @Column(name = "commentaire_validation", columnDefinition = "TEXT")
    private String commentaireValidation;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "validateur_id", foreignKey = @ForeignKey(name = "fk_demande_validateur"))
    private Employe validateur;

    @ManyToMany
    @JoinTable(
        name = "demande_historique_mapping",
        joinColumns = @JoinColumn(name = "demande_id"),
        inverseJoinColumns = @JoinColumn(name = "historique_id"),
        foreignKey = @ForeignKey(name = "fk_mapping_demande"),
        inverseForeignKey = @ForeignKey(name = "fk_mapping_historique")
    )
    private List<HistoriqueConge> historiquesUtilises = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Enum pour le statut
    public enum StatutDemande {
        EN_ATTENTE("En attente"),
        APPROUVEE("Approuvée"),
        REJETEE("Rejetée"),
        ANNULEE("Annulée");

        private final String libelle;

        StatutDemande(String libelle) {
            this.libelle = libelle;
        }

        public String getLibelle() {
            return libelle;
        }
    }

    // Méthodes utilitaires
    public boolean peutEtreModifiee() {
        return statut == StatutDemande.EN_ATTENTE;
    }

    public boolean peutEtreAnnulee() {
        return statut == StatutDemande.EN_ATTENTE || statut == StatutDemande.APPROUVEE;
    }

    public void approuver(Employe validateur, String commentaire) {
        this.statut = StatutDemande.APPROUVEE;
        this.validateur = validateur;
        this.commentaireValidation = commentaire;
        this.dateValidation = LocalDateTime.now();
    }

    public void rejeter(Employe validateur, String commentaire) {
        this.statut = StatutDemande.REJETEE;
        this.validateur = validateur;
        this.commentaireValidation = commentaire;
        this.dateValidation = LocalDateTime.now();
    }

    public void annuler() {
        this.statut = StatutDemande.ANNULEE;
    }
}
