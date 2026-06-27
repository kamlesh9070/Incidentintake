package com.kamlesh.incidentintake.repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.kamlesh.incidentintake.domain.Incident;
import com.kamlesh.incidentintake.domain.IncidentSeverity;
import com.kamlesh.incidentintake.domain.IncidentStatus;

@Repository
public class IncidentRepository {
    private final ConcurrentMap<String, Incident> incidentsById = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, String> externalReferenceIndex = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1L);

    public Incident save(Incident incident) {
        incidentsById.put(incident.getId(), incident);
        if (incident.getExternalReferenceId() != null && !incident.getExternalReferenceId().isBlank()) {
            externalReferenceIndex.put(incident.getExternalReferenceId(), incident.getId());
        }
        return incident;
    }

    public Optional<Incident> findById(String id) {
        return Optional.ofNullable(incidentsById.get(id));
    }

    public Optional<Incident> findByExternalReferenceId(String externalReferenceId) {
        return Optional.ofNullable(externalReferenceIndex.get(externalReferenceId))
                .flatMap(this::findById);
    }

    public List<Incident> findAll(IncidentSeverity severity, String reportedBy, IncidentStatus status) {
        return incidentsById.values().stream()
                .filter(incident -> severity == null || incident.getSeverity() == severity)
                .filter(incident -> reportedBy == null || reportedBy.isBlank() || incident.getReportedBy().equalsIgnoreCase(reportedBy))
                .filter(incident -> status == null || incident.getStatus() == status)
                .sorted(Comparator.comparing(Incident::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    public String nextId() {
        return "INC-" + sequence.getAndIncrement();
    }
}




