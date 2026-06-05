package com.opspilot.services.api;

import com.opspilot.services.domain.ServiceStatus;
import jakarta.validation.constraints.NotNull;

public record PatchServiceStatusRequest(@NotNull ServiceStatus status) {
}
