package com.kamlesh.incidentintake.domain;

import java.time.Instant;

public class IncidentEvent {
    private String type;
    private String description;
    private Instant occurredAt;
    private IncidentStatus newStatus;

    public IncidentEvent() {
    }

    public IncidentEvent(String type, String description, Instant occurredAt, IncidentStatus newStatus) {
        this.type = type;
        this.description = description;
        this.occurredAt = occurredAt;
        this.newStatus = newStatus;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
    }

    public IncidentStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(IncidentStatus newStatus) {
        this.newStatus = newStatus;
    }
}




