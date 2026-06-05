package com.opspilot.finops.repository;

import com.opspilot.finops.domain.CloudCostRecord;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CloudCostRecordRepository extends JpaRepository<CloudCostRecord, UUID> {

    List<CloudCostRecord> findByOrganizationIdAndUsageDateBetween(UUID organizationId, LocalDate startInclusive, LocalDate endInclusive);
}
