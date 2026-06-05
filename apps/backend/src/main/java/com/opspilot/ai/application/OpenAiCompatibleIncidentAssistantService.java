package com.opspilot.ai.application;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.incidents.domain.Incident;
import java.time.Instant;
import java.util.List;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "opspilot.ai", name = "provider", havingValue = "openai-compatible")
public class OpenAiCompatibleIncidentAssistantService implements AiIncidentAssistantService {

    @Override
    public AiGeneratedContentResponse summarize(Incident incident, List<String> timelineMessages) {
        return unavailable();
    }

    @Override
    public AiGeneratedContentResponse generatePostmortem(Incident incident, List<String> timelineMessages) {
        return unavailable();
    }

    private AiGeneratedContentResponse unavailable() {
        return new AiGeneratedContentResponse(
            "openai-compatible",
            "OpenAI-compatible provider is intentionally disabled in the MVP implementation until an explicit integration is configured.",
            Instant.now()
        );
    }
}
