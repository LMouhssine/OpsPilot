package com.opspilot.incidents.repository;

import com.opspilot.incidents.domain.IncidentTimelineEvent;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentTimelineEventRepository extends JpaRepository<IncidentTimelineEvent, UUID> {

    List<IncidentTimelineEvent> findByIncidentIdOrderByCreatedAtAsc(UUID incidentId);
}
