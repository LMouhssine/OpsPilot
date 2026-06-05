import { z } from "zod";

export const serviceEnvironmentSchema = z.enum(["PRODUCTION", "STAGING", "DEVELOPMENT"]);
export const serviceStatusSchema = z.enum(["HEALTHY", "DEGRADED", "DOWN", "UNKNOWN"]);
export const incidentSeveritySchema = z.enum(["SEV1", "SEV2", "SEV3", "SEV4"]);
export const incidentStatusSchema = z.enum(["OPEN", "ACKNOWLEDGED", "RESOLVED"]);

export const organizationSchema = z.object({
  id: z.string().uuid(),
  name: z.string(),
  slug: z.string(),
  createdAt: z.string()
});

export const serviceSchema = z.object({
  id: z.string().uuid(),
  name: z.string(),
  description: z.string(),
  environment: serviceEnvironmentSchema,
  owner: z.string(),
  healthcheckUrl: z.string(),
  status: serviceStatusSchema,
  createdAt: z.string(),
  updatedAt: z.string()
});

export const timelineEventSchema = z.object({
  id: z.string().uuid(),
  eventType: z.string(),
  message: z.string(),
  createdBy: z.string(),
  createdAt: z.string()
});

export const incidentSchema = z.object({
  id: z.string().uuid(),
  serviceId: z.string().uuid(),
  serviceName: z.string(),
  title: z.string(),
  description: z.string(),
  severity: incidentSeveritySchema,
  status: incidentStatusSchema,
  assignedTo: z.string(),
  postmortemMarkdown: z.string().nullable(),
  createdAt: z.string(),
  acknowledgedAt: z.string().nullable(),
  resolvedAt: z.string().nullable(),
  timeline: z.array(timelineEventSchema)
});

export const aiGeneratedContentSchema = z.object({
  provider: z.string(),
  content: z.string(),
  generatedAt: z.string()
});

export const finopsSummarySchema = z.object({
  period: z.string(),
  totalCost: z.coerce.number(),
  currency: z.string(),
  services: z.array(
    z.object({
      serviceName: z.string(),
      environment: serviceEnvironmentSchema,
      cost: z.coerce.number(),
      currency: z.string()
    })
  ),
  budgets: z.array(
    z.object({
      environment: serviceEnvironmentSchema,
      monthlyLimit: z.coerce.number(),
      actualCost: z.coerce.number(),
      exceeded: z.boolean(),
      currency: z.string()
    })
  )
});

export const auditLogSchema = z.object({
  id: z.string().uuid(),
  actorEmail: z.string(),
  action: z.string(),
  targetType: z.string(),
  targetId: z.string().uuid(),
  details: z.string(),
  createdAt: z.string()
});

export type Organization = z.infer<typeof organizationSchema>;
export type MonitoredService = z.infer<typeof serviceSchema>;
export type ServiceStatus = z.infer<typeof serviceStatusSchema>;
export type Incident = z.infer<typeof incidentSchema>;
export type IncidentSeverity = z.infer<typeof incidentSeveritySchema>;
export type IncidentStatus = z.infer<typeof incidentStatusSchema>;
export type TimelineEvent = z.infer<typeof timelineEventSchema>;
export type AiGeneratedContent = z.infer<typeof aiGeneratedContentSchema>;
export type FinopsSummary = z.infer<typeof finopsSummarySchema>;
export type AuditLog = z.infer<typeof auditLogSchema>;
