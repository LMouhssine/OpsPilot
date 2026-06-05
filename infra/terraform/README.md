# Terraform

This directory is intentionally cloud-agnostic. It validates Terraform syntax,
captures naming and environment conventions, and leaves provider-specific
resource modules for a future cloud target.

No `terraform apply` is part of the OpsPilot MVP delivery plan.

## Validate

```bash
terraform fmt -check -recursive
terraform init -backend=false
terraform validate
```

## Current Contents

- `versions.tf`: Terraform version constraint only.
- `variables.tf`: project, environment, region, and future capability flags.
- `main.tf`: common labels and planned capability metadata.
- `outputs.tf`: values consumed by future provider-specific modules.

## Future Provider Modules

When a real target is chosen, add provider modules below `modules/` and keep the
root module as the orchestration layer. Candidate modules:

- Managed PostgreSQL.
- Managed Redis.
- Managed RabbitMQ or cloud-native broker.
- Kubernetes cluster or namespace bootstrap.
- Observability backend integrations.
