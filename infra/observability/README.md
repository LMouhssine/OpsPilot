# Observability

This directory contains local observability assets:

- `prometheus/prometheus.yml`: scrapes the backend Actuator Prometheus endpoint.
- `grafana/provisioning/`: datasource and dashboard provisioning.
- `grafana/dashboards/opspilot-overview.json`: starter runtime dashboard.

Run the stack with:

```bash
make docker-up
```

Then open:

- Prometheus: `http://localhost:9090`
- Grafana: `http://localhost:3001`
- Backend metrics: `http://localhost:8080/actuator/prometheus`

OpenTelemetry export is intentionally disabled by default. Set
`OTEL_EXPORTER_OTLP_ENDPOINT` and inject a Java agent or platform collector when
a real telemetry backend is available.
