package com.opspilot.incidents.api;

import com.opspilot.incidents.domain.Incident;
import com.opspilot.incidents.domain.IncidentSeverity;
import com.opspilot.incidents.domain.IncidentStatus;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record IncidentResponse(
    UUID id,
    UUID serviceId,
    String serviceName,
    String title,
    String description,
    IncidentSeverity severity,
    IncidentStatus status,
    String assignedTo,
    String postmortemMarkdown,
    Instant createdAt,
    Instant acknowledgedAt,
    Instant resolvedAt,
    List<IncidentTimelineEventResponse> timeline
) {
    public static IncidentResponse from(Incident incident, List<IncidentTimelineEventResponse> timeline) {
        return new IncidentResponse(
            incident.getId(),
            incident.getService().getId(),
            incident.getService().getName(),
            incident.getTitle(),
            incident.getDescription(),
            incident.getSeverity(),
            incident.getStatus(),
            incident.getAssignedTo(),
            incident.getPostmortemMarkdown(),
            incident.getCreatedAt(),
            incident.getAcknowledgedAt(),
            incident.getResolvedAt(),
            timeline
        );
    }
}
