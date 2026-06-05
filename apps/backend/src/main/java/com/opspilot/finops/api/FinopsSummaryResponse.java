package com.opspilot.finops.api;

import com.opspilot.services.domain.ServiceEnvironment;
import java.math.BigDecimal;
import java.util.List;

public record FinopsSummaryResponse(
    String period,
    BigDecimal totalCost,
    String currency,
    List<ServiceCostSummary> services,
    List<BudgetSummary> budgets
) {
    public record ServiceCostSummary(String serviceName, ServiceEnvironment environment, BigDecimal cost, String currency) {
    }

    public record BudgetSummary(ServiceEnvironment environment, BigDecimal monthlyLimit, BigDecimal actualCost, boolean exceeded, String currency) {
    }
}
