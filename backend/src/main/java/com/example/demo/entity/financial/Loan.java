package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.LoanType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "loans")
public class Loan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_profile_id", nullable = false)
    private FinancialProfile financialProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType type;

    @Column(precision = 19, scale = 2)
    private BigDecimal principalAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal outstandingAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal annualInterest;

    @Column(precision = 19, scale = 2)
    private BigDecimal monthlyEmi;

    @Column
    private Integer remainingTenureMonths;

    @Version
    private Long version;

    protected Loan() {}

    Loan(FinancialProfile financialProfile, 
        LoanType type, BigDecimal principalAmount, 
        BigDecimal outstandingAmount, 
        BigDecimal annualInterest, 
        BigDecimal monthlyEmi,
        Integer remainingTenureMonths) {
        this.financialProfile = Objects.requireNonNull(financialProfile, "Financial profile is required");
        updateDetails(type, 
            principalAmount, 
            outstandingAmount, 
            annualInterest, 
            monthlyEmi, 
            remainingTenureMonths);
    }

    public void updateDetails(LoanType type, BigDecimal principalAmount, BigDecimal outstandingAmount, BigDecimal annualInterest, BigDecimal monthlyEmi, Integer remainingTenureMonths) {
        if (type == null) throw new IllegalArgumentException("Type is required");
        principalAmount = FinancialAmounts.optionalNonNegative(principalAmount, "principalAmount");
        outstandingAmount = FinancialAmounts.optionalNonNegative(outstandingAmount, "outstandingAmount");
        annualInterest = FinancialAmounts.optionalNonNegative(annualInterest, "annualInterest");
        monthlyEmi = FinancialAmounts.optionalNonNegative(monthlyEmi, "monthlyEmi");
        remainingTenureMonths = FinancialAmounts.optionalNonNegativeInteger(remainingTenureMonths, "remainingTenureMonths");
        this.type = type;
        this.principalAmount = principalAmount;
        this.outstandingAmount = outstandingAmount;
        this.annualInterest = annualInterest;
        this.monthlyEmi = monthlyEmi;
        this.remainingTenureMonths = remainingTenureMonths;
    }

    // Called only when the owning profile removes this child.
    void detachFromProfile() { this.financialProfile = null; }

    public Integer getId() { return id; }
    public FinancialProfile getFinancialProfile() { return financialProfile; }

    public LoanType getType() { return type; }

    public BigDecimal getPrincipalAmount() { return principalAmount; }

    public BigDecimal getOutstandingAmount() { return outstandingAmount; }

    public BigDecimal getAnnualInterest() { return annualInterest; }

    public BigDecimal getMonthlyEmi() { return monthlyEmi; }

    public Integer getRemainingTenureMonths() { return remainingTenureMonths; }
}
