{{- define "opspilot.name" -}}
{{- default .Chart.Name .Values.nameOverride | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "opspilot.fullname" -}}
{{- if .Values.fullnameOverride -}}
{{- .Values.fullnameOverride | trunc 63 | trimSuffix "-" -}}
{{- else -}}
{{- $name := default .Chart.Name .Values.nameOverride -}}
{{- if contains $name .Release.Name -}}
{{- .Release.Name | trunc 63 | trimSuffix "-" -}}
{{- else -}}
{{- printf "%s-%s" .Release.Name $name | trunc 63 | trimSuffix "-" -}}
{{- end -}}
{{- end -}}
{{- end -}}

{{- define "opspilot.labels" -}}
helm.sh/chart: {{ printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | quote }}
app.kubernetes.io/part-of: opspilot
app.kubernetes.io/managed-by: {{ .Release.Service | quote }}
{{- end -}}

{{- define "opspilot.selectorLabels" -}}
app.kubernetes.io/instance: {{ .Release.Name | quote }}
{{- end -}}

{{- define "opspilot.backendSecretName" -}}
{{- if .Values.backend.secrets.existingSecret -}}
{{- .Values.backend.secrets.existingSecret -}}
{{- else -}}
{{- printf "%s-runtime" (include "opspilot.fullname" .) -}}
{{- end -}}
{{- end -}}
