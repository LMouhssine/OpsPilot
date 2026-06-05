# ADR-001: Use a Modular Monolith for the MVP

## Status

Accepted

## Context

OpsPilot has several domains: identity, organizations, services, incidents, alerts, FinOps, AI, and audit. A microservice architecture would add deployment and operational complexity before the product needs independent scaling.

## Decision

Build the backend as a Spring Boot modular monolith. Each domain lives in a dedicated package with clear service boundaries and tests. The application is deployed as one runtime.

## Consequences

- The MVP remains easy to run locally.
- Transactions across domains are straightforward.
- Architecture discussions can still focus on boundaries and future extraction points.
- Module boundaries need tests and discipline because they are not enforced by network boundaries.
