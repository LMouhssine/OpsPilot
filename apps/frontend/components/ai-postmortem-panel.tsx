"use client";

import { useMutation, useQueryClient } from "@tanstack/react-query";
import { Bot, FileText, Sparkles } from "lucide-react";
import { useState } from "react";
import { api } from "@/lib/api";
import { queryKeys } from "@/lib/query-keys";

export function AiPostmortemPanel({ incidentId, initialPostmortem }: { incidentId: string; initialPostmortem: string | null }) {
  const queryClient = useQueryClient();
  const [content, setContent] = useState(initialPostmortem);

  const summaryMutation = useMutation({
    mutationFn: () => api.aiSummary(incidentId),
    onSuccess: (response) => setContent(response.content)
  });

  const postmortemMutation = useMutation({
    mutationFn: () => api.aiPostmortem(incidentId),
    onSuccess: async (response) => {
      setContent(response.content);
      await queryClient.invalidateQueries({ queryKey: queryKeys.incident(incidentId) });
    }
  });

  return (
    <div className="rounded-lg border border-line bg-white p-5 shadow-subtle">
      <div className="mb-4 flex flex-col justify-between gap-3 sm:flex-row sm:items-center">
        <div className="flex items-center gap-2">
          <div className="grid size-9 place-items-center rounded-md bg-emerald-50 text-mint">
            <Bot aria-hidden className="size-5" />
          </div>
          <h2 className="text-base font-semibold text-ink">AI assistant</h2>
        </div>
        <div className="flex flex-wrap gap-2">
          <button
            type="button"
            className="focus-ring inline-flex items-center gap-2 rounded-md border border-line bg-white px-3 py-2 text-sm font-medium text-slate-700 hover:bg-slatepanel"
            onClick={() => summaryMutation.mutate()}
          >
            <Sparkles aria-hidden className="size-4" />
            Summary
          </button>
          <button
            type="button"
            className="focus-ring inline-flex items-center gap-2 rounded-md bg-ink px-3 py-2 text-sm font-medium text-white hover:bg-slate-800"
            onClick={() => postmortemMutation.mutate()}
          >
            <FileText aria-hidden className="size-4" />
            Post-mortem
          </button>
        </div>
      </div>

      {summaryMutation.isPending || postmortemMutation.isPending ? (
        <p className="text-sm text-slate-500">Generating deterministic response</p>
      ) : null}

      {content ? (
        <pre className="max-h-[32rem] overflow-auto whitespace-pre-wrap rounded-md bg-slatepanel p-4 text-sm leading-6 text-slate-800">
          {content}
        </pre>
      ) : (
        <div className="rounded-md border border-dashed border-line p-5 text-sm text-slate-500">
          No generated content yet.
        </div>
      )}
    </div>
  );
}
