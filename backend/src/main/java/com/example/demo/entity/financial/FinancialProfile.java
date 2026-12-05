package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.entity.user.User;
import com.example.demo.enums.*;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "financial_profiles")
public class FinancialProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal monthlyIncome;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal monthlyExpenses;

    @Column(precision = 19, scale = 2)
    private BigDecimal currentSavings;

    // Included in currentSavings, not an additional asset.
    @Column(precision = 19, scale = 2)
    private BigDecimal emergencyFunds;

    @Enumerated(EnumType.STRING)
    private IncomeType incomeType;

    @Enumerated(EnumType.STRING)
    private InvestmentExperience investmentExperience;

    @OneToMany(mappedBy = "financialProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Investment> investments = new ArrayList<>();

    @OneToMany(mappedBy = "financialProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Loan> loans = new ArrayList<>();

    @OneToMany(mappedBy = "financialProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InsurancePolicy> insurancePolicies = new ArrayList<>();

    @OneToMany(mappedBy = "financialProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Asset> assets = new ArrayList<>();

    @OneToMany(mappedBy = "financialProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Liability> liabilities = new ArrayList<>();

    @Version
    private Long version;

    protected FinancialProfile() {}

    public FinancialProfile(User user, BigDecimal monthlyIncome, BigDecimal monthlyExpenses,
                            BigDecimal currentSavings, BigDecimal emergencyFunds,
                            IncomeType incomeType, InvestmentExperience investmentExperience) {
        this.user = Objects.requireNonNull(user, "User is required");
        updateSummary(monthlyIncome, monthlyExpenses, currentSavings, emergencyFunds,
                      incomeType, investmentExperience);
    }

    public void updateSummary(BigDecimal monthlyIncome, BigDecimal monthlyExpenses,
                              BigDecimal currentSavings, BigDecimal emergencyFunds,
                              IncomeType incomeType, InvestmentExperience investmentExperience) {
        monthlyIncome = FinancialAmounts.requiredNonNegative(monthlyIncome, "Monthly income");
        monthlyExpenses = FinancialAmounts.requiredNonNegative(monthlyExpenses, "Monthly expenses");
        currentSavings = FinancialAmounts.optionalNonNegative(currentSavings, "Current savings");
        emergencyFunds = FinancialAmounts.optionalNonNegative(emergencyFunds, "Emergency funds");

        if (currentSavings != null && emergencyFunds != null
                && emergencyFunds.compareTo(currentSavings) > 0) {
            throw new IllegalArgumentException("Emergency funds cannot exceed current savings");
        }

        this.monthlyIncome = monthlyIncome;
        this.monthlyExpenses = monthlyExpenses;
        this.currentSavings = currentSavings;
        this.emergencyFunds = emergencyFunds;
        this.incomeType = incomeType;
        this.investmentExperience = investmentExperience;
    }

    public Integer getId() { return id; }
    public User getUser() { return user; }
    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    public BigDecimal getMonthlyExpenses() { return monthlyExpenses; }
    public BigDecimal getCurrentSavings() { return currentSavings; }
    public BigDecimal getEmergencyFunds() { return emergencyFunds; }
    public IncomeType getIncomeType() { return incomeType; }
    public InvestmentExperience getInvestmentExperience() { return investmentExperience; }

    public BigDecimal getMonthlySurplus() {
        return monthlyIncome.subtract(monthlyExpenses);
    }

    public Investment addInvestment(InvestmentType type, String name, BigDecimal amount, BigDecimal currentValue) {
        Investment item = new Investment(this, type, name, amount, currentValue);
        investments.add(item);
        return item;
    }

    public void removeInvestment(Investment item) {
        if (!investments.remove(item)) {
            throw new IllegalArgumentException("Item does not belong to this financial profile");
        }
        item.detachFromProfile();
        // orphanRemoval deletes the child at flush.
    }

    public List<Investment> getInvestments() { return List.copyOf(investments); }
    public Loan addLoan(LoanType type, BigDecimal principalAmount, BigDecimal outstandingAmount, BigDecimal annualInterest, BigDecimal monthlyEmi, Integer remainingTenureMonths) {
        Loan item = new Loan(this, type, principalAmount, outstandingAmount, annualInterest, monthlyEmi, remainingTenureMonths);
        loans.add(item);
        return item;
    }

    public void removeLoan(Loan item) {
        if (!loans.remove(item)) {
            throw new IllegalArgumentException("Item does not belong to this financial profile");
        }
        item.detachFromProfile();
        // orphanRemoval deletes the child at flush.
    }

    public List<Loan> getLoans() { return List.copyOf(loans); }
    public InsurancePolicy addInsurancePolicy(InsuranceType type, BigDecimal coverageAmount, BigDecimal annualPremium) {
        InsurancePolicy item = new InsurancePolicy(this, type, coverageAmount, annualPremium);
        insurancePolicies.add(item);
        return item;
    }

    public void removeInsurancePolicy(InsurancePolicy item) {
        if (!insurancePolicies.remove(item)) {
            throw new IllegalArgumentException("Item does not belong to this financial profile");
        }
        item.detachFromProfile();
        // orphanRemoval deletes the child at flush.
    }

    public List<InsurancePolicy> getInsurancePolicies() { return List.copyOf(insurancePolicies); }
    public Asset addAsset(AssetType type, String name, BigDecimal currentValue) {
        Asset item = new Asset(this, type, name, currentValue);
        assets.add(item);
        return item;
    }

    public void removeAsset(Asset item) {
        if (!assets.remove(item)) {
            throw new IllegalArgumentException("Item does not belong to this financial profile");
        }
        item.detachFromProfile();
        // orphanRemoval deletes the child at flush.
    }

    public List<Asset> getAssets() { return List.copyOf(assets); }
    public Liability addLiability(LiabilityType type, String description, BigDecimal outstandingAmount) {
        Liability item = new Liability(this, type, description, outstandingAmount);
        liabilities.add(item);
        return item;
    }

    public void removeLiability(Liability item) {
        if (!liabilities.remove(item)) {
            throw new IllegalArgumentException("Item does not belong to this financial profile");
        }
        item.detachFromProfile();
        // orphanRemoval deletes the child at flush.
    }

    public List<Liability> getLiabilities() { return List.copyOf(liabilities); }
}
