package com.opspilot.incidents.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "incident_timeline_events")
public class IncidentTimelineEvent {

    @Id
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "incident_id", nullable = false)
    private Incident incident;

    @Column(nullable = false, length = 80)
    private String eventType;

    @Column(nullable = false, length = 2000)
    private String message;

    @Column(nullable = false, length = 255)
    private String createdBy;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected IncidentTimelineEvent() {
    }

    public IncidentTimelineEvent(Incident incident, String eventType, String message, String createdBy) {
        this.incident = incident;
        this.eventType = eventType;
        this.message = message;
        this.createdBy = createdBy;
    }

    public UUID getId() {
        return id;
    }

    public String getEventType() {
        return eventType;
    }

    public String getMessage() {
        return message;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
