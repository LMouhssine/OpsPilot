package com.opspilot.incidents.api;

import com.opspilot.incidents.domain.IncidentSeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record CreateIncidentRequest(
    @NotNull UUID serviceId,
    @NotBlank @Size(max = 160) String title,
    @NotBlank @Size(max = 2000) String description,
    @NotNull IncidentSeverity severity,
    @NotBlank @Size(max = 160) String assignedTo
) {
}
