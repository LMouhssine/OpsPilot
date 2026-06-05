package com.opspilot.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class ApiIntegrationTest {

    private static final String ORG_ID = "00000000-0000-0000-0000-000000000001";

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Container
    static RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3.13-management-alpine");

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.rabbitmq.host", rabbit::getHost);
        registry.add("spring.rabbitmq.port", rabbit::getAmqpPort);
        registry.add("spring.rabbitmq.username", rabbit::getAdminUsername);
        registry.add("spring.rabbitmq.password", rabbit::getAdminPassword);
    }

    @Test
    void exposesHealthEndpoint() throws Exception {
        mockMvc.perform(get("/api/health"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-Frame-Options", "DENY"))
            .andExpect(header().string("Referrer-Policy", "no-referrer"))
            .andExpect(header().string("Permissions-Policy", "camera=(), geolocation=(), microphone=()"))
            .andExpect(header().exists("Content-Security-Policy"));
    }

    @Test
    void allowsConfiguredLocalCorsOrigin() throws Exception {
        mockMvc.perform(options("/api/services")
                .header("Origin", "http://localhost:3000")
                .header("Access-Control-Request-Method", "GET"))
            .andExpect(status().isOk())
            .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:3000"));
    }

    @Test
    void supportsServiceIncidentAiFinopsAndAuditFlow() throws Exception {
        JsonNode services = objectMapper.readTree(mockMvc.perform(get("/api/services").header("X-Organization-Id", ORG_ID))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString());

        assertThat(services).hasSizeGreaterThanOrEqualTo(3);

        String createdServiceJson = mockMvc.perform(post("/api/services")
                .header("X-Organization-Id", ORG_ID)
                .header("X-User-Role", "DEVOPS")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                    "name", "Billing API",
                    "description", "Aggregates invoices and billing webhooks.",
                    "environment", "PRODUCTION",
                    "owner", "billing-platform",
                    "healthcheckUrl", "https://billing.demo.opspilot.local/health"
                ))))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        String serviceId = objectMapper.readTree(createdServiceJson).get("id").asText();

        mockMvc.perform(patch("/api/services/{id}/status", serviceId)
                .header("X-Organization-Id", ORG_ID)
                .header("X-User-Role", "DEVOPS")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of("status", "DOWN"))))
            .andExpect(status().isOk());

        String createdIncidentJson = mockMvc.perform(post("/api/incidents")
                .header("X-Organization-Id", ORG_ID)
                .header("X-User-Role", "DEVELOPER")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                    "serviceId", serviceId,
                    "title", "Billing API unavailable",
                    "description", "Synthetic checkout billing dependency failure.",
                    "severity", "SEV1",
                    "assignedTo", "sre@demo.opspilot.local"
                ))))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        String incidentId = objectMapper.readTree(createdIncidentJson).get("id").asText();

        mockMvc.perform(patch("/api/incidents/{id}/acknowledge", incidentId)
                .header("X-Organization-Id", ORG_ID)
                .header("X-User-Role", "DEVOPS"))
            .andExpect(status().isOk());

        JsonNode summary = objectMapper.readTree(mockMvc.perform(post("/api/incidents/{id}/ai/summary", incidentId)
                .header("X-Organization-Id", ORG_ID))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString());

        assertThat(summary.get("provider").asText()).isEqualTo("fake");
        assertThat(summary.get("content").asText()).contains("Billing API unavailable");

        mockMvc.perform(get("/api/finops/summary").header("X-Organization-Id", ORG_ID))
            .andExpect(status().isOk());

        JsonNode auditLogs = objectMapper.readTree(mockMvc.perform(get("/api/audit-logs").header("X-Organization-Id", ORG_ID))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString());

        assertThat(auditLogs).isNotEmpty();
    }

    @Test
    void preventsCrossTenantServiceAccess() throws Exception {
        mockMvc.perform(get("/api/services/20000000-0000-0000-0000-000000000001")
                .header("X-Organization-Id", "00000000-0000-0000-0000-000000000999"))
            .andExpect(status().isNotFound());
    }
}
