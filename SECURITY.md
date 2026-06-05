# Security Policy

OpsPilot is a portfolio project, but it is built with production-style security expectations.

## Supported Version

Only the current `main` branch is maintained.

## Reporting a Vulnerability

If you find a vulnerability, do not open a public issue with exploit details. Contact Mouhssine Lakhili directly through the contact information available on the GitHub profile.

Please include:

- A clear description of the issue.
- Steps to reproduce.
- Potential impact.
- Suggested mitigation, if known.

## Security Standards

- No secrets are committed to the repository.
- Local credentials belong in `.env` files that are ignored by Git.
- The backend validates user input and returns consistent errors.
- Access checks are enforced at service boundaries.
- Important actions are written to audit logs.
- CI includes dependency and vulnerability scanning where practical.
