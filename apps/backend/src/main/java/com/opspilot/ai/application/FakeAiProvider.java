package com.opspilot.ai.application;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.incidents.domain.Incident;
import java.time.Instant;
import java.util.List;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "opspilot.ai", name = "provider", havingValue = "fake", matchIfMissing = true)
public class FakeAiProvider implements AiIncidentAssistantService {

    @Override
    public AiGeneratedContentResponse summarize(Incident incident, List<String> timelineMessages) {
        String content = """
            Incident %s (%s) is currently %s and impacts %s. The likely focus is restoring service health, validating recent changes, and keeping stakeholders informed. Timeline entries reviewed: %d.
            """.formatted(
            incident.getTitle(),
            incident.getSeverity(),
            incident.getStatus(),
            incident.getService().getName(),
            timelineMessages.size()
        ).trim();
        return new AiGeneratedContentResponse("fake", content, Instant.now());
    }

    @Override
    public AiGeneratedContentResponse generatePostmortem(Incident incident, List<String> timelineMessages) {
        String content = """
            # Post-mortem: %s

            ## Summary
            %s impacted `%s` with severity `%s`.

            ## Probable Causes
            - Recent deployment or configuration drift.
            - Dependency degradation.
            - Capacity or budget-related pressure.

            ## Customer Impact
            Service health moved away from normal operation and required incident response.

            ## Timeline Notes
            %s

            ## Follow-up Actions
            - Add or refine service-level alerts.
            - Review recent operational changes.
            - Confirm monitoring and runbook coverage.
            """.formatted(
            incident.getTitle(),
            incident.getDescription(),
            incident.getService().getName(),
            incident.getSeverity(),
            timelineMessages.isEmpty() ? "- No timeline entries were attached." : "- " + String.join("\n- ", timelineMessages)
        ).trim();
        return new AiGeneratedContentResponse("fake", content, Instant.now());
    }
}
