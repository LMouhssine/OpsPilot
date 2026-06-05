import clsx from "clsx";
import type { ServiceStatus } from "@/lib/schemas";

export function StatusBadge({ status }: { status: ServiceStatus }) {
  const classes: Record<ServiceStatus, string> = {
    HEALTHY: "bg-emerald-50 text-emerald-700 ring-emerald-200",
    DEGRADED: "bg-amber-50 text-amber-700 ring-amber-200",
    DOWN: "bg-rose-50 text-rose-700 ring-rose-200",
    UNKNOWN: "bg-slate-100 text-slate-700 ring-slate-200"
  };

  return (
    <span className={clsx("inline-flex rounded px-2 py-1 text-xs font-semibold ring-1", classes[status])}>
      {status}
    </span>
  );
}
