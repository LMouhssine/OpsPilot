package com.opspilot.finops.application;

import com.opspilot.finops.api.FinopsSummaryResponse;
import com.opspilot.finops.domain.Budget;
import com.opspilot.finops.domain.CloudCostRecord;
import com.opspilot.finops.repository.BudgetRepository;
import com.opspilot.finops.repository.CloudCostRecordRepository;
import com.opspilot.services.domain.ServiceEnvironment;
import com.opspilot.shared.security.CurrentUserContext;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FinopsService {

    private final CloudCostRecordRepository cloudCostRecordRepository;
    private final BudgetRepository budgetRepository;

    public FinopsService(CloudCostRecordRepository cloudCostRecordRepository, BudgetRepository budgetRepository) {
        this.cloudCostRecordRepository = cloudCostRecordRepository;
        this.budgetRepository = budgetRepository;
    }

    @Transactional(readOnly = true)
    public FinopsSummaryResponse summary() {
        UUID organizationId = CurrentUserContext.get().organizationId();
        YearMonth currentMonth = YearMonth.now(ZoneOffset.UTC);
        LocalDate start = currentMonth.atDay(1);
        LocalDate end = currentMonth.atEndOfMonth();
        List<CloudCostRecord> records = cloudCostRecordRepository.findByOrganizationIdAndUsageDateBetween(organizationId, start, end);
        String currency = records.stream().findFirst().map(CloudCostRecord::getCurrency).orElse("EUR");

        List<FinopsSummaryResponse.ServiceCostSummary> serviceCosts = records.stream()
            .collect(Collectors.groupingBy(record -> record.getService().getId()))
            .values()
            .stream()
            .map(group -> new FinopsSummaryResponse.ServiceCostSummary(
                group.getFirst().getService().getName(),
                group.getFirst().getService().getEnvironment(),
                sum(group),
                group.getFirst().getCurrency()
            ))
            .sorted(Comparator.comparing(FinopsSummaryResponse.ServiceCostSummary::cost).reversed())
            .toList();

        Map<ServiceEnvironment, BigDecimal> actualByEnvironment = records.stream()
            .collect(Collectors.groupingBy(record -> record.getService().getEnvironment(), Collectors.reducing(BigDecimal.ZERO, CloudCostRecord::getAmount, BigDecimal::add)));

        List<FinopsSummaryResponse.BudgetSummary> budgets = budgetRepository.findByOrganizationId(organizationId).stream()
            .map(budget -> toBudgetSummary(budget, actualByEnvironment))
            .toList();

        return new FinopsSummaryResponse(currentMonth.toString(), sum(records), currency, serviceCosts, budgets);
    }

    private FinopsSummaryResponse.BudgetSummary toBudgetSummary(Budget budget, Map<ServiceEnvironment, BigDecimal> actualByEnvironment) {
        BigDecimal actual = actualByEnvironment.getOrDefault(budget.getEnvironment(), BigDecimal.ZERO);
        return new FinopsSummaryResponse.BudgetSummary(
            budget.getEnvironment(),
            budget.getMonthlyLimit(),
            actual,
            actual.compareTo(budget.getMonthlyLimit()) > 0,
            budget.getCurrency()
        );
    }

    private BigDecimal sum(List<CloudCostRecord> records) {
        return records.stream().map(CloudCostRecord::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
