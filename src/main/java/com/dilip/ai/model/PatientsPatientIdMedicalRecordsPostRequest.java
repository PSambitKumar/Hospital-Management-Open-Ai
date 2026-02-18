package com.dilip.ai.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PatientsPatientIdMedicalRecordsPostRequest
 */

@JsonTypeName("_patients__patientId__medical_records_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.10.0")
public class PatientsPatientIdMedicalRecordsPostRequest {

  private String doctorId;

  private String diagnosis;

  @Valid
  private List<String> symptoms = new ArrayList<>();

  private String treatment;

  @Valid
  private List<String> prescriptions = new ArrayList<>();

  private String notes;

  public PatientsPatientIdMedicalRecordsPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PatientsPatientIdMedicalRecordsPostRequest(String doctorId, String diagnosis) {
    this.doctorId = doctorId;
    this.diagnosis = diagnosis;
  }

  public PatientsPatientIdMedicalRecordsPostRequest doctorId(String doctorId) {
    this.doctorId = doctorId;
    return this;
  }

  /**
   * Get doctorId
   * @return doctorId
   */
  @NotNull 
  @Schema(name = "doctorId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("doctorId")
  public String getDoctorId() {
    return doctorId;
  }

  public void setDoctorId(String doctorId) {
    this.doctorId = doctorId;
  }

  public PatientsPatientIdMedicalRecordsPostRequest diagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
    return this;
  }

  /**
   * Get diagnosis
   * @return diagnosis
   */
  @NotNull 
  @Schema(name = "diagnosis", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("diagnosis")
  public String getDiagnosis() {
    return diagnosis;
  }

  public void setDiagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
  }

  public PatientsPatientIdMedicalRecordsPostRequest symptoms(List<String> symptoms) {
    this.symptoms = symptoms;
    return this;
  }

  public PatientsPatientIdMedicalRecordsPostRequest addSymptomsItem(String symptomsItem) {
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

  public PatientsPatientIdMedicalRecordsPostRequest treatment(String treatment) {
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

  public PatientsPatientIdMedicalRecordsPostRequest prescriptions(List<String> prescriptions) {
    this.prescriptions = prescriptions;
    return this;
  }

  public PatientsPatientIdMedicalRecordsPostRequest addPrescriptionsItem(String prescriptionsItem) {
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

  public PatientsPatientIdMedicalRecordsPostRequest notes(String notes) {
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
    PatientsPatientIdMedicalRecordsPostRequest patientsPatientIdMedicalRecordsPostRequest = (PatientsPatientIdMedicalRecordsPostRequest) o;
    return Objects.equals(this.doctorId, patientsPatientIdMedicalRecordsPostRequest.doctorId) &&
        Objects.equals(this.diagnosis, patientsPatientIdMedicalRecordsPostRequest.diagnosis) &&
        Objects.equals(this.symptoms, patientsPatientIdMedicalRecordsPostRequest.symptoms) &&
        Objects.equals(this.treatment, patientsPatientIdMedicalRecordsPostRequest.treatment) &&
        Objects.equals(this.prescriptions, patientsPatientIdMedicalRecordsPostRequest.prescriptions) &&
        Objects.equals(this.notes, patientsPatientIdMedicalRecordsPostRequest.notes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(doctorId, diagnosis, symptoms, treatment, prescriptions, notes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PatientsPatientIdMedicalRecordsPostRequest {\n");
    sb.append("    doctorId: ").append(toIndentedString(doctorId)).append("\n");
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

