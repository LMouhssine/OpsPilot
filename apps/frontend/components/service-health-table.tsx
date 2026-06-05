"use client";

import { useMutation, useQueryClient } from "@tanstack/react-query";
import { ArrowUpRight, RefreshCcw } from "lucide-react";
import Link from "next/link";
import { api } from "@/lib/api";
import { formatDateTime } from "@/lib/format";
import { queryKeys } from "@/lib/query-keys";
import type { MonitoredService, ServiceStatus } from "@/lib/schemas";
import { StatusBadge } from "@/components/status-badge";

const statuses: ServiceStatus[] = ["HEALTHY", "DEGRADED", "DOWN", "UNKNOWN"];

export function ServiceHealthTable({ services }: { services: MonitoredService[] }) {
  const queryClient = useQueryClient();
  const mutation = useMutation({
    mutationFn: ({ id, status }: { id: string; status: ServiceStatus }) => api.updateServiceStatus(id, status),
    onSuccess: async (service) => {
      await Promise.all([
        queryClient.invalidateQueries({ queryKey: queryKeys.services }),
        queryClient.invalidateQueries({ queryKey: queryKeys.service(service.id) })
      ]);
    }
  });

  return (
    <div className="overflow-hidden rounded-lg border border-line bg-white shadow-subtle">
      <div className="overflow-x-auto">
        <table className="min-w-full divide-y divide-line text-sm">
          <thead className="bg-slatepanel text-left text-xs uppercase text-slate-500">
            <tr>
              <th className="px-4 py-3 font-semibold">Service</th>
              <th className="px-4 py-3 font-semibold">Environment</th>
              <th className="px-4 py-3 font-semibold">Status</th>
              <th className="px-4 py-3 font-semibold">Owner</th>
              <th className="px-4 py-3 font-semibold">Updated</th>
              <th className="px-4 py-3 font-semibold">Action</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-line">
            {services.map((service) => (
              <tr key={service.id} className="align-middle">
                <td className="px-4 py-3">
                  <Link href={`/services/${service.id}`} className="focus-ring inline-flex items-center gap-2 font-medium text-ink hover:text-ocean">
                    {service.name}
                    <ArrowUpRight aria-hidden className="size-3.5" />
                  </Link>
                  <p className="mt-1 max-w-sm text-xs text-slate-500">{service.description}</p>
                </td>
                <td className="px-4 py-3 text-slate-700">{service.environment}</td>
                <td className="px-4 py-3">
                  <StatusBadge status={service.status} />
                </td>
                <td className="px-4 py-3 text-slate-700">{service.owner}</td>
                <td className="px-4 py-3 text-slate-500">{formatDateTime(service.updatedAt)}</td>
                <td className="px-4 py-3">
                  <div className="flex items-center gap-2">
                    <select
                      aria-label={`Set status for ${service.name}`}
                      className="focus-ring rounded-md border border-line bg-white px-2 py-1 text-xs"
                      value={service.status}
                      onChange={(event) => mutation.mutate({ id: service.id, status: event.target.value as ServiceStatus })}
                    >
                      {statuses.map((status) => (
                        <option key={status} value={status}>
                          {status}
                        </option>
                      ))}
                    </select>
                    {mutation.isPending ? <RefreshCcw aria-hidden className="size-4 animate-spin text-slate-400" /> : null}
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
