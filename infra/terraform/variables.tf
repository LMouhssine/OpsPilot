variable "project_name" {
  description = "Short project identifier used for naming examples."
  type        = string
  default     = "opspilot"

  validation {
    condition     = can(regex("^[a-z][a-z0-9-]{2,30}$", var.project_name))
    error_message = "project_name must be 3-31 lowercase letters, numbers, or hyphens, starting with a letter."
  }
}

variable "environment" {
  description = "Logical environment name for examples and labels."
  type        = string
  default     = "dev"

  validation {
    condition     = contains(["dev", "staging", "prod"], var.environment)
    error_message = "environment must be one of dev, staging, or prod."
  }
}

variable "region" {
  description = "Cloud or platform region placeholder. No provider is configured by default."
  type        = string
  default     = "local"
}

variable "enable_managed_database" {
  description = "Design flag for future managed PostgreSQL modules. This skeleton does not create resources."
  type        = bool
  default     = false
}

variable "enable_managed_cache" {
  description = "Design flag for future Redis modules. This skeleton does not create resources."
  type        = bool
  default     = false
}

variable "enable_message_broker" {
  description = "Design flag for future RabbitMQ or broker modules. This skeleton does not create resources."
  type        = bool
  default     = false
}
