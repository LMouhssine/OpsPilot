"use client";

import { useQuery } from "@tanstack/react-query";
import { ClipboardList } from "lucide-react";
import { EmptyState } from "@/components/empty-state";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { api } from "@/lib/api";
import { formatDateTime } from "@/lib/format";
import { queryKeys } from "@/lib/query-keys";

export default function AuditLogsPage() {
  const auditQuery = useQuery({ queryKey: queryKeys.auditLogs, queryFn: api.auditLogs });

  if (auditQuery.isLoading) {
    return <LoadingState label="Loading audit logs" />;
  }

  if (auditQuery.isError) {
    return <ErrorState message="Unable to load audit logs from the backend API." />;
  }

  const logs = auditQuery.data ?? [];

  return (
    <div>
      <PageHeader title="Audit logs" eyebrow="Security" />
      {logs.length > 0 ? (
        <div className="overflow-hidden rounded-lg border border-line bg-white shadow-subtle">
          <div className="overflow-x-auto">
            <table className="min-w-full divide-y divide-line text-sm">
              <thead className="bg-slatepanel text-left text-xs uppercase text-slate-500">
                <tr>
                  <th className="px-4 py-3 font-semibold">Action</th>
                  <th className="px-4 py-3 font-semibold">Actor</th>
                  <th className="px-4 py-3 font-semibold">Target</th>
                  <th className="px-4 py-3 font-semibold">Details</th>
                  <th className="px-4 py-3 font-semibold">Time</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-line">
                {logs.map((log) => (
                  <tr key={log.id}>
                    <td className="px-4 py-3 font-medium text-ink">{log.action}</td>
                    <td className="px-4 py-3 text-slate-700">{log.actorEmail}</td>
                    <td className="px-4 py-3 text-slate-700">{log.targetType}</td>
                    <td className="px-4 py-3 text-slate-600">{log.details}</td>
                    <td className="px-4 py-3 text-slate-500">{formatDateTime(log.createdAt)}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      ) : (
        <EmptyState icon={ClipboardList} title="No audit logs" message="No activity has been recorded yet." />
      )}
    </div>
  );
}
