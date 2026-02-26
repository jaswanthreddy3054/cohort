package com.cognizant.cohort.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public record BulkUploadRequest(
        @NotNull List<EffortLogDTO> effortLogs
) {
}