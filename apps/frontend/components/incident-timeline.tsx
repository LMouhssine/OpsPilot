import { Clock3 } from "lucide-react";
import { formatDateTime } from "@/lib/format";
import type { TimelineEvent } from "@/lib/schemas";

export function IncidentTimeline({ events }: { events: TimelineEvent[] }) {
  return (
    <div className="rounded-lg border border-line bg-white p-5 shadow-subtle">
      <h2 className="mb-4 text-base font-semibold text-ink">Timeline</h2>
      <div className="space-y-4">
        {events.map((event) => (
          <div key={event.id} className="flex gap-3">
            <div className="mt-1 grid size-8 shrink-0 place-items-center rounded-md bg-blue-50 text-ocean">
              <Clock3 aria-hidden className="size-4" />
            </div>
            <div className="min-w-0">
              <div className="flex flex-wrap items-center gap-2">
                <span className="text-sm font-semibold text-ink">{event.eventType}</span>
                <span className="text-xs text-slate-500">{formatDateTime(event.createdAt)}</span>
              </div>
              <p className="mt-1 text-sm text-slate-700">{event.message}</p>
              <p className="mt-1 text-xs text-slate-500">{event.createdBy}</p>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
