CREATE TABLE organizations (
  id UUID PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  slug VARCHAR(80) NOT NULL UNIQUE,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE user_accounts (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  email VARCHAR(255) NOT NULL,
  display_name VARCHAR(160) NOT NULL,
  role VARCHAR(40) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE monitored_services (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  name VARCHAR(120) NOT NULL,
  description VARCHAR(1000) NOT NULL,
  environment VARCHAR(40) NOT NULL,
  owner VARCHAR(120) NOT NULL,
  healthcheck_url VARCHAR(500) NOT NULL,
  status VARCHAR(40) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL,
  updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE incidents (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  service_id UUID NOT NULL REFERENCES monitored_services(id),
  title VARCHAR(160) NOT NULL,
  description VARCHAR(2000) NOT NULL,
  severity VARCHAR(20) NOT NULL,
  status VARCHAR(40) NOT NULL,
  assigned_to VARCHAR(160) NOT NULL,
  postmortem_markdown TEXT,
  created_at TIMESTAMPTZ NOT NULL,
  acknowledged_at TIMESTAMPTZ,
  resolved_at TIMESTAMPTZ
);

CREATE TABLE incident_timeline_events (
  id UUID PRIMARY KEY,
  incident_id UUID NOT NULL REFERENCES incidents(id) ON DELETE CASCADE,
  event_type VARCHAR(80) NOT NULL,
  message VARCHAR(2000) NOT NULL,
  created_by VARCHAR(255) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE alert_rules (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  service_id UUID NOT NULL REFERENCES monitored_services(id),
  name VARCHAR(160) NOT NULL,
  trigger_status VARCHAR(40) NOT NULL,
  enabled BOOLEAN NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE notification_events (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  service_id UUID NOT NULL REFERENCES monitored_services(id),
  channel VARCHAR(80) NOT NULL,
  payload VARCHAR(2000) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE cloud_cost_records (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  service_id UUID NOT NULL REFERENCES monitored_services(id),
  usage_date DATE NOT NULL,
  amount NUMERIC(12, 2) NOT NULL,
  currency VARCHAR(3) NOT NULL
);

CREATE TABLE budgets (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  environment VARCHAR(40) NOT NULL,
  monthly_limit NUMERIC(12, 2) NOT NULL,
  currency VARCHAR(3) NOT NULL
);

CREATE TABLE audit_logs (
  id UUID PRIMARY KEY,
  organization_id UUID NOT NULL REFERENCES organizations(id),
  actor_email VARCHAR(255) NOT NULL,
  action VARCHAR(120) NOT NULL,
  target_type VARCHAR(120) NOT NULL,
  target_id UUID NOT NULL,
  details VARCHAR(2000) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_services_organization ON monitored_services(organization_id);
CREATE INDEX idx_incidents_organization_created ON incidents(organization_id, created_at DESC);
CREATE INDEX idx_timeline_incident_created ON incident_timeline_events(incident_id, created_at ASC);
CREATE INDEX idx_costs_organization_date ON cloud_cost_records(organization_id, usage_date);
CREATE INDEX idx_audit_organization_created ON audit_logs(organization_id, created_at DESC);

INSERT INTO organizations (id, name, slug, created_at)
VALUES ('00000000-0000-0000-0000-000000000001', 'Demo Engineering', 'demo-engineering', now());

INSERT INTO user_accounts (id, organization_id, email, display_name, role, created_at)
VALUES
  ('10000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', 'admin@demo.opspilot.local', 'Demo Admin', 'ADMIN', now()),
  ('10000000-0000-0000-0000-000000000002', '00000000-0000-0000-0000-000000000001', 'sre@demo.opspilot.local', 'Demo SRE', 'DEVOPS', now());

INSERT INTO monitored_services (id, organization_id, name, description, environment, owner, healthcheck_url, status, created_at, updated_at)
VALUES
  ('20000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', 'Checkout API', 'Handles checkout and payment orchestration.', 'PRODUCTION', 'payments-platform', 'https://checkout.demo.opspilot.local/health', 'DEGRADED', now(), now()),
  ('20000000-0000-0000-0000-000000000002', '00000000-0000-0000-0000-000000000001', 'Notification Worker', 'Sends transactional emails and incident notifications.', 'PRODUCTION', 'platform-ops', 'https://notifications.demo.opspilot.local/health', 'HEALTHY', now(), now()),
  ('20000000-0000-0000-0000-000000000003', '00000000-0000-0000-0000-000000000001', 'Backoffice Web', 'Internal operations interface.', 'STAGING', 'internal-tools', 'https://backoffice.demo.opspilot.local/health', 'UNKNOWN', now(), now());

INSERT INTO incidents (id, organization_id, service_id, title, description, severity, status, assigned_to, postmortem_markdown, created_at, acknowledged_at, resolved_at)
VALUES
  ('30000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 'Checkout latency spike', 'P95 checkout latency exceeded the expected threshold after a payment provider timeout increase.', 'SEV2', 'ACKNOWLEDGED', 'sre@demo.opspilot.local', NULL, now() - interval '2 hours', now() - interval '90 minutes', NULL);

INSERT INTO incident_timeline_events (id, incident_id, event_type, message, created_by, created_at)
VALUES
  ('40000000-0000-0000-0000-000000000001', '30000000-0000-0000-0000-000000000001', 'CREATED', 'Synthetic latency alert opened an incident.', 'admin@demo.opspilot.local', now() - interval '2 hours'),
  ('40000000-0000-0000-0000-000000000002', '30000000-0000-0000-0000-000000000001', 'ACKNOWLEDGED', 'SRE acknowledged and started provider timeout review.', 'sre@demo.opspilot.local', now() - interval '90 minutes');

INSERT INTO alert_rules (id, organization_id, service_id, name, trigger_status, enabled, created_at)
VALUES
  ('50000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 'Checkout degraded status', 'DEGRADED', true, now()),
  ('50000000-0000-0000-0000-000000000002', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000002', 'Notification worker down', 'DOWN', true, now());

INSERT INTO notification_events (id, organization_id, service_id, channel, payload, created_at)
VALUES
  ('60000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 'slack', 'Simulated Slack notification for Checkout latency spike.', now() - interval '115 minutes');

INSERT INTO cloud_cost_records (id, organization_id, service_id, usage_date, amount, currency)
VALUES
  ('70000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', date_trunc('month', now())::date + 1, 920.50, 'EUR'),
  ('70000000-0000-0000-0000-000000000002', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000002', date_trunc('month', now())::date + 2, 340.10, 'EUR'),
  ('70000000-0000-0000-0000-000000000003', '00000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000003', date_trunc('month', now())::date + 3, 188.00, 'EUR');

INSERT INTO budgets (id, organization_id, environment, monthly_limit, currency)
VALUES
  ('80000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', 'PRODUCTION', 1200.00, 'EUR'),
  ('80000000-0000-0000-0000-000000000002', '00000000-0000-0000-0000-000000000001', 'STAGING', 300.00, 'EUR');

INSERT INTO audit_logs (id, organization_id, actor_email, action, target_type, target_id, details, created_at)
VALUES
  ('90000000-0000-0000-0000-000000000001', '00000000-0000-0000-0000-000000000001', 'admin@demo.opspilot.local', 'demo.seeded', 'Organization', '00000000-0000-0000-0000-000000000001', 'Seeded demo organization data', now());
