package com.opspilot.services.application;

import com.opspilot.audit.application.AuditService;
import com.opspilot.organizations.domain.Organization;
import com.opspilot.organizations.repository.OrganizationRepository;
import com.opspilot.services.api.CreateServiceRequest;
import com.opspilot.services.api.PatchServiceStatusRequest;
import com.opspilot.services.api.ServiceResponse;
import com.opspilot.services.domain.MonitoredService;
import com.opspilot.services.repository.MonitoredServiceRepository;
import com.opspilot.shared.error.ResourceNotFoundException;
import com.opspilot.shared.security.CurrentUser;
import com.opspilot.shared.security.CurrentUserContext;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MonitoredServiceManagementService {

    private final MonitoredServiceRepository monitoredServiceRepository;
    private final OrganizationRepository organizationRepository;
    private final AuditService auditService;

    public MonitoredServiceManagementService(
        MonitoredServiceRepository monitoredServiceRepository,
        OrganizationRepository organizationRepository,
        AuditService auditService
    ) {
        this.monitoredServiceRepository = monitoredServiceRepository;
        this.organizationRepository = organizationRepository;
        this.auditService = auditService;
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> list() {
        return monitoredServiceRepository.findByOrganizationIdOrderByNameAsc(currentOrganizationId()).stream()
            .map(ServiceResponse::from)
            .toList();
    }

    @Transactional(readOnly = true)
    public ServiceResponse get(UUID id) {
        return ServiceResponse.from(getTenantService(id));
    }

    @Transactional
    public ServiceResponse create(CreateServiceRequest request) {
        CurrentUser user = CurrentUserContext.get();
        Organization organization = organizationRepository.findById(user.organizationId())
            .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + user.organizationId()));
        MonitoredService service = new MonitoredService();
        service.setOrganization(organization);
        service.setName(request.name());
        service.setDescription(request.description());
        service.setEnvironment(request.environment());
        service.setOwner(request.owner());
        service.setHealthcheckUrl(request.healthcheckUrl());
        MonitoredService saved = monitoredServiceRepository.save(service);
        auditService.record(user.organizationId(), "service.created", "MonitoredService", saved.getId(), "Created service " + saved.getName());
        return ServiceResponse.from(saved);
    }

    @Transactional
    public ServiceResponse updateStatus(UUID id, PatchServiceStatusRequest request) {
        MonitoredService service = getTenantService(id);
        service.setStatus(request.status());
        auditService.record(currentOrganizationId(), "service.status_updated", "MonitoredService", id, "Updated status to " + request.status());
        return ServiceResponse.from(service);
    }

    @Transactional(readOnly = true)
    public MonitoredService getTenantService(UUID id) {
        return monitoredServiceRepository.findByIdAndOrganizationId(id, currentOrganizationId())
            .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + id));
    }

    private UUID currentOrganizationId() {
        return CurrentUserContext.get().organizationId();
    }
}
