export function LoadingState({ label = "Loading" }: { label?: string }) {
  return (
    <div className="rounded-lg border border-line bg-white p-8 text-sm text-slate-500 shadow-subtle">
      {label}
    </div>
  );
}
