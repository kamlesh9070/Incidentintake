package com.kamlesh.incidentintake.dto;

import com.kamlesh.incidentintake.domain.IncidentStatus;

import jakarta.validation.constraints.NotBlank;

public record AddLifecycleEventRequest(
        @NotBlank(message = "type is required") String type,
        @NotBlank(message = "description is required") String description,
        IncidentStatus newStatus
) {
}




