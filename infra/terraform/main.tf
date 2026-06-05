locals {
  common_labels = {
    app         = var.project_name
    environment = var.environment
    managed_by  = "terraform"
  }

  planned_capabilities = {
    database       = var.enable_managed_database
    cache          = var.enable_managed_cache
    message_broker = var.enable_message_broker
  }
}
