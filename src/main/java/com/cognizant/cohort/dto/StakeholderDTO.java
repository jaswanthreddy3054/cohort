package com.cognizant.cohort.dto;

import jakarta.validation.constraints.NotNull;

public record StakeholderDTO(
        @NotNull String empId,
        @NotNull String name,
        String email,
        @NotNull String type
) {
}