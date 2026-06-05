package com.opspilot.audit.api;

import com.opspilot.audit.domain.AuditLog;
import java.time.Instant;
import java.util.UUID;

public record AuditLogResponse(UUID id, String actorEmail, String action, String targetType, UUID targetId, String details, Instant createdAt) {

    public static AuditLogResponse from(AuditLog auditLog) {
        return new AuditLogResponse(
            auditLog.getId(),
            auditLog.getActorEmail(),
            auditLog.getAction(),
            auditLog.getTargetType(),
            auditLog.getTargetId(),
            auditLog.getDetails(),
            auditLog.getCreatedAt()
        );
    }
}
