package com.opspilot.alerts.repository;

import com.opspilot.alerts.domain.NotificationEvent;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationEventRepository extends JpaRepository<NotificationEvent, UUID> {
}
