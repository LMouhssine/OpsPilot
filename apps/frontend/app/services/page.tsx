"use client";

import { useQuery } from "@tanstack/react-query";
import { Activity } from "lucide-react";
import { EmptyState } from "@/components/empty-state";
import { ErrorState } from "@/components/error-state";
import { LoadingState } from "@/components/loading-state";
import { PageHeader } from "@/components/page-header";
import { ServiceHealthTable } from "@/components/service-health-table";
import { api } from "@/lib/api";
import { queryKeys } from "@/lib/query-keys";

export default function ServicesPage() {
  const servicesQuery = useQuery({ queryKey: queryKeys.services, queryFn: api.services });

  if (servicesQuery.isLoading) {
    return <LoadingState label="Loading services" />;
  }

  if (servicesQuery.isError) {
    return <ErrorState message="Unable to load services from the backend API." />;
  }

  const services = servicesQuery.data ?? [];

  return (
    <div>
      <PageHeader title="Services" eyebrow="Monitoring" />
      {services.length > 0 ? (
        <ServiceHealthTable services={services} />
      ) : (
        <EmptyState icon={Activity} title="No monitored services" message="The current organization has no services yet." />
      )}
    </div>
  );
}
