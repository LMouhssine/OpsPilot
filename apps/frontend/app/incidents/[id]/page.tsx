"use client";

import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { CheckCircle2, CircleAlert } from "lucide-react";
import { useParams } from "next/navigation";
import { AiPostmortemPanel } from "@/components/ai-postmortem-panel";
import { ErrorState } from "@/components/error-state";
import { IncidentTimeline } from "@/components/incident-timeline";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { SeverityBadge } from "@/components/severity-badge";
import { api } from "@/lib/api";
import { formatDateTime } from "@/lib/format";
import { queryKeys } from "@/lib/query-keys";

export default function IncidentDetailPage() {
  const params = useParams<{ id: string }>();
  const queryClient = useQueryClient();
  const incidentQuery = useQuery({ queryKey: queryKeys.incident(params.id), queryFn: () => api.incident(params.id) });

  const acknowledgeMutation = useMutation({
    mutationFn: () => api.acknowledgeIncident(params.id),
    onSuccess: async () => {
      await Promise.all([
        queryClient.invalidateQueries({ queryKey: queryKeys.incident(params.id) }),
        queryClient.invalidateQueries({ queryKey: queryKeys.incidents })
      ]);
    }
  });

  const resolveMutation = useMutation({
    mutationFn: () => api.resolveIncident(params.id),
    onSuccess: async () => {
      await Promise.all([
        queryClient.invalidateQueries({ queryKey: queryKeys.incident(params.id) }),
        queryClient.invalidateQueries({ queryKey: queryKeys.incidents })
      ]);
    }
  });

  if (incidentQuery.isLoading) {
    return <LoadingState label="Loading incident" />;
  }

  if (incidentQuery.isError || !incidentQuery.data) {
    return <ErrorState message="Unable to load this incident." />;
  }

  const incident = incidentQuery.data;

  return (
    <div>
      <PageHeader
        title={incident.title}
        eyebrow={`${incident.serviceName} / ${incident.status}`}
        action={
          <div className="flex flex-wrap gap-2">
            <button
              type="button"
              className="focus-ring inline-flex items-center gap-2 rounded-md border border-line bg-white px-3 py-2 text-sm font-medium text-slate-700 hover:bg-slatepanel"
              onClick={() => acknowledgeMutation.mutate()}
              disabled={incident.status !== "OPEN"}
            >
              <CircleAlert aria-hidden className="size-4" />
              Acknowledge
            </button>
            <button
              type="button"
              className="focus-ring inline-flex items-center gap-2 rounded-md bg-ink px-3 py-2 text-sm font-medium text-white hover:bg-slate-800"
              onClick={() => resolveMutation.mutate()}
              disabled={incident.status === "RESOLVED"}
            >
              <CheckCircle2 aria-hidden className="size-4" />
              Resolve
            </button>
          </div>
        }
      />

      <div className="grid gap-6 xl:grid-cols-[minmax(0,0.62fr)_minmax(360px,0.38fr)]">
        <div className="space-y-6">
          <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
            <div className="flex flex-wrap items-center gap-3">
              <SeverityBadge severity={incident.severity} />
              <span className="rounded bg-slate-100 px-2 py-1 text-xs font-semibold text-slate-700">{incident.status}</span>
            </div>
            <p className="mt-4 text-sm leading-6 text-slate-700">{incident.description}</p>
            <dl className="mt-6 grid gap-4 sm:grid-cols-3">
              <div>
                <dt className="text-xs uppercase text-slate-500">Assignee</dt>
                <dd className="mt-1 text-sm font-medium text-ink">{incident.assignedTo}</dd>
              </div>
              <div>
                <dt className="text-xs uppercase text-slate-500">Created</dt>
                <dd className="mt-1 text-sm font-medium text-ink">{formatDateTime(incident.createdAt)}</dd>
              </div>
              <div>
                <dt className="text-xs uppercase text-slate-500">Resolved</dt>
                <dd className="mt-1 text-sm font-medium text-ink">{formatDateTime(incident.resolvedAt)}</dd>
              </div>
            </dl>
          </section>

          <IncidentTimeline events={incident.timeline} />
        </div>

        <AiPostmortemPanel incidentId={incident.id} initialPostmortem={incident.postmortemMarkdown} />
      </div>
    </div>
  );
}
