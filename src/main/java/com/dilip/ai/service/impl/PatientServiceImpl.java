package com.dilip.ai.service.impl;

import com.dilip.ai.entity.PatientEntity;
import com.dilip.ai.exception.DuplicateResourceException;
import com.dilip.ai.exception.ResourceNotFoundException;
import com.dilip.ai.mapper.PatientMapper;
import com.dilip.ai.model.Patient;
import com.dilip.ai.model.PatientInput;
import com.dilip.ai.repository.PatientRepository;
import com.dilip.ai.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public Patient createPatient(PatientInput patientInput) {
        log.info("Creating new patient with email: {}", patientInput.getEmail());

        // Check for duplicate email
        if (patientInput.getEmail() != null && patientRepository.findByEmail(patientInput.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Patient with email " + patientInput.getEmail() + " already exists");
        }

        // Check for duplicate phone
        if (patientInput.getPhone() != null && patientRepository.findByPhone(patientInput.getPhone()).isPresent()) {
            throw new DuplicateResourceException("Patient with phone " + patientInput.getPhone() + " already exists");
        }

        PatientEntity entity = patientMapper.toEntity(patientInput);
        PatientEntity savedEntity = patientRepository.save(entity);

        log.info("Patient created successfully with ID: {}", savedEntity.getId());
        return patientMapper.toModel(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Patient> getPatientById(String id) {
        log.debug("Fetching patient by ID: {}", id);
        return patientRepository.findById(id)
                .map(patientMapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Patient> getAllPatients(Pageable pageable, String search) {
        log.debug("Fetching all patients with page: {}, size: {}, search: {}",
                pageable.getPageNumber(), pageable.getPageSize(), search);

        Page<PatientEntity> entityPage;
        if (search != null && !search.trim().isEmpty()) {
            entityPage = patientRepository.searchPatients(search.trim(), pageable);
        } else {
            entityPage = patientRepository.findAll(pageable);
        }

        return entityPage.map(patientMapper::toModel);
    }

    @Override
    public Patient updatePatient(String id, PatientInput patientInput) {
        log.info("Updating patient with ID: {}", id);

        PatientEntity entity = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));

        // Check email uniqueness if changed
        if (patientInput.getEmail() != null &&
                !patientInput.getEmail().equals(entity.getEmail()) &&
                patientRepository.findByEmail(patientInput.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Patient with email " + patientInput.getEmail() + " already exists");
        }

        // Check phone uniqueness if changed
        if (patientInput.getPhone() != null &&
                !patientInput.getPhone().equals(entity.getPhone()) &&
                patientRepository.findByPhone(patientInput.getPhone()).isPresent()) {
            throw new DuplicateResourceException("Patient with phone " + patientInput.getPhone() + " already exists");
        }

        patientMapper.updateEntity(entity, patientInput);
        PatientEntity updatedEntity = patientRepository.save(entity);

        log.info("Patient updated successfully with ID: {}", id);
        return patientMapper.toModel(updatedEntity);
    }

    @Override
    public boolean deletePatient(String id) {
        log.info("Deleting patient with ID: {}", id);

        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found with ID: " + id);
        }

        patientRepository.deleteById(id);
        log.info("Patient deleted successfully with ID: {}", id);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Patient> getPatientByEmail(String email) {
        log.debug("Fetching patient by email: {}", email);
        return patientRepository.findByEmail(email)
                .map(patientMapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Patient> getPatientByPhone(String phone) {
        log.debug("Fetching patient by phone: {}", phone);
        return patientRepository.findByPhone(phone)
                .map(patientMapper::toModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Patient> getPatientsByStatus(String status) {
        log.debug("Fetching patients by status: {}", status);
        // This method might need adjustment if status isn't in the Patient model
        return patientRepository.findByStatus(status, Pageable.unpaged())
                .stream()
                .map(patientMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public long getPatientCount() {
        log.debug("Fetching total patient count");
        return patientRepository.count();
    }

    @Override
    public Patient updatePatientStatus(String id, String status) {
        log.info("Updating patient status. ID: {}, Status: {}", id, status);

        PatientEntity entity = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));

        entity.setStatus(status);
        PatientEntity updatedEntity = patientRepository.save(entity);

        log.info("Patient status updated successfully. ID: {}, New Status: {}", id, status);
        return patientMapper.toModel(updatedEntity);
    }

    @Override
    public boolean existsByEmail(String email) {
        return patientRepository.findByEmail(email).isPresent();
    }

    @Override
    public boolean existsByPhone(String phone) {
        return patientRepository.findByPhone(phone).isPresent();
    }
}