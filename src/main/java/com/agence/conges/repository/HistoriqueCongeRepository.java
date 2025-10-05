package com.agence.conges.repository;

import com.agence.conges.entity.HistoriqueConge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface HistoriqueCongeRepository extends JpaRepository<HistoriqueConge, Long> {

    Optional<HistoriqueConge> findByEmployeIdAndAnneeConge(Long employeId, Integer anneeConge);

    List<HistoriqueConge> findByEmployeIdOrderByAnneeCongeDesc(Long employeId);

    @Query("SELECT h FROM HistoriqueConge h WHERE h.employe.id = :employeId " +
           "AND h.expire = false AND h.nombreJoursRestants > 0 " +
           "ORDER BY h.anneeConge ASC")
    List<HistoriqueConge> findAvailableByEmployeId(@Param("employeId") Long employeId);

    @Query("SELECT h FROM HistoriqueConge h WHERE h.employe.id = :employeId " +
           "AND h.anneeConge = :annee")
    Optional<HistoriqueConge> findByEmployeIdAndYear(@Param("employeId") Long employeId, 
                                                      @Param("annee") Integer annee);

    @Query("SELECT COALESCE(SUM(h.nombreJoursRestants), 0) FROM HistoriqueConge h " +
           "WHERE h.employe.id = :employeId AND h.expire = false")
    BigDecimal getTotalJoursRestants(@Param("employeId") Long employeId);

    @Query("SELECT COALESCE(SUM(h.nombreJoursUtilises), 0) FROM HistoriqueConge h " +
           "WHERE h.employe.id = :employeId AND h.anneeConge = :annee")
    BigDecimal getJoursUtilisesForYear(@Param("employeId") Long employeId, 
                                        @Param("annee") Integer annee);

    @Query("SELECT h FROM HistoriqueConge h WHERE h.expire = false " +
           "AND h.dateExpiration IS NOT NULL AND h.dateExpiration <= CURRENT_TIMESTAMP")
    List<HistoriqueConge> findExpiredHistoriques();

    boolean existsByEmployeIdAndAnneeConge(Long employeId, Integer anneeConge);
}
