package com.opspilot.finops.repository;

import com.opspilot.finops.domain.Budget;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, UUID> {

    List<Budget> findByOrganizationId(UUID organizationId);
}
