package com.opspilot.finops.domain;

import com.opspilot.organizations.domain.Organization;
import com.opspilot.services.domain.ServiceEnvironment;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "budgets")
public class Budget {

    @Id
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private ServiceEnvironment environment;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal monthlyLimit;

    @Column(nullable = false, length = 3)
    private String currency;

    protected Budget() {
    }

    public ServiceEnvironment getEnvironment() {
        return environment;
    }

    public BigDecimal getMonthlyLimit() {
        return monthlyLimit;
    }

    public String getCurrency() {
        return currency;
    }
}
