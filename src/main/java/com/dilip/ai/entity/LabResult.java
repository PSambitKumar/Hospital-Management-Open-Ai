package com.dilip.ai.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LabResult {
    private String testName;
    private String result;
    private String normalRange;
    private String unit;
    private LocalDate testDate;
    private String performedBy;
    private String remarks;
}