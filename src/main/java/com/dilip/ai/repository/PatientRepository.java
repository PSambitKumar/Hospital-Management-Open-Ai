package com.dilip.ai.repository;

import com.dilip.ai.entity.PatientEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, String> {

    Optional<PatientEntity> findByEmail(String email);

    Optional<PatientEntity> findByPhone(String phone);

    Page<PatientEntity> findByStatus(String status, Pageable pageable);

    @Query("SELECT p FROM PatientEntity p WHERE " +
            "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "p.phone LIKE CONCAT('%', :searchTerm, '%')")
    Page<PatientEntity> searchPatients(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT COUNT(p) FROM PatientEntity p WHERE p.status = :status")
    long countByStatus(@Param("status") String status);

    List<PatientEntity> findByInsuranceProvider(String insuranceProvider);
}