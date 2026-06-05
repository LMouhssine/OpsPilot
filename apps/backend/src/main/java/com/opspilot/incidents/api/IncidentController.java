package com.opspilot.incidents.api;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.incidents.application.IncidentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping
    public List<IncidentResponse> list() {
        return incidentService.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS','DEVELOPER')")
    public IncidentResponse create(@Valid @RequestBody CreateIncidentRequest request) {
        return incidentService.create(request);
    }

    @GetMapping("/{id}")
    public IncidentResponse get(@PathVariable UUID id) {
        return incidentService.get(id);
    }

    @PatchMapping("/{id}/acknowledge")
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS','DEVELOPER')")
    public IncidentResponse acknowledge(@PathVariable UUID id) {
        return incidentService.acknowledge(id);
    }

    @PatchMapping("/{id}/resolve")
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS','DEVELOPER')")
    public IncidentResponse resolve(@PathVariable UUID id) {
        return incidentService.resolve(id);
    }

    @PostMapping("/{id}/timeline")
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS','DEVELOPER')")
    public IncidentTimelineEventResponse addTimelineEvent(@PathVariable UUID id, @Valid @RequestBody AddTimelineEventRequest request) {
        return incidentService.addTimelineEvent(id, request);
    }

    @PostMapping("/{id}/ai/summary")
    public AiGeneratedContentResponse summarize(@PathVariable UUID id) {
        return incidentService.summarize(id);
    }

    @PostMapping("/{id}/ai/postmortem")
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS')")
    public AiGeneratedContentResponse generatePostmortem(@PathVariable UUID id) {
        return incidentService.generatePostmortem(id);
    }
}
