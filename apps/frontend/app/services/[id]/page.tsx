"use client";

import { useQuery } from "@tanstack/react-query";
import { Activity, LinkIcon } from "lucide-react";
import { useParams } from "next/navigation";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { SeverityBadge } from "@/components/severity-badge";
import { StatusBadge } from "@/components/status-badge";
import { api } from "@/lib/api";
import { formatDateTime } from "@/lib/format";
import { queryKeys } from "@/lib/query-keys";

export default function ServiceDetailPage() {
  const params = useParams<{ id: string }>();
  const serviceQuery = useQuery({ queryKey: queryKeys.service(params.id), queryFn: () => api.service(params.id) });
  const incidentsQuery = useQuery({ queryKey: queryKeys.incidents, queryFn: api.incidents });

  if (serviceQuery.isLoading) {
    return <LoadingState label="Loading service" />;
  }

  if (serviceQuery.isError || !serviceQuery.data) {
    return <ErrorState message="Unable to load this service." />;
  }

  const service = serviceQuery.data;
  const incidents = (incidentsQuery.data ?? []).filter((incident) => incident.serviceId === service.id);

  return (
    <div>
      <PageHeader title={service.name} eyebrow={service.environment} />

      <div className="grid gap-6 lg:grid-cols-[minmax(0,0.7fr)_minmax(320px,0.3fr)]">
        <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
          <div className="flex items-start justify-between gap-4">
            <div>
              <h2 className="text-lg font-semibold text-ink">Service details</h2>
              <p className="mt-2 text-sm leading-6 text-slate-600">{service.description}</p>
            </div>
            <StatusBadge status={service.status} />
          </div>

          <dl className="mt-6 grid gap-4 sm:grid-cols-2">
            <div>
              <dt className="text-xs uppercase text-slate-500">Owner</dt>
              <dd className="mt-1 text-sm font-medium text-ink">{service.owner}</dd>
            </div>
            <div>
              <dt className="text-xs uppercase text-slate-500">Updated</dt>
              <dd className="mt-1 text-sm font-medium text-ink">{formatDateTime(service.updatedAt)}</dd>
            </div>
            <div className="sm:col-span-2">
              <dt className="text-xs uppercase text-slate-500">Healthcheck</dt>
              <dd className="mt-1 flex items-center gap-2 break-all text-sm font-medium text-ink">
                <LinkIcon aria-hidden className="size-4 shrink-0 text-slate-400" />
                {service.healthcheckUrl}
              </dd>
            </div>
          </dl>
        </section>

        <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
          <div className="mb-4 flex items-center gap-2">
            <Activity aria-hidden className="size-5 text-ocean" />
            <h2 className="text-base font-semibold text-ink">Linked incidents</h2>
          </div>
          <div className="space-y-3">
            {incidents.length > 0 ? (
              incidents.map((incident) => (
                <div key={incident.id} className="rounded-md border border-line p-3">
                  <div className="mb-2 flex items-center justify-between gap-2">
                    <p className="text-sm font-semibold text-ink">{incident.title}</p>
                    <SeverityBadge severity={incident.severity} />
                  </div>
                  <p className="text-xs text-slate-500">{incident.status}</p>
                </div>
              ))
            ) : (
              <p className="text-sm text-slate-500">No incidents linked to this service.</p>
            )}
          </div>
        </section>
      </div>
    </div>
  );
}
