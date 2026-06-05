import { LucideIcon } from "lucide-react";

export function StatCard({
  label,
  value,
  detail,
  icon: Icon,
  tone = "blue"
}: {
  label: string;
  value: string;
  detail: string;
  icon: LucideIcon;
  tone?: "blue" | "green" | "amber" | "rose";
}) {
  const tones = {
    blue: "bg-blue-50 text-ocean",
    green: "bg-emerald-50 text-mint",
    amber: "bg-amber-50 text-amber",
    rose: "bg-rose-50 text-rose"
  };

  return (
    <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
      <div className="flex items-start justify-between gap-4">
        <div>
          <p className="text-sm font-medium text-slate-500">{label}</p>
          <p className="mt-2 text-3xl font-semibold tracking-normal text-ink">{value}</p>
        </div>
        <div className={`grid size-10 place-items-center rounded-md ${tones[tone]}`}>
          <Icon aria-hidden className="size-5" />
        </div>
      </div>
      <p className="mt-4 text-sm text-slate-600">{detail}</p>
    </section>
  );
}
