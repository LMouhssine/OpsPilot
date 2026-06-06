# OpsPilot Backend

Spring Boot 3 modular monolith for OpsPilot.

## Modules

- `identity`: simulated users and roles.
- `organizations`: tenant records.
- `services`: monitored services and health status.
- `incidents`: incident lifecycle, timeline, assignment, and post-mortems.
- `alerts`: alert rules and simulated notification events.
- `finops`: service cost records and budgets.
- `ai`: incident assistant abstraction and deterministic fake provider.
- `audit`: audit log records.
- `shared`: security context, API errors, and cross-cutting infrastructure.

## Simulated Authentication

The MVP uses request headers instead of a real identity provider:

- `X-Organization-Id`: current organization UUID.
- `X-User-Email`: current user email.
- `X-User-Role`: one of `ADMIN`, `DEVOPS`, `DEVELOPER`, `VIEWER`.

If headers are omitted, the API uses seeded demo values suitable for local development.

## Local Run

The final Docker Compose stack provides PostgreSQL, Redis, and RabbitMQ. For direct local execution, provide equivalent environment variables documented in the root `.env.example`.
