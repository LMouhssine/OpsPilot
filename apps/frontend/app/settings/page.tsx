"use client";

import { Settings } from "lucide-react";
import { PageHeader } from "@/components/page-header";

export default function SettingsPage() {
  return (
    <div>
      <PageHeader title="Settings" eyebrow="Demo tenant" />
      <div className="grid gap-6 lg:grid-cols-2">
        <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
          <div className="mb-4 flex items-center gap-2">
            <Settings aria-hidden className="size-5 text-ocean" />
            <h2 className="text-base font-semibold text-ink">Simulated authentication</h2>
          </div>
          <dl className="space-y-4 text-sm">
            <div>
              <dt className="text-xs uppercase text-slate-500">Organization header</dt>
              <dd className="mt-1 font-mono text-slate-800">X-Organization-Id</dd>
            </div>
            <div>
              <dt className="text-xs uppercase text-slate-500">User header</dt>
              <dd className="mt-1 font-mono text-slate-800">X-User-Email</dd>
            </div>
            <div>
              <dt className="text-xs uppercase text-slate-500">Role header</dt>
              <dd className="mt-1 font-mono text-slate-800">X-User-Role</dd>
            </div>
          </dl>
        </section>

        <section className="rounded-lg border border-line bg-white p-5 shadow-subtle">
          <h2 className="text-base font-semibold text-ink">Demo organization</h2>
          <dl className="mt-4 space-y-4 text-sm">
            <div>
              <dt className="text-xs uppercase text-slate-500">Name</dt>
              <dd className="mt-1 text-slate-800">Demo Engineering</dd>
            </div>
            <div>
              <dt className="text-xs uppercase text-slate-500">Organization ID</dt>
              <dd className="mt-1 break-all font-mono text-slate-800">00000000-0000-0000-0000-000000000001</dd>
            </div>
            <div>
              <dt className="text-xs uppercase text-slate-500">Default role</dt>
              <dd className="mt-1 text-slate-800">ADMIN</dd>
            </div>
          </dl>
        </section>
      </div>
    </div>
  );
}
