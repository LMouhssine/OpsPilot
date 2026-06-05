# Kubernetes

Raw Kubernetes examples live under `base/` and are intentionally
cloud-agnostic. They deploy the OpsPilot backend and frontend, expose internal
ClusterIP services, add an example ingress, and annotate the backend for
Prometheus scraping.

These manifests do not provision PostgreSQL, Redis, RabbitMQ, TLS certificates,
or a container registry. Operators should provide those dependencies through
their platform or through overlays.

## Render

```bash
kubectl kustomize infra/kubernetes/base
```

## Apply To A Demo Cluster

Create runtime secrets outside Git first:

```bash
kubectl create namespace opspilot
kubectl apply -f infra/kubernetes/base/secret.example.yaml
kubectl apply -k infra/kubernetes/base
```

Before applying to a real cluster, replace placeholder values in the generated
secret, set image names/tags, and update the ingress host.

## Runtime Inputs

- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
- `REDIS_HOST`, `REDIS_PORT`
- `RABBITMQ_HOST`, `RABBITMQ_PORT`, `RABBITMQ_USERNAME`, `RABBITMQ_PASSWORD`
- `CORS_ALLOWED_ORIGIN_PATTERNS`
- `AI_PROVIDER`, `AI_API_KEY` when an external provider is enabled
- `OTEL_EXPORTER_OTLP_ENDPOINT` when OpenTelemetry export is enabled
