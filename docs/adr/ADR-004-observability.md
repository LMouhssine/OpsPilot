# ADR-004: Build Observability into the MVP

## Status

Accepted

## Context

OpsPilot is an operations-focused product. It should demonstrate that the platform itself can be monitored and debugged.

## Decision

Expose application metrics through Spring Boot Actuator and Micrometer, scrape them with Prometheus, and provide Grafana dashboard provisioning for local operation. Use structured application logs suitable for local Docker and future Loki integration.

## Consequences

- The local demo can show product and platform signals.
- Observability configuration is versioned with the project.
- Full production tracing remains a future extension, with OpenTelemetry hooks included in the design.
