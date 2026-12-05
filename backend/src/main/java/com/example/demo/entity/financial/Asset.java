package com.example.demo.entity.financial;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.enums.AssetType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "assets")
public class Asset extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_profile_id", nullable = false)
    private FinancialProfile financialProfile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssetType type;

    @Column(length = 255)
    private String name;

    @Column(precision = 19, scale = 2)
    private BigDecimal currentValue;

    @Version
    private Long version;

    protected Asset() {}

    // Only FinancialProfile creates children, keeping the association consistent.
    Asset(FinancialProfile financialProfile, AssetType type, String name, BigDecimal currentValue) {
        this.financialProfile = Objects.requireNonNull(financialProfile, "Financial profile is required");
        updateDetails(type, name, currentValue);
    }

    public void updateDetails(AssetType type, String name, BigDecimal currentValue) {
        if (type == null) throw new IllegalArgumentException("Type is required");
        currentValue = FinancialAmounts.optionalNonNegative(currentValue, "currentValue");
        this.type = type;
        this.name = name;
        this.currentValue = currentValue;
    }

    // Called only when the owning profile removes this child.
    void detachFromProfile() { this.financialProfile = null; }

    public Integer getId() { return id; }
    public FinancialProfile getFinancialProfile() { return financialProfile; }

    public AssetType getType() { return type; }

    public String getName() { return name; }

    public BigDecimal getCurrentValue() { return currentValue; }
}
