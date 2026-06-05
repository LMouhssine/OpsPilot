export const queryKeys = {
  organizations: ["organizations"] as const,
  services: ["services"] as const,
  service: (id: string) => ["services", id] as const,
  incidents: ["incidents"] as const,
  incident: (id: string) => ["incidents", id] as const,
  finops: ["finops", "summary"] as const,
  auditLogs: ["audit-logs"] as const
};
