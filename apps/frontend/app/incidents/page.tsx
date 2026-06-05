"use client";

import { useQuery } from "@tanstack/react-query";
import { Siren } from "lucide-react";
import Link from "next/link";
import { EmptyState } from "@/components/empty-state";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { SeverityBadge } from "@/components/severity-badge";
import { formatDateTime } from "@/lib/format";
import { api } from "@/lib/api";
import { queryKeys } from "@/lib/query-keys";

export default function IncidentsPage() {
  const incidentsQuery = useQuery({ queryKey: queryKeys.incidents, queryFn: api.incidents });

  if (incidentsQuery.isLoading) {
    return <LoadingState label="Loading incidents" />;
  }

  if (incidentsQuery.isError) {
    return <ErrorState message="Unable to load incidents from the backend API." />;
  }

  const incidents = incidentsQuery.data ?? [];

  return (
    <div>
      <PageHeader title="Incidents" eyebrow="Response" />
      {incidents.length > 0 ? (
        <div className="overflow-hidden rounded-lg border border-line bg-white shadow-subtle">
          <div className="overflow-x-auto">
            <table className="min-w-full divide-y divide-line text-sm">
              <thead className="bg-slatepanel text-left text-xs uppercase text-slate-500">
                <tr>
                  <th className="px-4 py-3 font-semibold">Incident</th>
                  <th className="px-4 py-3 font-semibold">Service</th>
                  <th className="px-4 py-3 font-semibold">Severity</th>
                  <th className="px-4 py-3 font-semibold">Status</th>
                  <th className="px-4 py-3 font-semibold">Assignee</th>
                  <th className="px-4 py-3 font-semibold">Created</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-line">
                {incidents.map((incident) => (
                  <tr key={incident.id}>
                    <td className="px-4 py-3">
                      <Link href={`/incidents/${incident.id}`} className="focus-ring font-medium text-ink hover:text-ocean">
                        {incident.title}
                      </Link>
                    </td>
                    <td className="px-4 py-3 text-slate-700">{incident.serviceName}</td>
                    <td className="px-4 py-3">
                      <SeverityBadge severity={incident.severity} />
                    </td>
                    <td className="px-4 py-3 text-slate-700">{incident.status}</td>
                    <td className="px-4 py-3 text-slate-700">{incident.assignedTo}</td>
                    <td className="px-4 py-3 text-slate-500">{formatDateTime(incident.createdAt)}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      ) : (
        <EmptyState icon={Siren} title="No incidents" message="The current organization has no incidents." />
      )}
    </div>
  );
}
