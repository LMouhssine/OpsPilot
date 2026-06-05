# OpsPilot

OpsPilot is a cloud-native B2B incident management and lightweight FinOps platform built as a professional portfolio project.

The project demonstrates how to design, document, test, secure, observe, and operate a realistic SaaS product with a modular monolith architecture, a modern frontend, and production-minded DevOps practices.

## Why This Project Exists

OpsPilot is designed to be reviewed by recruiters, tech leads, CTOs, and engineering managers. It is intentionally built like a real engineering project: clear architecture, small pull requests, automated checks, security hygiene, infrastructure examples, and documentation that explains trade-offs.

The MVP focuses on a practical platform for engineering teams:

- Monitor internal services and their health status.
- Manage incidents from creation to resolution.
- Track incident timelines and post-mortems.
- Simulate alerting and notification workflows.
- Review service-level cloud cost trends and budget alerts.
- Generate deterministic incident-assistant outputs without requiring an external AI key.

## Current Status

This repository starts with the project foundation: documentation, architecture decisions, and repository standards. Backend, frontend, local runtime, CI/CD, infrastructure, observability, and portfolio polish are delivered incrementally through feature branches and pull requests.

## Planned Stack

| Area | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot 3, Spring Security, PostgreSQL, Redis, RabbitMQ, Flyway, OpenAPI, JUnit 5, Testcontainers, ArchUnit |
| Frontend | Next.js, React, TypeScript, Tailwind CSS, TanStack Query, Zod, Playwright |
| DevOps | Docker, Docker Compose, GitHub Actions, Kubernetes manifests, Helm, Terraform |
| Observability | Spring Boot Actuator, Micrometer, OpenTelemetry, Prometheus, Grafana, logs via container output with optional Loki-compatible structure |
| Security | Input validation, RBAC, tenant isolation, audit logs, Trivy, gitleaks, dependency review where available |

## Product Scope

OpsPilot is a modular monolith SaaS with these domains:

- Identity and organizations
- Monitored services
- Incidents and incident timeline
- Alert rules and simulated notifications
- Lightweight FinOps
- Incident AI assistant abstraction
- Audit logging

## Architecture

The project follows a modular monolith approach. The backend is deployed as one Spring Boot application, while internal packages keep domain boundaries clear.

```mermaid
flowchart LR
  user["Engineering user"] --> frontend["Next.js dashboard"]
  frontend --> api["Spring Boot API"]
  api --> postgres[("PostgreSQL")]
  api --> redis[("Redis")]
  api --> rabbit["RabbitMQ"]
  api --> ai["AI provider abstraction"]
  ai --> fake["FakeAiProvider"]
  ai -. optional .-> openai["OpenAI-compatible provider"]
  api --> metrics["Actuator / Micrometer"]
  metrics --> prometheus["Prometheus"]
  prometheus --> grafana["Grafana"]
```

More detail is available in [docs/architecture/overview.md](docs/architecture/overview.md).

## Repository Layout

```text
apps/
  backend/        Spring Boot modular monolith
  frontend/       Next.js dashboard
infra/
  docker/         Docker-specific support files
  kubernetes/     Raw Kubernetes manifests
  helm/           Helm chart
  terraform/      Cloud-agnostic Terraform skeleton
  observability/  Prometheus and Grafana configuration
docs/
  adr/            Architecture Decision Records
  architecture/   Architecture docs and diagrams
  ci-cd/          Delivery workflow notes
  security/       Security docs and threat model
scripts/          Local automation scripts
```

## Local Development

The final MVP is intended to run locally with:

```bash
make setup
make docker-up
```

During early phases, Make targets may report that a subsystem is not implemented yet. The Makefile is kept as the stable entry point for developers and reviewers.

## Commands

```bash
make help
make setup
make test
make lint
make build
make docker-up
make docker-down
make logs
```

## Testing Strategy

- Backend unit and integration tests cover service logic, REST behavior, tenant isolation, RBAC, Flyway migrations, and deterministic AI output.
- Frontend tests cover schema validation, critical dashboard rendering, and browser flows with Playwright.
- Architecture tests use ArchUnit to protect modular boundaries.
- CI runs checks on pull requests and on pushes to `main`.

## Security

Security is treated as part of the product, not an afterthought:

- No committed secrets.
- `.env.example` documents required local variables.
- Role-based access control for the MVP.
- Logical tenant isolation by organization.
- Audit logs for important actions.
- Input validation and consistent API error responses.
- Security scanning through GitHub Actions.

See [SECURITY.md](SECURITY.md) and [docs/security/threat-model.md](docs/security/threat-model.md).

## Observability

OpsPilot exposes operational signals through Spring Boot Actuator, Micrometer, Prometheus-compatible metrics, structured application logs, and Grafana dashboards.

See [docs/architecture/observability.md](docs/architecture/observability.md) once the observability phase is delivered.

## Screenshots

Screenshots will be added after the frontend is implemented and verified locally. Until then, this section intentionally contains no fake product images.

## Roadmap

- Repository foundation and architecture documentation
- Backend MVP with core SaaS domains
- Frontend dashboard
- Docker Compose local environment
- CI/CD and security scanning
- Kubernetes, Helm, Terraform examples
- Observability dashboards
- Portfolio polish, screenshots, labels, roadmap issues, and branch protection

## License

This project is publicly visible for portfolio, evaluation, educational review, and recruitment purposes only. See [LICENSE](LICENSE).

## Author

Mouhssine Lakhili
