package com.opspilot.organizations.application;

import com.opspilot.audit.application.AuditService;
import com.opspilot.organizations.api.CreateOrganizationRequest;
import com.opspilot.organizations.api.OrganizationResponse;
import com.opspilot.organizations.domain.Organization;
import com.opspilot.organizations.repository.OrganizationRepository;
import com.opspilot.shared.error.ResourceNotFoundException;
import com.opspilot.shared.security.CurrentUserContext;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final AuditService auditService;

    public OrganizationService(OrganizationRepository organizationRepository, AuditService auditService) {
        this.organizationRepository = organizationRepository;
        this.auditService = auditService;
    }

    @Transactional(readOnly = true)
    public List<OrganizationResponse> listCurrentOrganization() {
        UUID organizationId = CurrentUserContext.get().organizationId();
        return List.of(OrganizationResponse.from(getCurrentOrganization(organizationId)));
    }

    @Transactional
    public OrganizationResponse create(CreateOrganizationRequest request) {
        Organization organization = organizationRepository.save(new Organization(request.name(), request.slug()));
        auditService.record(organization.getId(), "organization.created", "Organization", organization.getId(), "Created organization " + organization.getSlug());
        return OrganizationResponse.from(organization);
    }

    @Transactional(readOnly = true)
    public Organization getCurrentOrganization(UUID organizationId) {
        return organizationRepository.findById(organizationId)
            .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + organizationId));
    }
}
