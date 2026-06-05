package com.opspilot.services.api;

import com.opspilot.services.domain.ServiceEnvironment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateServiceRequest(
    @NotBlank @Size(max = 120) String name,
    @NotBlank @Size(max = 1000) String description,
    @NotNull ServiceEnvironment environment,
    @NotBlank @Size(max = 120) String owner,
    @NotBlank @Size(max = 500) String healthcheckUrl
) {
}
