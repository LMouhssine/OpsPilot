package com.opspilot.services.api;

import com.opspilot.services.application.MonitoredServiceManagementService;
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
@RequestMapping("/api/services")
public class MonitoredServiceController {

    private final MonitoredServiceManagementService monitoredServiceManagementService;

    public MonitoredServiceController(MonitoredServiceManagementService monitoredServiceManagementService) {
        this.monitoredServiceManagementService = monitoredServiceManagementService;
    }

    @GetMapping
    public List<ServiceResponse> list() {
        return monitoredServiceManagementService.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS')")
    public ServiceResponse create(@Valid @RequestBody CreateServiceRequest request) {
        return monitoredServiceManagementService.create(request);
    }

    @GetMapping("/{id}")
    public ServiceResponse get(@PathVariable UUID id) {
        return monitoredServiceManagementService.get(id);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','DEVOPS')")
    public ServiceResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody PatchServiceStatusRequest request) {
        return monitoredServiceManagementService.updateStatus(id, request);
    }
}
