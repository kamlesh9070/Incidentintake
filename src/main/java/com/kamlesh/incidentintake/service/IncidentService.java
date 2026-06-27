package com.kamlesh.incidentintake.service;

import java.time.Instant;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.kamlesh.incidentintake.domain.Incident;
import com.kamlesh.incidentintake.domain.IncidentEvent;
import com.kamlesh.incidentintake.domain.IncidentSeverity;
import com.kamlesh.incidentintake.domain.IncidentStatus;
import com.kamlesh.incidentintake.dto.AddLifecycleEventRequest;
import com.kamlesh.incidentintake.dto.CreateIncidentRequest;
import com.kamlesh.incidentintake.dto.IncidentResponse;
import com.kamlesh.incidentintake.exception.ResourceNotFoundException;
import com.kamlesh.incidentintake.repository.IncidentRepository;

@Service
public class IncidentService {
    private static final Logger log = LoggerFactory.getLogger(IncidentService.class);

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public IncidentResponse createIncident(CreateIncidentRequest request) {
        if (request.externalReferenceId() != null && !request.externalReferenceId().isBlank()) {
            return incidentRepository.findByExternalReferenceId(request.externalReferenceId())
                    .map(existing -> {
                        log.warn("incident.duplicate_external_reference externalReferenceId={} incidentId={}", request.externalReferenceId(), existing.getId());
                        return IncidentResponse.from(existing, true);
                    })
                    .orElseGet(() -> createNewIncident(request));
        }
        return createNewIncident(request);
    }

    public IncidentResponse getIncident(String id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident with id '" + id + "' was not found"));
        return IncidentResponse.from(incident, false);
    }

    public List<IncidentResponse> listIncidents(IncidentSeverity severity, String reportedBy, IncidentStatus status) {
        return incidentRepository.findAll(severity, reportedBy, status).stream()
                .map(incident -> IncidentResponse.from(incident, false))
                .toList();
    }

    public IncidentResponse addLifecycleEvent(String id, AddLifecycleEventRequest request) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident with id '" + id + "' was not found"));

        Instant occurredAt = Instant.now();
        IncidentStatus nextStatus = request.newStatus() != null ? request.newStatus() : incident.getStatus();
        incident.setStatus(nextStatus);
        incident.setUpdatedAt(occurredAt);
        incident.addTimelineEvent(new IncidentEvent(request.type(), request.description(), occurredAt, nextStatus));
        incidentRepository.save(incident);

        log.info("incident.lifecycle_event_added incidentId={} type={} newStatus={} description={}", incident.getId(), request.type(), nextStatus, request.description());
        return IncidentResponse.from(incident, false);
    }

    private IncidentResponse createNewIncident(CreateIncidentRequest request) {
        Incident incident = new Incident();
        incident.setId(incidentRepository.nextId());
        incident.setTitle(request.title());
        incident.setSeverity(request.severity());
        incident.setReportedBy(request.reportedBy());
        incident.setExternalReferenceId(request.externalReferenceId());
        incident.setStatus(IncidentStatus.REPORTED);
        Instant createdAt = Instant.now();
        incident.setCreatedAt(createdAt);
        incident.setUpdatedAt(createdAt);
        incident.addTimelineEvent(new IncidentEvent("CREATED", "Incident reported by " + request.reportedBy(), createdAt, IncidentStatus.REPORTED));

        incidentRepository.save(incident);
        log.info("incident.created incidentId={} severity={} reportedBy={} externalReferenceId={}", incident.getId(), incident.getSeverity(), incident.getReportedBy(), incident.getExternalReferenceId());
        return IncidentResponse.from(incident, false);
    }
}




