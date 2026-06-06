# ADR-003: Use GitHub Actions for CI/CD

## Status

Accepted

## Context

The repository is hosted on GitHub and should enforce a professional delivery workflow. Checks must be visible, repeatable, and tied to pull requests.

## Decision

Use GitHub Actions for pull request checks, security scanning, release automation, Terraform validation, and documentation checks.

## Consequences

- Workflow runs provide an auditable delivery trail.
- CI configuration stays close to the code.
- Branch protection can require the main checks once they exist.
