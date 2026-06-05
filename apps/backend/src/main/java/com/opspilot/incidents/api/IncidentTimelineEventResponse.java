package com.opspilot.incidents.api;

import com.opspilot.incidents.domain.IncidentTimelineEvent;
import java.time.Instant;
import java.util.UUID;

public record IncidentTimelineEventResponse(UUID id, String eventType, String message, String createdBy, Instant createdAt) {

    public static IncidentTimelineEventResponse from(IncidentTimelineEvent event) {
        return new IncidentTimelineEventResponse(
            event.getId(),
            event.getEventType(),
            event.getMessage(),
            event.getCreatedBy(),
            event.getCreatedAt()
        );
    }
}
