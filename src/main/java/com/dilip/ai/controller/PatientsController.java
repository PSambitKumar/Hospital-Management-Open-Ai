package com.dilip.ai.controller;

import com.dilip.ai.api.PatientsApi;
import com.dilip.ai.exception.DuplicateResourceException;
import com.dilip.ai.exception.ResourceNotFoundException;
import com.dilip.ai.model.Patient;
import com.dilip.ai.model.PatientInput;
import com.dilip.ai.model.PatientsGet200Response;
import com.dilip.ai.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@Slf4j
public class PatientsController implements PatientsApi {

    private final PatientService patientService;

    @Override
    @GetMapping("/patients")  // This will now be /api/v1/patients
    public ResponseEntity<PatientsGet200Response> patientsGet(
            @RequestParam(value = "page", required = false, defaultValue = "1") Integer page,
            @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
            @RequestParam(value = "search", required = false) String search) {

        log.info("REST request to get patients - page: {}, limit: {}, search: {}", page, limit, search);

        // Validate pagination parameters
        int pageNumber = page != null ? page - 1 : 0;
        int pageSize = limit != null ? limit : 10;

        if (pageSize > 100) {
            pageSize = 100;
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Patient> patientPage = patientService.getAllPatients(pageable, search);

        PatientsGet200Response response = new PatientsGet200Response();
        response.setData(patientPage.getContent());
        response.setTotal((int) patientPage.getTotalElements());
        response.setPage(page != null ? page : 1);
        response.setLimit(pageSize);

        log.info("Returning {} patients out of total {}", patientPage.getNumberOfElements(), patientPage.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @Override
    @PostMapping("/patients")  // This will now be /api/v1/patients
    public ResponseEntity<Patient> patientsPost(@RequestBody PatientInput patientInput) {
        log.info("REST request to create new patient: {}", patientInput.getEmail());

        try {
            Patient createdPatient = patientService.createPatient(patientInput);
            log.info("Patient created successfully with ID: {}", createdPatient.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
        } catch (DuplicateResourceException e) {
            log.error("Duplicate resource error: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public ResponseEntity<Patient> patientsIdStatusPatch(String id, String status) {
        return null;
    }

    @Override
    @GetMapping("/patients/{id}")  // This will now be /api/v1/patients/{id}
    public ResponseEntity<Patient> patientsIdGet(@PathVariable("id") String id) {
        log.info("REST request to get patient by ID: {}", id);

        return patientService.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));
    }

    @Override
    @PutMapping("/patients/{id}")  // This will now be /api/v1/patients/{id}
    public ResponseEntity<Patient> patientsIdPut(
            @PathVariable("id") String id,
            @RequestBody PatientInput patientInput) {
        log.info("REST request to update patient with ID: {}", id);

        try {
            Patient updatedPatient = patientService.updatePatient(id, patientInput);
            log.info("Patient updated successfully with ID: {}", id);
            return ResponseEntity.ok(updatedPatient);
        } catch (ResourceNotFoundException e) {
            log.error("Patient not found with ID: {}", id);
            throw e;
        } catch (DuplicateResourceException e) {
            log.error("Duplicate resource error: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public ResponseEntity<PatientsGet200Response> patientsGet(Optional<Integer> page, Optional<Integer> limit, Optional<String> search) {
        return null;
    }

    @Override
    @DeleteMapping("/patients/{id}")  // This will now be /api/v1/patients/{id}
    public ResponseEntity<Void> patientsIdDelete(@PathVariable("id") String id) {
        log.info("REST request to delete patient with ID: {}", id);

        try {
            patientService.deletePatient(id);
            log.info("Patient deleted successfully with ID: {}", id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            log.error("Patient not found with ID: {}", id);
            throw e;
        }
    }

    // Optional: Add status update endpoint if needed
    @PatchMapping("/patients/{id}/status")
    public ResponseEntity<Patient> updatePatientStatus(
            @PathVariable("id") String id,
            @RequestParam("status") String status) {
        log.info("REST request to update patient status. ID: {}, Status: {}", id, status);

        Patient updatedPatient = patientService.updatePatientStatus(id, status);
        return ResponseEntity.ok(updatedPatient);
    }
}