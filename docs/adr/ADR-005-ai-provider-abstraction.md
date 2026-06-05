# ADR-005: Abstract the Incident AI Provider

## Status

Accepted

## Context

The MVP needs AI-assisted incident summaries and post-mortems, but the project must run without requiring external API keys.

## Decision

Define an internal incident assistant service interface and use a deterministic fake provider by default. Add an OpenAI-compatible provider option behind environment configuration, disabled by default.

## Consequences

- Local demos and tests are deterministic.
- No secrets are required for the default setup.
- The architecture still demonstrates how an external AI provider would be integrated responsibly.
