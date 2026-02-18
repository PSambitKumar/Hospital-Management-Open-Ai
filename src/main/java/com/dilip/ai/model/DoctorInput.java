package com.dilip.ai.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * DoctorInput
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.10.0")
public class DoctorInput {

  private String firstName;

  private String lastName;

  private String specialization;

  private String phone;

  private String email;

  private String qualification;

  private Integer experience;

  private BigDecimal consultationFee;

  private String availability;

  public DoctorInput() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public DoctorInput(String firstName, String lastName, String specialization, String phone, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.specialization = specialization;
    this.phone = phone;
    this.email = email;
  }

  public DoctorInput firstName(String firstName) {
    this.firstName = firstName;
    return this;
  }

  /**
   * Get firstName
   * @return firstName
   */
  @NotNull 
  @Schema(name = "firstName", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("firstName")
  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public DoctorInput lastName(String lastName) {
    this.lastName = lastName;
    return this;
  }

  /**
   * Get lastName
   * @return lastName
   */
  @NotNull 
  @Schema(name = "lastName", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("lastName")
  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public DoctorInput specialization(String specialization) {
    this.specialization = specialization;
    return this;
  }

  /**
   * Get specialization
   * @return specialization
   */
  @NotNull 
  @Schema(name = "specialization", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("specialization")
  public String getSpecialization() {
    return specialization;
  }

  public void setSpecialization(String specialization) {
    this.specialization = specialization;
  }

  public DoctorInput phone(String phone) {
    this.phone = phone;
    return this;
  }

  /**
   * Get phone
   * @return phone
   */
  @NotNull 
  @Schema(name = "phone", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("phone")
  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public DoctorInput email(String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  @NotNull @jakarta.validation.constraints.Email 
  @Schema(name = "email", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("email")
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public DoctorInput qualification(String qualification) {
    this.qualification = qualification;
    return this;
  }

  /**
   * Get qualification
   * @return qualification
   */
  
  @Schema(name = "qualification", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("qualification")
  public String getQualification() {
    return qualification;
  }

  public void setQualification(String qualification) {
    this.qualification = qualification;
  }

  public DoctorInput experience(Integer experience) {
    this.experience = experience;
    return this;
  }

  /**
   * Get experience
   * @return experience
   */
  
  @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("experience")
  public Integer getExperience() {
    return experience;
  }

  public void setExperience(Integer experience) {
    this.experience = experience;
  }

  public DoctorInput consultationFee(BigDecimal consultationFee) {
    this.consultationFee = consultationFee;
    return this;
  }

  /**
   * Get consultationFee
   * @return consultationFee
   */
  @Valid 
  @Schema(name = "consultationFee", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("consultationFee")
  public BigDecimal getConsultationFee() {
    return consultationFee;
  }

  public void setConsultationFee(BigDecimal consultationFee) {
    this.consultationFee = consultationFee;
  }

  public DoctorInput availability(String availability) {
    this.availability = availability;
    return this;
  }

  /**
   * Get availability
   * @return availability
   */
  
  @Schema(name = "availability", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("availability")
  public String getAvailability() {
    return availability;
  }

  public void setAvailability(String availability) {
    this.availability = availability;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DoctorInput doctorInput = (DoctorInput) o;
    return Objects.equals(this.firstName, doctorInput.firstName) &&
        Objects.equals(this.lastName, doctorInput.lastName) &&
        Objects.equals(this.specialization, doctorInput.specialization) &&
        Objects.equals(this.phone, doctorInput.phone) &&
        Objects.equals(this.email, doctorInput.email) &&
        Objects.equals(this.qualification, doctorInput.qualification) &&
        Objects.equals(this.experience, doctorInput.experience) &&
        Objects.equals(this.consultationFee, doctorInput.consultationFee) &&
        Objects.equals(this.availability, doctorInput.availability);
  }

  @Override
  public int hashCode() {
    return Objects.hash(firstName, lastName, specialization, phone, email, qualification, experience, consultationFee, availability);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DoctorInput {\n");
    sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
    sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
    sb.append("    specialization: ").append(toIndentedString(specialization)).append("\n");
    sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    qualification: ").append(toIndentedString(qualification)).append("\n");
    sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
    sb.append("    consultationFee: ").append(toIndentedString(consultationFee)).append("\n");
    sb.append("    availability: ").append(toIndentedString(availability)).append("\n");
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

