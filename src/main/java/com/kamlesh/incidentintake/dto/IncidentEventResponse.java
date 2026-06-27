package com.kamlesh.incidentintake.dto;

import java.time.Instant;

import com.kamlesh.incidentintake.domain.IncidentEvent;
import com.kamlesh.incidentintake.domain.IncidentStatus;

public record IncidentEventResponse(
        String type,
        String description,
        Instant occurredAt,
        IncidentStatus newStatus
) {
    public static IncidentEventResponse from(IncidentEvent event) {
        return new IncidentEventResponse(event.getType(), event.getDescription(), event.getOccurredAt(), event.getNewStatus());
    }
}




