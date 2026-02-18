package com.dilip.ai.config;

import com.dilip.ai.entity.PatientEntity;
import com.dilip.ai.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final PatientRepository patientRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading sample data...");

        if (patientRepository.count() == 0) {
            // Create sample patients
            PatientEntity patient1 = new PatientEntity();
            patient1.setFirstName("John");
            patient1.setLastName("Doe");
            patient1.setDateOfBirth(OffsetDateTime.parse("1985-06-15T00:00:00Z"));
            patient1.setGender("Male");
            patient1.setPhone("+1-555-123-4567");
            patient1.setEmail("john.doe@email.com");
            patient1.setAddress("123 Main St, New York, NY 10001");
            patient1.setBloodGroup("O+");
            patient1.setRegistrationDate(OffsetDateTime.now());
            patient1.setStatus("ACTIVE");
            patient1.setInsuranceProvider("Blue Cross");
            patient1.setInsuranceNumber("INS-123456");
            patient1.setAllergies(Arrays.asList("Penicillin", "Peanuts"));

            PatientEntity patient2 = new PatientEntity();
            patient2.setFirstName("Jane");
            patient2.setLastName("Smith");
            patient2.setDateOfBirth(OffsetDateTime.parse("1990-03-22T00:00:00Z"));
            patient2.setGender("Female");
            patient2.setPhone("+1-555-987-6543");
            patient2.setEmail("jane.smith@email.com");
            patient2.setAddress("456 Oak Ave, Los Angeles, CA 90001");
            patient2.setBloodGroup("A+");
            patient2.setRegistrationDate(OffsetDateTime.now());
            patient2.setStatus("ACTIVE");
            patient2.setInsuranceProvider("Aetna");
            patient2.setInsuranceNumber("INS-789012");
            patient2.setAllergies(Arrays.asList("Sulfa"));

            patientRepository.saveAll(Arrays.asList(patient1, patient2));
            log.info("Sample data loaded successfully!");
        } else {
            log.info("Database already contains data, skipping sample data load");
        }
    }
}