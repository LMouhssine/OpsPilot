# CI/CD Workflow

OpsPilot uses a pull-request-first workflow.

## Branching

- `main` is the stable branch.
- Feature work uses `feature/<short-name>`.
- Changes are merged through pull requests.
- Squash merge is preferred for clean history.

## Required Checks

The intended CI pipeline includes:

- Backend tests and build.
- Frontend lint, typecheck, tests, and build.
- Docker image build.
- Security scanning.
- Terraform formatting and validation for infrastructure changes.
- Documentation checks.

Branch protection is configured after the workflows exist, so required check names can reference real jobs.
