import { formatCurrency } from "@/lib/format";
import type { FinopsSummary } from "@/lib/schemas";

export function CostChart({ summary }: { summary: FinopsSummary }) {
  const max = Math.max(...summary.services.map((service) => service.cost), 1);

  return (
    <div className="rounded-lg border border-line bg-white p-5 shadow-subtle">
      <div className="mb-5 flex items-center justify-between gap-4">
        <div>
          <h2 className="text-base font-semibold text-ink">Monthly cost</h2>
          <p className="text-sm text-slate-500">{summary.period}</p>
        </div>
        <div className="text-right">
          <p className="text-2xl font-semibold text-ink">{formatCurrency(summary.totalCost, summary.currency)}</p>
          <p className="text-xs text-slate-500">Total</p>
        </div>
      </div>

      <div className="space-y-4">
        {summary.services.map((service) => (
          <div key={service.serviceName}>
            <div className="mb-1 flex items-center justify-between gap-3 text-sm">
              <span className="font-medium text-slate-700">{service.serviceName}</span>
              <span className="text-slate-500">{formatCurrency(service.cost, service.currency)}</span>
            </div>
            <div className="h-3 overflow-hidden rounded bg-slate-100">
              <div
                className="h-full rounded bg-ocean"
                style={{ width: `${Math.max((service.cost / max) * 100, 5)}%` }}
              />
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
