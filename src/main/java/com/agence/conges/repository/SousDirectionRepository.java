package com.agence.conges.repository;

import com.agence.conges.entity.SousDirection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SousDirectionRepository extends JpaRepository<SousDirection, Long> {

    Optional<SousDirection> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);

    Page<SousDirection> findByActiveTrue(Pageable pageable);

    @Query("SELECT sd FROM SousDirection sd WHERE " +
           "LOWER(sd.nom) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(sd.code) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(sd.libelle) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<SousDirection> searchSousDirections(String search, Pageable pageable);

    @Query("SELECT sd FROM SousDirection sd LEFT JOIN FETCH sd.services WHERE sd.id = :id")
    Optional<SousDirection> findByIdWithServices(Long id);

    @Query("SELECT COUNT(s) FROM Service s WHERE s.sousDirection.id = :sousDirectionId")
    Integer countServicesBySousDirectionId(Long sousDirectionId);

    @Query("SELECT COUNT(e) FROM Employe e WHERE e.sousDirection.id = :sousDirectionId")
    Integer countEmployesBySousDirectionId(Long sousDirectionId);

    List<SousDirection> findByActiveTrue();
}
