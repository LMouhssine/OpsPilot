# Helm

The `opspilot/` chart is a cloud-agnostic deployment example for the backend
and frontend. It does not install PostgreSQL, Redis, RabbitMQ, cert-manager, or
an ingress controller. Those are intentionally provided by the target platform.

## Validate

```bash
helm lint infra/helm/opspilot
helm template opspilot infra/helm/opspilot
```

## Install Example

```bash
helm install opspilot infra/helm/opspilot \
  --namespace opspilot \
  --create-namespace \
  --set backend.image.repository=opspilot-backend \
  --set frontend.image.repository=opspilot-frontend
```

For real environments, pass an existing secret containing `DB_PASSWORD`,
`RABBITMQ_PASSWORD`, and optional `AI_API_KEY`:

```bash
helm upgrade --install opspilot infra/helm/opspilot \
  --namespace opspilot \
  --set backend.secrets.existingSecret=opspilot-runtime
```

The chart defaults to the deterministic fake AI provider.
