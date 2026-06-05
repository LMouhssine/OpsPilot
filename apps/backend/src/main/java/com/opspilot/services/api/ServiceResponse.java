package com.opspilot.services.api;

import com.opspilot.services.domain.MonitoredService;
import com.opspilot.services.domain.ServiceEnvironment;
import com.opspilot.services.domain.ServiceStatus;
import java.time.Instant;
import java.util.UUID;

public record ServiceResponse(
    UUID id,
    String name,
    String description,
    ServiceEnvironment environment,
    String owner,
    String healthcheckUrl,
    ServiceStatus status,
    Instant createdAt,
    Instant updatedAt
) {
    public static ServiceResponse from(MonitoredService service) {
        return new ServiceResponse(
            service.getId(),
            service.getName(),
            service.getDescription(),
            service.getEnvironment(),
            service.getOwner(),
            service.getHealthcheckUrl(),
            service.getStatus(),
            service.getCreatedAt(),
            service.getUpdatedAt()
        );
    }
}
