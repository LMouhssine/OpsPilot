package com.opspilot.ai;

import static org.assertj.core.api.Assertions.assertThat;

import com.opspilot.ai.api.AiGeneratedContentResponse;
import com.opspilot.ai.application.FakeAiProvider;
import com.opspilot.incidents.domain.Incident;
import com.opspilot.incidents.domain.IncidentSeverity;
import com.opspilot.services.domain.MonitoredService;
import java.util.List;
import org.junit.jupiter.api.Test;

class FakeAiProviderTest {

    @Test
    void generatesDeterministicIncidentSummary() {
        MonitoredService service = new MonitoredService();
        service.setName("Checkout API");

        Incident incident = new Incident();
        incident.setService(service);
        incident.setTitle("Checkout latency spike");
        incident.setDescription("P95 latency increased.");
        incident.setSeverity(IncidentSeverity.SEV2);
        incident.setAssignedTo("sre@demo.opspilot.local");

        FakeAiProvider provider = new FakeAiProvider();
        AiGeneratedContentResponse response = provider.summarize(incident, List.of("CREATED: Synthetic alert"));

        assertThat(response.provider()).isEqualTo("fake");
        assertThat(response.content()).contains("Checkout latency spike", "SEV2", "Checkout API", "Timeline entries reviewed: 1");
    }
}
