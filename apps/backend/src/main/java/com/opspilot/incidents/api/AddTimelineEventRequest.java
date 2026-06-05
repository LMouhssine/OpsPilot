package com.opspilot.incidents.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddTimelineEventRequest(
    @NotBlank @Size(max = 80) String eventType,
    @NotBlank @Size(max = 2000) String message
) {
}
