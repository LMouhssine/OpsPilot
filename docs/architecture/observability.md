# Observability

OpsPilot exposes platform signals through Spring Boot Actuator, Micrometer, and
Prometheus-compatible metrics. The local stack provisions Prometheus and Grafana
for local operation, while Kubernetes and Helm examples carry scrape annotations for the
backend.

## Local Stack

`make docker-up` starts:

- Backend metrics at `http://localhost:8080/actuator/prometheus`.
- Prometheus at `http://localhost:9090`.
- Grafana at `http://localhost:3001`.

Grafana is provisioned with a starter dashboard from
`infra/observability/grafana/dashboards/opspilot-overview.json`.

## Application Signals

The backend currently exposes:

- Health probes: `/actuator/health`, `/actuator/health/liveness`,
  `/actuator/health/readiness`.
- JVM, HTTP, datasource, and runtime metrics through Micrometer.
- Prometheus scrape output at `/actuator/prometheus`.
- Container logs through stdout/stderr for Docker and Kubernetes collectors.

## OpenTelemetry

OpenTelemetry export is disabled by default. The deployment examples reserve the
standard environment variables:

- `OTEL_SERVICE_NAME=opspilot-backend`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

For a real environment, inject the OpenTelemetry Java agent or use a platform
sidecar/operator, then point `OTEL_EXPORTER_OTLP_ENDPOINT` at the collector.
This keeps the MVP deterministic while leaving the tracing integration path
clear.

## Kubernetes

The backend pod template includes Prometheus scrape annotations:

```yaml
prometheus.io/scrape: "true"
prometheus.io/path: "/actuator/prometheus"
prometheus.io/port: "8080"
```

Clusters using the Prometheus Operator can convert this to a `ServiceMonitor`
in an overlay or Helm extension.

## Logging

Logs are emitted through container output. The MVP does not run Loki or a log
shipper, but the deployment model is compatible with cluster-level collectors
such as Fluent Bit, Vector, or OpenTelemetry Collector.

## Alerting Roadmap

Future production work should add:

- SLO-oriented alerts for API latency, 5xx rate, and dependency errors.
- RabbitMQ queue depth and consumer lag alerts.
- Database saturation alerts.
- Synthetic checks against the frontend and API health endpoint.
