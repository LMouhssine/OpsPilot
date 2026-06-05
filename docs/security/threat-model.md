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
- Keep external AI disabled by default.
- Store no secrets in Git.
- Log important actions in audit logs.
- Document limitations clearly in the README.
