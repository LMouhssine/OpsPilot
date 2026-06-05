package com.opspilot.shared.security;

import com.opspilot.identity.domain.UserRole;
import java.util.UUID;

public record CurrentUser(UUID organizationId, String email, UserRole role) {
}
