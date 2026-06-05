"use client";

import { useQuery } from "@tanstack/react-query";
import { Activity, Banknote, ClipboardList, Siren } from "lucide-react";
import Link from "next/link";
import { CostChart } from "@/components/cost-chart";
import { EmptyState } from "@/components/empty-state";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { SeverityBadge } from "@/components/severity-badge";
import { ServiceHealthTable } from "@/components/service-health-table";
import { StatCard } from "@/components/stat-card";
import { api } from "@/lib/api";
import { formatCurrency, formatDateTime } from "@/lib/format";
import { queryKeys } from "@/lib/query-keys";

export default function DashboardPage() {
  const servicesQuery = useQuery({ queryKey: queryKeys.services, queryFn: api.services });
  const incidentsQuery = useQuery({ queryKey: queryKeys.incidents, queryFn: api.incidents });
  const finopsQuery = useQuery({ queryKey: queryKeys.finops, queryFn: api.finopsSummary });
  const auditQuery = useQuery({ queryKey: queryKeys.auditLogs, queryFn: api.auditLogs });

  if (servicesQuery.isLoading || incidentsQuery.isLoading || finopsQuery.isLoading) {
    return <LoadingState label="Loading dashboard" />;
  }

  if (servicesQuery.isError || incidentsQuery.isError || finopsQuery.isError) {
    return <ErrorState message="Backend API is not reachable. Start the backend and refresh the dashboard." />;
  }

  const services = servicesQuery.data ?? [];
  const incidents = incidentsQuery.data ?? [];
  const finops = finopsQuery.data;
  const auditLogs = auditQuery.data ?? [];
  const unhealthy = services.filter((service) => service.status === "DEGRADED" || service.status === "DOWN").length;
  const openIncidents = incidents.filter((incident) => incident.status !== "RESOLVED");

  return (
    <div>
      <PageHeader title="Operations dashboard" eyebrow="OpsPilot" />

      <div className="grid gap-4 md:grid-cols-2 xl:grid-cols-4">
        <StatCard
          icon={Activity}
          label="Services"
          value={String(services.length)}
          detail={`${unhealthy} need attention`}
          tone={unhealthy > 0 ? "amber" : "green"}
        />
        <StatCard
          icon={Siren}
          label="Open incidents"
          value={String(openIncidents.length)}
          detail="Active incident response queue"
          tone={openIncidents.length > 0 ? "rose" : "green"}
        />
        <StatCard
          icon={Banknote}
          label="Monthly cost"
          value={finops ? formatCurrency(finops.totalCost, finops.currency) : "N/A"}
          detail={finops?.period ?? "No cost period"}
          tone="blue"
        />
        <StatCard
          icon={ClipboardList}
          label="Audit events"
          value={String(auditLogs.length)}
          detail="Tenant-scoped activity trail"
          tone="green"
        />
      </div>

      <div className="mt-6 grid gap-6 xl:grid-cols-[minmax(0,1.35fr)_minmax(320px,0.65fr)]">
        <section>
          <div className="mb-3 flex items-center justify-between">
            <h2 className="text-lg font-semibold text-ink">Service health</h2>
            <Link href="/services" className="focus-ring text-sm font-medium text-ocean">
              View all
            </Link>
          </div>
          {services.length > 0 ? (
            <ServiceHealthTable services={services.slice(0, 5)} />
          ) : (
            <EmptyState icon={Activity} title="No services" message="Create monitored services from the API to populate this view." />
          )}
        </section>

        <section>
          <div className="mb-3 flex items-center justify-between">
            <h2 className="text-lg font-semibold text-ink">Active incidents</h2>
            <Link href="/incidents" className="focus-ring text-sm font-medium text-ocean">
              View all
            </Link>
          </div>
          <div className="space-y-3">
            {openIncidents.length > 0 ? (
              openIncidents.slice(0, 4).map((incident) => (
                <Link
                  key={incident.id}
                  href={`/incidents/${incident.id}`}
                  className="focus-ring block rounded-lg border border-line bg-white p-4 shadow-subtle transition hover:border-ocean"
                >
                  <div className="flex items-start justify-between gap-3">
                    <div>
                      <p className="font-semibold text-ink">{incident.title}</p>
                      <p className="mt-1 text-sm text-slate-500">{incident.serviceName}</p>
                    </div>
                    <SeverityBadge severity={incident.severity} />
                  </div>
                  <p className="mt-3 text-xs text-slate-500">{formatDateTime(incident.createdAt)}</p>
                </Link>
              ))
            ) : (
              <EmptyState icon={Siren} title="No active incidents" message="Resolved or empty incident queue." />
            )}
          </div>
        </section>
      </div>

      {finops ? (
        <div className="mt-6">
          <CostChart summary={finops} />
        </div>
      ) : null}
    </div>
  );
}
