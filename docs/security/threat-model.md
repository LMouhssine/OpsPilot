# Threat Model

## Scope

This document covers the OpsPilot MVP: a local-first portfolio SaaS with simulated authentication, organization-based tenant isolation, incident management, alerting, FinOps, AI assistant output, and audit logs.

## Assets

- Organization data.
- User accounts and roles.
- Incident history and post-mortems.
- Service health information.
- Cloud cost records and budgets.
- Audit logs.
- Optional AI provider credentials.

## Primary Risks

- Cross-tenant data access.
- Missing authorization checks.
- Input validation gaps.
- Accidental secret exposure.
- Over-trusting AI-generated content.
- Misleading demo data presented as production data.

## MVP Controls

- Resolve organization context for tenant-scoped endpoints.
- Enforce role checks in service or controller boundaries.
- Validate request DTOs.
- Restrict browser CORS origins through `CORS_ALLOWED_ORIGIN_PATTERNS`.
- Send baseline HTTP security headers from the backend and frontend.
- Keep external AI disabled by default.
- Store no secrets in Git.
- Log important actions in audit logs.
- Document limitations clearly in the README.

## Trust Boundaries

- Browser to frontend: public UI traffic, no real identity provider in the MVP.
- Frontend to backend: simulated identity headers are trusted only for local
  portfolio review.
- Backend to data stores: PostgreSQL, Redis, and RabbitMQ credentials must be
  supplied by environment variables or Kubernetes secrets outside Git.
- Backend to AI provider: disabled by default; optional provider credentials are
  high sensitivity.
- Observability plane: Prometheus metrics are operational data and should not be
  publicly exposed in production.

## Security Headers

The backend sets:

- `Content-Security-Policy`
- `X-Frame-Options: DENY`
- `Referrer-Policy: no-referrer`
- `Permissions-Policy`
- HTTP Strict Transport Security when served over HTTPS

The frontend sets equivalent baseline browser headers through Next.js.

## Deployment Controls

- Kubernetes and Helm examples run containers as non-root and disable privilege
  escalation.
- Runtime secrets are referenced through Kubernetes secrets or environment
  variables and are not committed.
- Terraform is validation-only until a real cloud target is selected.
- Branch protection is deferred until required checks exist on `main`.

## Residual MVP Risks

- Header-based authentication is not suitable for production.
- Tenant isolation is logical, not database-per-tenant isolation.
- The frontend public API base URL is build-time configuration in the current
  Docker image.
- The Kubernetes examples assume platform-provided PostgreSQL, Redis, RabbitMQ,
  ingress, TLS, and image registry.
