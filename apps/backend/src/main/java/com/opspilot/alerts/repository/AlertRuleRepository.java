package com.opspilot.alerts.repository;

import com.opspilot.alerts.domain.AlertRule;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRuleRepository extends JpaRepository<AlertRule, UUID> {
}
