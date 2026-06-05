import { ReactNode } from "react";

export function PageHeader({
  title,
  eyebrow,
  action
}: {
  title: string;
  eyebrow?: string;
  action?: ReactNode;
}) {
  return (
    <div className="mb-6 flex flex-col justify-between gap-4 sm:flex-row sm:items-end">
      <div>
        {eyebrow ? <p className="mb-1 text-xs font-semibold uppercase text-ocean">{eyebrow}</p> : null}
        <h1 className="text-2xl font-semibold tracking-normal text-ink sm:text-3xl">{title}</h1>
      </div>
      {action ? <div>{action}</div> : null}
    </div>
  );
}
