package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.InvestmentType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "investments")
public class Investment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_profile_id", nullable = false)
    private FinancialProfile financialProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvestmentType type;

    @Column(length = 255)
    private String name;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(precision = 19, scale = 2)
    private BigDecimal currentValue;

    @Version
    private Long version;

    protected Investment() {}

    // Only FinancialProfile creates children, keeping the association consistent.
    Investment(FinancialProfile financialProfile, InvestmentType type, String name, BigDecimal amount, BigDecimal currentValue) {
        this.financialProfile = Objects.requireNonNull(financialProfile, "Financial profile is required");
        updateDetails(type, name, amount, currentValue);
    }

    public void updateDetails(InvestmentType type, String name, BigDecimal amount, BigDecimal currentValue) {
        if (type == null) throw new IllegalArgumentException("Type is required");
        amount = FinancialAmounts.optionalNonNegative(amount, "amount");
        currentValue = FinancialAmounts.optionalNonNegative(currentValue, "currentValue");
        this.type = type;
        this.name = name;
        this.amount = amount;
        this.currentValue = currentValue;
    }

    // Called only when the owning profile removes this child.
    void detachFromProfile() { this.financialProfile = null; }

    public Integer getId() { return id; }
    public FinancialProfile getFinancialProfile() { return financialProfile; }

    public InvestmentType getType() { return type; }

    public String getName() { return name; }

    public BigDecimal getAmount() { return amount; }

    public BigDecimal getCurrentValue() { return currentValue; }
}
