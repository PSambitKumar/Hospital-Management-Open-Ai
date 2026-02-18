package com.dilip.ai.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * MedicalRecord
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.10.0")
public class MedicalRecord {

  private String id;

  private String patientId;

  private String doctorId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private java.time.OffsetDateTime visitDate;

  private String diagnosis;

  @Valid
  private List<String> symptoms = new ArrayList<>();

  private String treatment;

  @Valid
  private List<String> prescriptions = new ArrayList<>();

  private String notes;

  public MedicalRecord id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public MedicalRecord patientId(String patientId) {
    this.patientId = patientId;
    return this;
  }

  /**
   * Get patientId
   * @return patientId
   */
  
  @Schema(name = "patientId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("patientId")
  public String getPatientId() {
    return patientId;
  }

  public void setPatientId(String patientId) {
    this.patientId = patientId;
  }

  public MedicalRecord doctorId(String doctorId) {
    this.doctorId = doctorId;
    return this;
  }

  /**
   * Get doctorId
   * @return doctorId
   */
  
  @Schema(name = "doctorId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("doctorId")
  public String getDoctorId() {
    return doctorId;
  }

  public void setDoctorId(String doctorId) {
    this.doctorId = doctorId;
  }

  public MedicalRecord visitDate(java.time.OffsetDateTime visitDate) {
    this.visitDate = visitDate;
    return this;
  }

  /**
   * Get visitDate
   * @return visitDate
   */
  @Valid 
  @Schema(name = "visitDate", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("visitDate")
  public java.time.OffsetDateTime getVisitDate() {
    return visitDate;
  }

  public void setVisitDate(java.time.OffsetDateTime visitDate) {
    this.visitDate = visitDate;
  }

  public MedicalRecord diagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
    return this;
  }

  /**
   * Get diagnosis
   * @return diagnosis
   */
  
  @Schema(name = "diagnosis", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("diagnosis")
  public String getDiagnosis() {
    return diagnosis;
  }

  public void setDiagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
  }

  public MedicalRecord symptoms(List<String> symptoms) {
    this.symptoms = symptoms;
    return this;
  }

  public MedicalRecord addSymptomsItem(String symptomsItem) {
    if (this.symptoms == null) {
      this.symptoms = new ArrayList<>();
    }
    this.symptoms.add(symptomsItem);
    return this;
  }

  /**
   * Get symptoms
   * @return symptoms
   */
  
  @Schema(name = "symptoms", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("symptoms")
  public List<String> getSymptoms() {
    return symptoms;
  }

  public void setSymptoms(List<String> symptoms) {
    this.symptoms = symptoms;
  }

  public MedicalRecord treatment(String treatment) {
    this.treatment = treatment;
    return this;
  }

  /**
   * Get treatment
   * @return treatment
   */
  
  @Schema(name = "treatment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("treatment")
  public String getTreatment() {
    return treatment;
  }

  public void setTreatment(String treatment) {
    this.treatment = treatment;
  }

  public MedicalRecord prescriptions(List<String> prescriptions) {
    this.prescriptions = prescriptions;
    return this;
  }

  public MedicalRecord addPrescriptionsItem(String prescriptionsItem) {
    if (this.prescriptions == null) {
      this.prescriptions = new ArrayList<>();
    }
    this.prescriptions.add(prescriptionsItem);
    return this;
  }

  /**
   * Get prescriptions
   * @return prescriptions
   */
  
  @Schema(name = "prescriptions", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("prescriptions")
  public List<String> getPrescriptions() {
    return prescriptions;
  }

  public void setPrescriptions(List<String> prescriptions) {
    this.prescriptions = prescriptions;
  }

  public MedicalRecord notes(String notes) {
    this.notes = notes;
    return this;
  }

  /**
   * Get notes
   * @return notes
   */
  
  @Schema(name = "notes", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notes")
  public String getNotes() {
    return notes;
  }

  public void setNotes(String notes) {
    this.notes = notes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MedicalRecord medicalRecord = (MedicalRecord) o;
    return Objects.equals(this.id, medicalRecord.id) &&
        Objects.equals(this.patientId, medicalRecord.patientId) &&
        Objects.equals(this.doctorId, medicalRecord.doctorId) &&
        Objects.equals(this.visitDate, medicalRecord.visitDate) &&
        Objects.equals(this.diagnosis, medicalRecord.diagnosis) &&
        Objects.equals(this.symptoms, medicalRecord.symptoms) &&
        Objects.equals(this.treatment, medicalRecord.treatment) &&
        Objects.equals(this.prescriptions, medicalRecord.prescriptions) &&
        Objects.equals(this.notes, medicalRecord.notes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, patientId, doctorId, visitDate, diagnosis, symptoms, treatment, prescriptions, notes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MedicalRecord {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    patientId: ").append(toIndentedString(patientId)).append("\n");
    sb.append("    doctorId: ").append(toIndentedString(doctorId)).append("\n");
    sb.append("    visitDate: ").append(toIndentedString(visitDate)).append("\n");
    sb.append("    diagnosis: ").append(toIndentedString(diagnosis)).append("\n");
    sb.append("    symptoms: ").append(toIndentedString(symptoms)).append("\n");
    sb.append("    treatment: ").append(toIndentedString(treatment)).append("\n");
    sb.append("    prescriptions: ").append(toIndentedString(prescriptions)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

