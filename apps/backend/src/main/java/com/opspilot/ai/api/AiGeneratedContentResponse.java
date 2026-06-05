package com.opspilot.ai.api;

import java.time.Instant;

public record AiGeneratedContentResponse(String provider, String content, Instant generatedAt) {
}
