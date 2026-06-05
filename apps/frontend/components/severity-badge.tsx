import clsx from "clsx";
import type { IncidentSeverity } from "@/lib/schemas";

export function SeverityBadge({ severity }: { severity: IncidentSeverity }) {
  const classes: Record<IncidentSeverity, string> = {
    SEV1: "bg-rose-50 text-rose-700 ring-rose-200",
    SEV2: "bg-orange-50 text-orange-700 ring-orange-200",
    SEV3: "bg-amber-50 text-amber-700 ring-amber-200",
    SEV4: "bg-blue-50 text-blue-700 ring-blue-200"
  };

  return (
    <span className={clsx("inline-flex rounded px-2 py-1 text-xs font-semibold ring-1", classes[severity])}>
      {severity}
    </span>
  );
}
