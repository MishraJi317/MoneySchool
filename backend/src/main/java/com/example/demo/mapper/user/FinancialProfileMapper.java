package com.example.demo.mapper.user;


import com.example.demo.dto.user.financial.FinancialProfileRequest;
import com.example.demo.entity.financial.FinancialProfile;
import com.example.demo.entity.user.User;
import org.springframework.stereotype.Component;

@Component
public class FinancialProfileMapper {
    public FinancialProfile toEntity(User user, FinancialProfileRequest request) {
        FinancialProfile profile = new FinancialProfile(user, request.monthlyIncome(),
                request.monthlyExpenses(), request.currentSavings(), request.emergencyFunds(),
                request.incomeType(), request.investmentExperience());
        if (request.investments() != null)
            request.investments().forEach(i -> profile.addInvestment(i.type(), i.name(), i.amount(), i.currentValue()));
        if (request.loans() != null)
            request.loans().forEach(l -> profile.addLoan(l.type(), l.principalAmount(), l.outstandingAmount(), l.annualInterest(), l.monthlyEmi(), l.remainingTenureMonths()));
        if (request.insurancePolicies() != null)
            request.insurancePolicies().forEach(i -> profile.addInsurancePolicy(i.type(), i.coverageAmount(), i.annualPremium()));
        if (request.assets() != null)
            request.assets().forEach(a -> profile.addAsset(a.type(), a.name(), a.currentValue()));
        if (request.liabilities() != null)
            request.liabilities().forEach(l -> profile.addLiability(l.type(), l.description(), l.outstandingAmount()));
        return profile;
    }
}
