package com.cognizant.cohort.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record EffortLogDTO(
        @NotNull String cohortCode,
        @NotNull String empId,
        @NotNull LocalDate logDate,
        @Positive double hours,
        @NotNull String mode,
        String virtualReason,
        String areaOfWork,
        @NotNull String updatedBy
) {
}