package com.agence.conges.repository;

import com.agence.conges.entity.DemandeConge;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface DemandeCongeRepository extends JpaRepository<DemandeConge, Long> {

    Page<DemandeConge> findByEmployeId(Long employeId, Pageable pageable);

    Page<DemandeConge> findByStatut(DemandeConge.StatutDemande statut, Pageable pageable);

    @Query("SELECT d FROM DemandeConge d WHERE d.employe.service.id = :serviceId")
    Page<DemandeConge> findByServiceId(@Param("serviceId") Long serviceId, Pageable pageable);

    @Query("SELECT d FROM DemandeConge d WHERE d.employe.sousDirection.id = :sousDirectionId " +
           "OR d.employe.service.sousDirection.id = :sousDirectionId")
    Page<DemandeConge> findBySousDirectionId(@Param("sousDirectionId") Long sousDirectionId, 
                                               Pageable pageable);

    @Query("SELECT d FROM DemandeConge d WHERE d.employe.id = :employeId " +
           "AND d.statut = :statut ORDER BY d.createdAt DESC")
    List<DemandeConge> findByEmployeIdAndStatut(@Param("employeId") Long employeId, 
                                                  @Param("statut") DemandeConge.StatutDemande statut);

    @Query("SELECT COUNT(d) FROM DemandeConge d WHERE d.statut = :statut")
    Long countByStatut(@Param("statut") DemandeConge.StatutDemande statut);

    @Query("SELECT COUNT(d) FROM DemandeConge d WHERE d.statut = :statut " +
           "AND MONTH(d.createdAt) = MONTH(CURRENT_DATE) " +
           "AND YEAR(d.createdAt) = YEAR(CURRENT_DATE)")
    Long countByStatutThisMonth(@Param("statut") DemandeConge.StatutDemande statut);

    @Query("SELECT COALESCE(SUM(d.nombreJours), 0) FROM DemandeConge d " +
           "WHERE d.employe.id = :employeId AND d.statut = 'APPROUVEE' " +
           "AND YEAR(d.dateDebut) = :annee")
    BigDecimal getTotalJoursApprouvesForYear(@Param("employeId") Long employeId, 
                                               @Param("annee") Integer annee);

    @Query("SELECT COALESCE(SUM(d.nombreJours), 0) FROM DemandeConge d " +
           "WHERE d.statut = 'APPROUVEE' " +
           "AND YEAR(d.dateDebut) = YEAR(CURRENT_DATE)")
    BigDecimal getTotalJoursThisYear();

    @Query("SELECT d FROM DemandeConge d WHERE d.employe.id = :employeId " +
           "AND d.statut IN ('EN_ATTENTE', 'APPROUVEE') " +
           "AND ((d.dateDebut <= :dateFin AND d.dateFin >= :dateDebut))")
    List<DemandeConge> findConflictingDemandes(@Param("employeId") Long employeId,
                                                 @Param("dateDebut") LocalDate dateDebut,
                                                 @Param("dateFin") LocalDate dateFin);

    @Query("SELECT d.statut, COUNT(d) FROM DemandeConge d GROUP BY d.statut")
    List<Object[]> countByStatutGrouped();
}
