package com.dilip.ai.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medical_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientEntity patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private DoctorEntity doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id")
    private AppointmentEntity appointment;

    @Column(nullable = false)
    private OffsetDateTime visitDate;

    @Column(nullable = false, length = 2000)
    private String diagnosis;

    @ElementCollection
    @CollectionTable(name = "medical_record_symptoms",
            joinColumns = @JoinColumn(name = "medical_record_id"))
    @Column(name = "symptom")
    private List<String> symptoms = new ArrayList<>();

    @Embedded
    private VitalSigns vitalSigns;

    @Column(length = 2000)
    private String treatment;

    @Column(length = 2000)
    private String notes;

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PrescriptionEntity> prescriptions = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "medical_record_lab_results",
            joinColumns = @JoinColumn(name = "medical_record_id"))
    private List<LabResult> labResults = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "medical_record_attachments",
            joinColumns = @JoinColumn(name = "medical_record_id"))
    @Column(name = "attachment_url", length = 500)
    private List<String> attachments = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = OffsetDateTime.now();
        updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }
}