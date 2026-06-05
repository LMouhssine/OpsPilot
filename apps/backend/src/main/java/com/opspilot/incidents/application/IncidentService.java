package com.opspilot.incidents.application;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.ai.application.AiIncidentAssistantService;
import com.opspilot.audit.application.AuditService;
import com.opspilot.incidents.api.AddTimelineEventRequest;
import com.opspilot.incidents.api.CreateIncidentRequest;
import com.opspilot.incidents.api.IncidentResponse;
import com.opspilot.incidents.api.IncidentTimelineEventResponse;
import com.opspilot.incidents.domain.Incident;
import com.opspilot.incidents.domain.IncidentTimelineEvent;
import com.opspilot.incidents.repository.IncidentRepository;
import com.opspilot.incidents.repository.IncidentTimelineEventRepository;
import com.opspilot.organizations.domain.Organization;
import com.opspilot.organizations.repository.OrganizationRepository;
import com.opspilot.services.domain.MonitoredService;
import com.opspilot.services.repository.MonitoredServiceRepository;
import com.opspilot.shared.error.ResourceNotFoundException;
import com.opspilot.shared.security.CurrentUser;
import com.opspilot.shared.security.CurrentUserContext;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final IncidentTimelineEventRepository timelineEventRepository;
    private final OrganizationRepository organizationRepository;
    private final MonitoredServiceRepository monitoredServiceRepository;
    private final AuditService auditService;
    private final AiIncidentAssistantService aiIncidentAssistantService;

    public IncidentService(
        IncidentRepository incidentRepository,
        IncidentTimelineEventRepository timelineEventRepository,
        OrganizationRepository organizationRepository,
        MonitoredServiceRepository monitoredServiceRepository,
        AuditService auditService,
        AiIncidentAssistantService aiIncidentAssistantService
    ) {
        this.incidentRepository = incidentRepository;
        this.timelineEventRepository = timelineEventRepository;
        this.organizationRepository = organizationRepository;
        this.monitoredServiceRepository = monitoredServiceRepository;
        this.auditService = auditService;
        this.aiIncidentAssistantService = aiIncidentAssistantService;
    }

    @Transactional(readOnly = true)
    public List<IncidentResponse> list() {
        return incidentRepository.findByOrganizationIdOrderByCreatedAtDesc(currentOrganizationId()).stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public IncidentResponse get(UUID id) {
        return toResponse(getTenantIncident(id));
    }

    @Transactional
    public IncidentResponse create(CreateIncidentRequest request) {
        CurrentUser user = CurrentUserContext.get();
        Organization organization = organizationRepository.findById(user.organizationId())
            .orElseThrow(() -> new ResourceNotFoundException("Organization not found: " + user.organizationId()));
        MonitoredService service = monitoredServiceRepository.findByIdAndOrganizationId(request.serviceId(), user.organizationId())
            .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + request.serviceId()));

        Incident incident = new Incident();
        incident.setOrganization(organization);
        incident.setService(service);
        incident.setTitle(request.title());
        incident.setDescription(request.description());
        incident.setSeverity(request.severity());
        incident.setAssignedTo(request.assignedTo());
        Incident saved = incidentRepository.save(incident);
        timelineEventRepository.save(new IncidentTimelineEvent(saved, "CREATED", "Incident created", user.email()));
        auditService.record(user.organizationId(), "incident.created", "Incident", saved.getId(), "Created incident " + saved.getTitle());
        return toResponse(saved);
    }

    @Transactional
    public IncidentResponse acknowledge(UUID id) {
        Incident incident = getTenantIncident(id);
        incident.acknowledge(Instant.now());
        timelineEventRepository.save(new IncidentTimelineEvent(incident, "ACKNOWLEDGED", "Incident acknowledged", CurrentUserContext.get().email()));
        auditService.record(currentOrganizationId(), "incident.acknowledged", "Incident", id, "Acknowledged incident");
        return toResponse(incident);
    }

    @Transactional
    public IncidentResponse resolve(UUID id) {
        Incident incident = getTenantIncident(id);
        incident.resolve(Instant.now());
        timelineEventRepository.save(new IncidentTimelineEvent(incident, "RESOLVED", "Incident resolved", CurrentUserContext.get().email()));
        auditService.record(currentOrganizationId(), "incident.resolved", "Incident", id, "Resolved incident");
        return toResponse(incident);
    }

    @Transactional
    public IncidentTimelineEventResponse addTimelineEvent(UUID id, AddTimelineEventRequest request) {
        Incident incident = getTenantIncident(id);
        IncidentTimelineEvent event = timelineEventRepository.save(
            new IncidentTimelineEvent(incident, request.eventType(), request.message(), CurrentUserContext.get().email())
        );
        auditService.record(currentOrganizationId(), "incident.timeline_added", "Incident", id, "Added timeline event " + request.eventType());
        return IncidentTimelineEventResponse.from(event);
    }

    @Transactional(readOnly = true)
    public AiGeneratedContentResponse summarize(UUID id) {
        Incident incident = getTenantIncident(id);
        return aiIncidentAssistantService.summarize(incident, timelineMessages(incident));
    }

    @Transactional
    public AiGeneratedContentResponse generatePostmortem(UUID id) {
        Incident incident = getTenantIncident(id);
        AiGeneratedContentResponse response = aiIncidentAssistantService.generatePostmortem(incident, timelineMessages(incident));
        incident.setPostmortemMarkdown(response.content());
        auditService.record(currentOrganizationId(), "incident.postmortem_generated", "Incident", id, "Generated post-mortem with fake AI provider");
        return response;
    }

    private Incident getTenantIncident(UUID id) {
        return incidentRepository.findByIdAndOrganizationId(id, currentOrganizationId())
            .orElseThrow(() -> new ResourceNotFoundException("Incident not found: " + id));
    }

    private IncidentResponse toResponse(Incident incident) {
        List<IncidentTimelineEventResponse> timeline = timelineEventRepository.findByIncidentIdOrderByCreatedAtAsc(incident.getId()).stream()
            .map(IncidentTimelineEventResponse::from)
            .toList();
        return IncidentResponse.from(incident, timeline);
    }

    private List<String> timelineMessages(Incident incident) {
        return timelineEventRepository.findByIncidentIdOrderByCreatedAtAsc(incident.getId()).stream()
            .map(event -> event.getEventType() + ": " + event.getMessage())
            .toList();
    }

    private UUID currentOrganizationId() {
        return CurrentUserContext.get().organizationId();
    }
}
