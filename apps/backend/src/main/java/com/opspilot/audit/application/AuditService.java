package com.opspilot.audit.application;

import com.opspilot.audit.api.AuditLogResponse;
import com.opspilot.audit.domain.AuditLog;
import com.opspilot.audit.repository.AuditLogRepository;
import com.opspilot.organizations.domain.Organization;
import com.opspilot.organizations.repository.OrganizationRepository;
import com.opspilot.shared.error.ResourceNotFoundException;
import com.opspilot.shared.security.CurrentUserContext;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;
    private final OrganizationRepository organizationRepository;

    public AuditService(AuditLogRepository auditLogRepository, OrganizationRepository organizationRepository) {
        this.auditLogRepository = auditLogRepository;
        this.organizationRepository = organizationRepository;
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> list() {
        return auditLogRepository.findByOrganizationIdOrderByCreatedAtDesc(CurrentUserContext.get().organizationId()).stream()
            .map(AuditLogResponse::from)
            .toList();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void record(UUID organizationId, String action, String targetType, UUID targetId, String details) {
        Organization organization = organizationRepository.findById(organizationId)
            .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + organizationId));
        AuditLog auditLog = new AuditLog(
            organization,
            CurrentUserContext.get().email(),
            action,
            targetType,
            targetId,
            details
        );
        auditLogRepository.save(auditLog);
    }
}
