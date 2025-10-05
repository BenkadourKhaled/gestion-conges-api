package com.agence.conges.repository;

import com.agence.conges.entity.Employe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {

    Optional<Employe> findByEmail(String email);

    Optional<Employe> findByMatricule(String matricule);

    boolean existsByEmail(String email);

    boolean existsByMatricule(String matricule);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByMatriculeAndIdNot(String matricule, Long id);

    Page<Employe> findByActiveTrue(Pageable pageable);

    Page<Employe> findByServiceId(Long serviceId, Pageable pageable);

    Page<Employe> findBySousDirectionId(Long sousDirectionId, Pageable pageable);

    @Query("SELECT e FROM Employe e WHERE e.role = :role")
    Page<Employe> findByRole(@Param("role") Employe.Role role, Pageable pageable);

    @Query("SELECT e FROM Employe e WHERE " +
           "LOWER(e.nom) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.prenom) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.matricule) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.email) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Employe> searchEmployes(@Param("search") String search, Pageable pageable);

    @Query("SELECT e FROM Employe e " +
           "LEFT JOIN FETCH e.service s " +
           "LEFT JOIN FETCH e.sousDirection sd " +
           "WHERE e.id = :id")
    Optional<Employe> findByIdWithDetails(@Param("id") Long id);

    @Query("SELECT COUNT(e) FROM Employe e WHERE e.active = true")
    Long countActiveEmployes();

    @Query("SELECT COUNT(e) FROM Employe e WHERE e.role = :role")
    Long countByRole(@Param("role") Employe.Role role);

    List<Employe> findByActiveTrue();

    Integer countEmployesByServiceId(Long id);

    Integer countEmployesBySousDirectionId(Long id);
}
