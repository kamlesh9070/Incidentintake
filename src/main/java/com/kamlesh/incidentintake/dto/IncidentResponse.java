package com.kamlesh.incidentintake.dto;

import java.time.Instant;
import java.util.List;

import com.kamlesh.incidentintake.domain.Incident;
import com.kamlesh.incidentintake.domain.IncidentSeverity;
import com.kamlesh.incidentintake.domain.IncidentStatus;

public record IncidentResponse(
        String id,
        String title,
        IncidentSeverity severity,
        String reportedBy,
        String externalReferenceId,
        IncidentStatus status,
        Instant createdAt,
        Instant updatedAt,
        List<IncidentEventResponse> timeline,
        boolean duplicate
) {
    public static IncidentResponse from(Incident incident, boolean duplicate) {
        return new IncidentResponse(
                incident.getId(),
                incident.getTitle(),
                incident.getSeverity(),
                incident.getReportedBy(),
                incident.getExternalReferenceId(),
                incident.getStatus(),
                incident.getCreatedAt(),
                incident.getUpdatedAt(),
                incident.getTimeline().stream().map(IncidentEventResponse::from).toList(),
                duplicate
        );
    }
}




