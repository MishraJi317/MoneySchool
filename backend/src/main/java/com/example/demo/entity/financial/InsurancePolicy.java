package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.InsuranceType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "insurance_policies")
public class InsurancePolicy extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_profile_id", nullable = false)
    private FinancialProfile financialProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InsuranceType type;

    @Column(precision = 19, scale = 2)
    private BigDecimal coverageAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal annualPremium;

    @Version
    private Long version;

    protected InsurancePolicy() {}

    // Only FinancialProfile creates children, keeping the association consistent.
    InsurancePolicy(FinancialProfile financialProfile, InsuranceType type, BigDecimal coverageAmount, BigDecimal annualPremium) {
        this.financialProfile = Objects.requireNonNull(financialProfile, "Financial profile is required");
        updateDetails(type, coverageAmount, annualPremium);
    }

    public void updateDetails(InsuranceType type, BigDecimal coverageAmount, BigDecimal annualPremium) {
        if (type == null) throw new IllegalArgumentException("Type is required");
        coverageAmount = FinancialAmounts.optionalNonNegative(coverageAmount, "coverageAmount");
        annualPremium = FinancialAmounts.optionalNonNegative(annualPremium, "annualPremium");
        this.type = type;
        this.coverageAmount = coverageAmount;
        this.annualPremium = annualPremium;
    }

    // Called only when the owning profile removes this child.
    void detachFromProfile() { this.financialProfile = null; }

    public Integer getId() { return id; }
    public FinancialProfile getFinancialProfile() { return financialProfile; }

    public InsuranceType getType() { return type; }

    public BigDecimal getCoverageAmount() { return coverageAmount; }

    public BigDecimal getAnnualPremium() { return annualPremium; }
}
