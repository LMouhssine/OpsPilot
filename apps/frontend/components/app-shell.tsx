"use client";

import clsx from "clsx";
import {
  Activity,
  Banknote,
  ClipboardList,
  Gauge,
  Settings,
  ShieldCheck,
  Siren
} from "lucide-react";
import Link from "next/link";
import { usePathname } from "next/navigation";
import { ReactNode } from "react";

const navItems = [
  { href: "/", label: "Dashboard", icon: Gauge },
  { href: "/services", label: "Services", icon: Activity },
  { href: "/incidents", label: "Incidents", icon: Siren },
  { href: "/finops", label: "FinOps", icon: Banknote },
  { href: "/audit-logs", label: "Audit", icon: ClipboardList },
  { href: "/settings", label: "Settings", icon: Settings }
];

export function AppShell({ children }: { children: ReactNode }) {
  const pathname = usePathname();

  return (
    <div className="min-h-screen">
      <aside className="fixed inset-y-0 left-0 z-20 hidden w-64 border-r border-line bg-white/90 px-4 py-5 backdrop-blur lg:block">
        <div className="mb-8 flex items-center gap-3 px-2">
          <div className="grid size-10 place-items-center rounded-md bg-ink text-white">
            <ShieldCheck aria-hidden className="size-5" />
          </div>
          <div>
            <div className="text-base font-semibold tracking-normal">OpsPilot</div>
            <div className="text-xs text-slate-500">Demo Engineering</div>
          </div>
        </div>

        <nav className="space-y-1">
          {navItems.map((item) => {
            const Icon = item.icon;
            const active = item.href === "/" ? pathname === "/" : pathname.startsWith(item.href);
            return (
              <Link
                key={item.href}
                href={item.href}
                className={clsx(
                  "focus-ring flex items-center gap-3 rounded-md px-3 py-2 text-sm font-medium transition",
                  active ? "bg-ink text-white shadow-subtle" : "text-slate-600 hover:bg-slatepanel hover:text-ink"
                )}
              >
                <Icon aria-hidden className="size-4" />
                {item.label}
              </Link>
            );
          })}
        </nav>
      </aside>

      <div className="lg:pl-64">
        <header className="sticky top-0 z-10 border-b border-line bg-white/85 px-4 py-3 backdrop-blur lg:hidden">
          <div className="flex items-center justify-between">
            <Link href="/" className="flex items-center gap-2 font-semibold">
              <ShieldCheck aria-hidden className="size-5" />
              OpsPilot
            </Link>
          </div>
          <nav className="mt-3 flex gap-2 overflow-x-auto pb-1">
            {navItems.map((item) => {
              const Icon = item.icon;
              return (
                <Link
                  key={item.href}
                  href={item.href}
                  className="focus-ring flex shrink-0 items-center gap-2 rounded-md border border-line bg-white px-3 py-2 text-sm text-slate-700"
                >
                  <Icon aria-hidden className="size-4" />
                  {item.label}
                </Link>
              );
            })}
          </nav>
        </header>

        <main className="mx-auto max-w-7xl px-4 py-6 sm:px-6 lg:px-8">{children}</main>
      </div>
    </div>
  );
}
