package com.opspilot.ai.application;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.incidents.domain.Incident;
import java.util.List;

public interface AiIncidentAssistantService {

    AiGeneratedContentResponse summarize(Incident incident, List<String> timelineMessages);

    AiGeneratedContentResponse generatePostmortem(Incident incident, List<String> timelineMessages);
}
