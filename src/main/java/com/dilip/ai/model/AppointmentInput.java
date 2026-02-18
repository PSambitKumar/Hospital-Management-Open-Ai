package com.dilip.ai.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AppointmentInput
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.10.0")
public class AppointmentInput {

  private String patientId;

  private String doctorId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate appointmentDate;

  private String appointmentTime;

  private String reason;

  private String notes;

  public AppointmentInput() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public AppointmentInput(String patientId, String doctorId, LocalDate appointmentDate, String appointmentTime, String reason) {
    this.patientId = patientId;
    this.doctorId = doctorId;
    this.appointmentDate = appointmentDate;
    this.appointmentTime = appointmentTime;
    this.reason = reason;
  }

  public AppointmentInput patientId(String patientId) {
    this.patientId = patientId;
    return this;
  }

  /**
   * Get patientId
   * @return patientId
   */
  @NotNull 
  @Schema(name = "patientId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("patientId")
  public String getPatientId() {
    return patientId;
  }

  public void setPatientId(String patientId) {
    this.patientId = patientId;
  }

  public AppointmentInput doctorId(String doctorId) {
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

  public AppointmentInput appointmentDate(LocalDate appointmentDate) {
    this.appointmentDate = appointmentDate;
    return this;
  }

  /**
   * Get appointmentDate
   * @return appointmentDate
   */
  @NotNull @Valid 
  @Schema(name = "appointmentDate", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("appointmentDate")
  public LocalDate getAppointmentDate() {
    return appointmentDate;
  }

  public void setAppointmentDate(LocalDate appointmentDate) {
    this.appointmentDate = appointmentDate;
  }

  public AppointmentInput appointmentTime(String appointmentTime) {
    this.appointmentTime = appointmentTime;
    return this;
  }

  /**
   * Get appointmentTime
   * @return appointmentTime
   */
  @NotNull 
  @Schema(name = "appointmentTime", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("appointmentTime")
  public String getAppointmentTime() {
    return appointmentTime;
  }

  public void setAppointmentTime(String appointmentTime) {
    this.appointmentTime = appointmentTime;
  }

  public AppointmentInput reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Get reason
   * @return reason
   */
  @NotNull 
  @Schema(name = "reason", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("reason")
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public AppointmentInput notes(String notes) {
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
    AppointmentInput appointmentInput = (AppointmentInput) o;
    return Objects.equals(this.patientId, appointmentInput.patientId) &&
        Objects.equals(this.doctorId, appointmentInput.doctorId) &&
        Objects.equals(this.appointmentDate, appointmentInput.appointmentDate) &&
        Objects.equals(this.appointmentTime, appointmentInput.appointmentTime) &&
        Objects.equals(this.reason, appointmentInput.reason) &&
        Objects.equals(this.notes, appointmentInput.notes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(patientId, doctorId, appointmentDate, appointmentTime, reason, notes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AppointmentInput {\n");
    sb.append("    patientId: ").append(toIndentedString(patientId)).append("\n");
    sb.append("    doctorId: ").append(toIndentedString(doctorId)).append("\n");
    sb.append("    appointmentDate: ").append(toIndentedString(appointmentDate)).append("\n");
    sb.append("    appointmentTime: ").append(toIndentedString(appointmentTime)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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

