package com.kamlesh.incidentintake.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Incident {
    private String id;
    private String title;
    private IncidentSeverity severity;
    private String reportedBy;
    private String externalReferenceId;
    private IncidentStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private List<IncidentEvent> timeline = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(IncidentSeverity severity) {
        this.severity = severity;
    }

    public String getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    }

    public String getExternalReferenceId() {
        return externalReferenceId;
    }

    public void setExternalReferenceId(String externalReferenceId) {
        this.externalReferenceId = externalReferenceId;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public void setStatus(IncidentStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<IncidentEvent> getTimeline() {
        return timeline;
    }

    public void setTimeline(List<IncidentEvent> timeline) {
        this.timeline = timeline;
    }

    public void addTimelineEvent(IncidentEvent event) {
        this.timeline.add(event);
    }
}




