# OpsPilot Architecture Overview

OpsPilot is designed as a modular monolith. This keeps the MVP deployable as one application while still making domain boundaries explicit enough to discuss in a professional architecture review.

## Context

The product supports engineering teams that need a small platform for service monitoring, incident tracking, simulated alerting, lightweight FinOps, and AI-assisted incident documentation.

## Main Runtime Components

- Next.js dashboard for operators and engineering managers.
- Spring Boot API for domain logic and REST endpoints.
- PostgreSQL for durable business data.
- Redis for cache-ready infrastructure and future ephemeral coordination.
- RabbitMQ for alert and notification events.
- Prometheus and Grafana for metrics and dashboards.
- Optional OpenAI-compatible AI provider behind an internal abstraction.

## Backend Modules

- `identity`: user accounts, roles, and current-user context.
- `organizations`: tenant ownership and organization metadata.
- `services`: monitored service catalog and health state.
- `incidents`: incident lifecycle, timeline, assignments, and post-mortems.
- `alerts`: alert rules and simulated notification events.
- `finops`: service cost records, budgets, and monthly summaries.
- `ai`: incident assistant interface and providers.
- `audit`: audit log creation and retrieval.
- `shared`: shared errors, validation, persistence helpers, and API conventions.

## Data Ownership

Most business records belong to one organization. Every API endpoint that returns tenant data must resolve the current organization and filter by it. Cross-tenant access is treated as a bug.

## Deployment Shape

The MVP is packaged with Docker Compose for local review. Kubernetes manifests, Helm chart, and Terraform examples document how the platform can be deployed in a cloud-native environment without applying any real cloud resources by default.
