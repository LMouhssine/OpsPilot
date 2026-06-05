package com.opspilot.services.repository;

import com.opspilot.services.domain.MonitoredService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitoredServiceRepository extends JpaRepository<MonitoredService, UUID> {

    List<MonitoredService> findByOrganizationIdOrderByNameAsc(UUID organizationId);

    Optional<MonitoredService> findByIdAndOrganizationId(UUID id, UUID organizationId);
}
