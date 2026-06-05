import {
  aiGeneratedContentSchema,
  auditLogSchema,
  finopsSummarySchema,
  incidentSchema,
  organizationSchema,
  serviceSchema,
  type AiGeneratedContent,
  type AuditLog,
  type FinopsSummary,
  type Incident,
  type MonitoredService,
  type Organization,
  type ServiceStatus
} from "@/lib/schemas";
import { z } from "zod";

const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL ?? "http://localhost:8080";
const DEMO_ORG_ID = "00000000-0000-0000-0000-000000000001";

async function request<T>(path: string, schema: z.ZodType<T>, init?: RequestInit): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...init,
    headers: {
      "Content-Type": "application/json",
      "X-Organization-Id": DEMO_ORG_ID,
      "X-User-Email": "admin@demo.opspilot.local",
      "X-User-Role": "ADMIN",
      ...init?.headers
    },
    cache: "no-store"
  });

  if (!response.ok) {
    const message = await response.text();
    throw new Error(message || `Request failed with ${response.status}`);
  }

  const json = await response.json();
  return schema.parse(json);
}

export const api = {
  organizations: () => request<Organization[]>("/api/organizations", z.array(organizationSchema)),
  services: () => request<MonitoredService[]>("/api/services", z.array(serviceSchema)),
  service: (id: string) => request<MonitoredService>(`/api/services/${id}`, serviceSchema),
  updateServiceStatus: (id: string, status: ServiceStatus) =>
    request<MonitoredService>(`/api/services/${id}/status`, serviceSchema, {
      method: "PATCH",
      body: JSON.stringify({ status })
    }),
  incidents: () => request<Incident[]>("/api/incidents", z.array(incidentSchema)),
  incident: (id: string) => request<Incident>(`/api/incidents/${id}`, incidentSchema),
  acknowledgeIncident: (id: string) =>
    request<Incident>(`/api/incidents/${id}/acknowledge`, incidentSchema, { method: "PATCH" }),
  resolveIncident: (id: string) =>
    request<Incident>(`/api/incidents/${id}/resolve`, incidentSchema, { method: "PATCH" }),
  aiSummary: (id: string) =>
    request<AiGeneratedContent>(`/api/incidents/${id}/ai/summary`, aiGeneratedContentSchema, { method: "POST" }),
  aiPostmortem: (id: string) =>
    request<AiGeneratedContent>(`/api/incidents/${id}/ai/postmortem`, aiGeneratedContentSchema, { method: "POST" }),
  finopsSummary: () => request<FinopsSummary>("/api/finops/summary", finopsSummarySchema),
  auditLogs: () => request<AuditLog[]>("/api/audit-logs", z.array(auditLogSchema))
};
