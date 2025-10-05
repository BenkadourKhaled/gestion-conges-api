package com.agence.conges.repository;

import com.agence.conges.entity.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    Optional<Service> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);

    Page<Service> findByActiveTrue(Pageable pageable);

    List<Service> findBySousDirectionId(Long sousDirectionId);

    Page<Service> findBySousDirectionId(Long sousDirectionId, Pageable pageable);

    @Query("SELECT s FROM Service s WHERE s.sousDirection.id = :sousDirectionId AND s.active = true")
    List<Service> findActiveBySousDirectionId(Long sousDirectionId);

    @Query("SELECT s FROM Service s WHERE " +
           "LOWER(s.nom) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(s.code) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Service> searchServices(String search, Pageable pageable);

    @Query("SELECT s FROM Service s LEFT JOIN FETCH s.sousDirection WHERE s.id = :id")
    Optional<Service> findByIdWithSousDirection(Long id);

    @Query("SELECT COUNT(e) FROM Employe e WHERE e.service.id = :serviceId")
    Integer countEmployesByServiceId(Long serviceId);

    Integer countServicesBySousDirectionId(Long id);
}
