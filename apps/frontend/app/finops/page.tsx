"use client";

import { useQuery } from "@tanstack/react-query";
import { Banknote } from "lucide-react";
import { CostChart } from "@/components/cost-chart";
import { EmptyState } from "@/components/empty-state";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { formatCurrency } from "@/lib/format";
import { api } from "@/lib/api";
import { queryKeys } from "@/lib/query-keys";

export default function FinopsPage() {
  const finopsQuery = useQuery({ queryKey: queryKeys.finops, queryFn: api.finopsSummary });

  if (finopsQuery.isLoading) {
    return <LoadingState label="Loading FinOps summary" />;
  }

  if (finopsQuery.isError) {
    return <ErrorState message="Unable to load FinOps summary from the backend API." />;
  }

  const summary = finopsQuery.data;

  return (
    <div>
      <PageHeader title="FinOps" eyebrow="Cost control" />
      {summary ? (
        <div className="space-y-6">
          <CostChart summary={summary} />
          <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
            <h2 className="mb-4 text-base font-semibold text-ink">Environment budgets</h2>
            <div className="grid gap-4 md:grid-cols-2">
              {summary.budgets.map((budget) => (
                <div key={budget.environment} className="rounded-md border border-line p-4">
                  <div className="flex items-center justify-between gap-4">
                    <div>
                      <p className="font-semibold text-ink">{budget.environment}</p>
                      <p className="text-sm text-slate-500">
                        {formatCurrency(budget.actualCost, budget.currency)} / {formatCurrency(budget.monthlyLimit, budget.currency)}
                      </p>
                    </div>
                    <span className={budget.exceeded ? "text-sm font-semibold text-rose" : "text-sm font-semibold text-mint"}>
                      {budget.exceeded ? "Exceeded" : "Within budget"}
                    </span>
                  </div>
                </div>
              ))}
            </div>
          </section>
        </div>
      ) : (
        <EmptyState icon={Banknote} title="No cost data" message="No cloud cost records are available." />
      )}
    </div>
  );
}
