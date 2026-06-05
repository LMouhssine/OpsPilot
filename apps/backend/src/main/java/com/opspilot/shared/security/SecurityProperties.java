package com.opspilot.shared.security;

import com.opspilot.identity.domain.UserRole;
import java.util.UUID;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "opspilot.security")
public record SecurityProperties(UUID defaultOrganizationId, String defaultUserEmail, UserRole defaultUserRole) {
}
