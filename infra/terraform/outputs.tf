output "project_name" {
  description = "Resolved project name."
  value       = var.project_name
}

output "environment" {
  description = "Resolved environment name."
  value       = var.environment
}

output "common_labels" {
  description = "Labels future provider-specific modules should apply to resources."
  value       = local.common_labels
}

output "planned_capabilities" {
  description = "Feature flags documenting which infrastructure capabilities are intended for provider modules."
  value       = local.planned_capabilities
}
