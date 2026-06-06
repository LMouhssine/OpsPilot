# Contributing

OpsPilot is maintained by Mouhssine Lakhili. Contributions are not actively solicited, but the repository follows a professional workflow with focused branches, pull requests, automated checks, and documented trade-offs.

## Workflow

- Work from a feature branch, never directly on `main`.
- Keep commits focused and use Conventional Commits.
- Open a pull request for every meaningful change.
- Run relevant checks before requesting review or merging.
- Do not commit secrets, generated credentials, or local environment files.

## Commit Convention

Examples:

- `feat(incidents): add incident lifecycle management`
- `test(api): add integration tests with testcontainers`
- `ci(security): add trivy vulnerability scanning`
- `docs(adr): document modular monolith decision`

Allowed types:

- `feat`
- `fix`
- `test`
- `docs`
- `ci`
- `chore`
- `refactor`
- `security`

## Pull Request Checklist

- The change is scoped and documented.
- Local checks were run or skipped with a clear reason.
- Public documentation is accurate.
- Security impact has been considered.
- No secrets or private credentials are committed.

## Local Commands

Use `make help` to discover stable project commands.
