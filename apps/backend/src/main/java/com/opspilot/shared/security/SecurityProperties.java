package com.opspilot.shared.security;

import com.opspilot.identity.domain.UserRole;
import java.util.List;
import java.util.UUID;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "opspilot.security")
public record SecurityProperties(
    UUID defaultOrganizationId,
    String defaultUserEmail,
    UserRole defaultUserRole,
    List<String> allowedOriginPatterns
) {

    public SecurityProperties {
        if (allowedOriginPatterns == null || allowedOriginPatterns.isEmpty()) {
            allowedOriginPatterns = List.of("http://localhost:3000", "http://127.0.0.1:3000");
        }
    }
}
