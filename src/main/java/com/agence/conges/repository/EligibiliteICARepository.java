package com.agence.conges.repository;

import com.agence.conges.entity.EligibiliteICA;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EligibiliteICARepository extends JpaRepository<EligibiliteICA, Long> {

    Optional<EligibiliteICA> findByEmployeIdAndAnnee(Long employeId, Integer annee);

    List<EligibiliteICA> findByEmployeIdOrderByAnneeDesc(Long employeId);

    Page<EligibiliteICA> findByAnnee(Integer annee, Pageable pageable);

    @Query("SELECT e FROM EligibiliteICA e WHERE e.annee = :annee AND e.eligible = true")
    Page<EligibiliteICA> findEligibleByAnnee(@Param("annee") Integer annee, Pageable pageable);

    @Query("SELECT COUNT(e) FROM EligibiliteICA e WHERE e.annee = :annee AND e.eligible = true")
    Long countEligibleByAnnee(@Param("annee") Integer annee);

    @Query("SELECT e FROM EligibiliteICA e WHERE e.eligible = true AND e.notifie = false")
    List<EligibiliteICA> findNonNotifiedEligible();

    boolean existsByEmployeIdAndAnnee(Long employeId, Integer annee);

    @Query("SELECT e FROM EligibiliteICA e WHERE e.employe.service.id = :serviceId " +
           "AND e.annee = :annee")
    List<EligibiliteICA> findByServiceIdAndAnnee(@Param("serviceId") Long serviceId, 
                                                   @Param("annee") Integer annee);

    @Query("SELECT e FROM EligibiliteICA e WHERE " +
           "(e.employe.sousDirection.id = :sousDirectionId " +
           "OR e.employe.service.sousDirection.id = :sousDirectionId) " +
           "AND e.annee = :annee")
    List<EligibiliteICA> findBySousDirectionIdAndAnnee(@Param("sousDirectionId") Long sousDirectionId,
                                                         @Param("annee") Integer annee);
}
