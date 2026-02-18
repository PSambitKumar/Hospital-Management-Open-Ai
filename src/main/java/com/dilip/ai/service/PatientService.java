package com.dilip.ai.service;

import com.dilip.ai.model.Patient;
import com.dilip.ai.model.PatientInput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PatientService {

    Patient createPatient(PatientInput patientInput);

    Optional<Patient> getPatientById(String id);

    Page<Patient> getAllPatients(Pageable pageable, String search);

    Patient updatePatient(String id, PatientInput patientInput);

    boolean deletePatient(String id);

    Optional<Patient> getPatientByEmail(String email);

    Optional<Patient> getPatientByPhone(String phone);

    List<Patient> getPatientsByStatus(String status);

    long getPatientCount();

    Patient updatePatientStatus(String id, String status);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
}