# OpsPilot Frontend

Next.js dashboard for the OpsPilot SaaS MVP.

## Features

- Dashboard overview for service health, open incidents, monthly cost, and audit activity.
- Monitored services list and detail view.
- Incident list, detail view, timeline, and AI post-mortem panel.
- FinOps monthly cost summary and budget status.
- Audit log and settings pages.
- Zod schemas for API responses.
- TanStack Query for loading, error, and cache states.
- Tailwind CSS design system.

## Local Development

```bash
npm install
npm run dev
```

The frontend expects the backend at `http://localhost:8080` unless `NEXT_PUBLIC_API_BASE_URL` is set.
