package com.kamlesh.incidentintake.dto;

import com.kamlesh.incidentintake.domain.IncidentSeverity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateIncidentRequest(
        @NotBlank(message = "title is required") String title,
        @NotNull(message = "severity is required") IncidentSeverity severity,
        @NotBlank(message = "reportedBy is required") String reportedBy,
        @Size(max = 100, message = "externalReferenceId must be 100 characters or less") String externalReferenceId
) {
}




