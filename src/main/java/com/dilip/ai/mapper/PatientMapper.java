package com.dilip.ai.mapper;

import com.dilip.ai.entity.PatientEntity;
import com.dilip.ai.model.Patient;
import com.dilip.ai.model.PatientInput;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PatientMapper {

    public Patient toModel(PatientEntity entity) {
        if (entity == null) {
            return null;
        }

        Patient patient = new Patient();
        patient.setId(entity.getId());
        patient.setFirstName(entity.getFirstName());
        patient.setLastName(entity.getLastName());

        // Convert OffsetDateTime to LocalDate for dateOfBirth
        if (entity.getDateOfBirth() != null) {
            patient.setDateOfBirth(entity.getDateOfBirth().toLocalDate());
        }

        // Handle Gender enum
        if (entity.getGender() != null) {
            try {
                patient.setGender(Patient.GenderEnum.fromValue(entity.getGender()));
            } catch (IllegalArgumentException e) {
                try {
                    patient.setGender(Patient.GenderEnum.valueOf(entity.getGender().toUpperCase()));
                } catch (IllegalArgumentException ex) {
                    patient.setGender(Patient.GenderEnum.OTHER);
                }
            }
        }

        patient.setPhone(entity.getPhone());
        patient.setEmail(entity.getEmail());
        patient.setAddress(entity.getAddress());

        // Handle BloodGroup enum
        if (entity.getBloodGroup() != null) {
            try {
                patient.setBloodGroup(Patient.BloodGroupEnum.fromValue(entity.getBloodGroup()));
            } catch (IllegalArgumentException e) {
                try {
                    String converted = entity.getBloodGroup()
                            .replace("+", "_POSITIVE")
                            .replace("-", "_NEGATIVE");
                    patient.setBloodGroup(Patient.BloodGroupEnum.valueOf(converted));
                } catch (IllegalArgumentException ex) {
                    // Leave as null
                }
            }
        }

        // registrationDate is OffsetDateTime in both entity and model
        patient.setRegistrationDate(entity.getRegistrationDate());

        return patient;
    }

    public List<Patient> toModelList(List<PatientEntity> entities) {
        if (entities == null) {
            return new ArrayList<>();
        }
        return entities.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    public PatientEntity toEntity(PatientInput input) {
        if (input == null) {
            return null;
        }

        PatientEntity entity = new PatientEntity();
        entity.setFirstName(input.getFirstName());
        entity.setLastName(input.getLastName());

        // Convert LocalDate to OffsetDateTime for dateOfBirth
        // Assuming UTC and start of day
        if (input.getDateOfBirth() != null) {
            entity.setDateOfBirth(input.getDateOfBirth().atStartOfDay().atOffset(ZoneOffset.UTC));
        }

        // Handle Gender enum from input
        if (input.getGender() != null) {
            entity.setGender(input.getGender().getValue());
        }

        entity.setPhone(input.getPhone());
        entity.setEmail(input.getEmail());
        entity.setAddress(input.getAddress());

        // Handle BloodGroup enum from input
        if (input.getBloodGroup() != null) {
            entity.setBloodGroup(input.getBloodGroup().getValue());
        }

        entity.setRegistrationDate(OffsetDateTime.now());
        entity.setStatus("ACTIVE");

        // Initialize collections
        if (entity.getAllergies() == null) {
            entity.setAllergies(new ArrayList<>());
        }
        if (entity.getMedicalConditions() == null) {
            entity.setMedicalConditions(new ArrayList<>());
        }

        return entity;
    }

    public void updateEntity(PatientEntity entity, PatientInput input) {
        if (input == null || entity == null) {
            return;
        }

        if (input.getFirstName() != null) {
            entity.setFirstName(input.getFirstName());
        }
        if (input.getLastName() != null) {
            entity.setLastName(input.getLastName());
        }
        if (input.getDateOfBirth() != null) {
            // Convert LocalDate to OffsetDateTime
            entity.setDateOfBirth(input.getDateOfBirth().atStartOfDay().atOffset(ZoneOffset.UTC));
        }
        if (input.getGender() != null) {
            entity.setGender(input.getGender().getValue());
        }
        if (input.getPhone() != null) {
            entity.setPhone(input.getPhone());
        }
        if (input.getEmail() != null) {
            entity.setEmail(input.getEmail());
        }
        if (input.getAddress() != null) {
            entity.setAddress(input.getAddress());
        }
        if (input.getBloodGroup() != null) {
            entity.setBloodGroup(input.getBloodGroup().getValue());
        }
    }
}