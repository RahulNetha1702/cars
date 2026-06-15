package com.wipro.cars.dto;

import com.wipro.cars.entity.IncidentStatus;

import jakarta.validation.constraints.NotNull;

public record UpdateIncidentStatusRequest(@NotNull IncidentStatus status) {
}
