package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.LiabilityType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "liabilities")
public class Liability extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_profile_id", nullable = false)
    private FinancialProfile financialProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LiabilityType type;

    @Column(length = 255)
    private String description;

    @Column(precision = 19, scale = 2)
    private BigDecimal outstandingAmount;

    @Version
    private Long version;

    protected Liability() {}

    // Only FinancialProfile creates children, keeping the association consistent.
    Liability(FinancialProfile financialProfile, LiabilityType type, String description, BigDecimal outstandingAmount) {
        this.financialProfile = Objects.requireNonNull(financialProfile, "Financial profile is required");
        updateDetails(type, description, outstandingAmount);
    }

    public void updateDetails(LiabilityType type, String description, BigDecimal outstandingAmount) {
        if (type == null) throw new IllegalArgumentException("Type is required");
        outstandingAmount = FinancialAmounts.optionalNonNegative(outstandingAmount, "outstandingAmount");
        this.type = type;
        this.description = description;
        this.outstandingAmount = outstandingAmount;
    }

    // Called only when the owning profile removes this child.
    void detachFromProfile() { this.financialProfile = null; }

    public Integer getId() { return id; }
    public FinancialProfile getFinancialProfile() { return financialProfile; }

    public LiabilityType getType() { return type; }

    public String getDescription() { return description; }

    public BigDecimal getOutstandingAmount() { return outstandingAmount; }
}
