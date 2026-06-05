# ADR-002: Use PostgreSQL as the Primary Database

## Status

Accepted

## Context

OpsPilot stores organizations, users, monitored services, incidents, timeline events, cost records, budgets, notification events, and audit logs. These records are relational and need consistent filtering by organization.

## Decision

Use PostgreSQL as the primary database with Flyway migrations.

## Consequences

- Relational constraints help protect tenant and domain consistency.
- Flyway gives reproducible schema evolution.
- Testcontainers can run integration tests against a real PostgreSQL instance.
