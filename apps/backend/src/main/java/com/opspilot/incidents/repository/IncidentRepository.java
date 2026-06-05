package com.opspilot.incidents.repository;

import com.opspilot.incidents.domain.Incident;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, UUID> {

    List<Incident> findByOrganizationIdOrderByCreatedAtDesc(UUID organizationId);

    Optional<Incident> findByIdAndOrganizationId(UUID id, UUID organizationId);
}
