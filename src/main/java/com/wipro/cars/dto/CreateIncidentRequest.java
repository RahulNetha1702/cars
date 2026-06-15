package com.wipro.cars.dto;

import java.time.LocalDate;

import com.wipro.cars.entity.IncidentStatus;
import com.wipro.cars.entity.IncidentType;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

public record CreateIncidentRequest(
        @NotNull IncidentType incidentType,
        @NotNull @PastOrPresent LocalDate incidentDate,
        @DecimalMin("-90.0") @DecimalMax("90.0") double latitude,
        @DecimalMin("-180.0") @DecimalMax("180.0") double longitude,
        @NotBlank @Size(max = 1000) String description,
        @NotNull IncidentStatus status,
        Integer victimId,
        Integer suspectId,
        Integer officerId,
        Integer agencyId) {
}
