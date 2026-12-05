package com.example.demo.integration.ai.mapper;


import com.example.demo.entity.financial.FinancialProfile;
import com.example.demo.entity.user.User;
import com.example.demo.entity.user.ProfessionalProfile;
import com.example.demo.entity.user.FinancialGoal;
import org.springframework.stereotype.Component;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class AiProfileMapper {
    // Legacy keys observed in the original controller's UserInfo JSON.
    // TODO verify the new structured financial lists with the AI backend owner.
    public Map<String, Object> toProfile(User user, ProfessionalProfile job,
                                         FinancialProfile finance, List<FinancialGoal> goals) {
        Map<String, Object> profile = new LinkedHashMap<>();
        profile.put("name", user.getName());
        profile.put("age", user.getAge());
        profile.put("gender", user.getGender());
        profile.put("marital_status", user.getMartialStatus());
        profile.put("city", user.getCity());
        profile.put("preferred_languages", user.getPreferredLanguages());
        profile.put("occupation", job == null ? null : job.getOccupation());
        profile.put("industry", job == null ? null : job.getIndustry());
        profile.put("education", job == null ? null : job.getEducation());
        profile.put("monthly_income", finance.getMonthlyIncome());
        profile.put("monthly_expenses", finance.getMonthlyExpenses());
        profile.put("current_savings", finance.getCurrentSavings());
        profile.put("emergency_fund", finance.getEmergencyFunds() == null ? null : finance.getEmergencyFunds().toPlainString());
        profile.put("investments", finance.getInvestments().stream().map(i -> i.getType() + ": " + i.getCurrentValue()).toList().toString());
        profile.put("loans", finance.getLoans().stream().map(l -> l.getType() + ": outstanding " + l.getOutstandingAmount()).toList().toString());
        profile.put("insurance", !finance.getInsurancePolicies().isEmpty());
        profile.put("assets", finance.getAssets().stream().map(a -> a.getType() + ": " + a.getCurrentValue()).toList().toString());
        profile.put("liabilities", finance.getLiabilities().stream().map(l -> l.getType() + ": " + l.getOutstandingAmount()).toList().toString());
        profile.put("short_term_goals", goals.stream().filter(g -> g.getGoalType().name().equals("SHORT_TERM")).map(FinancialGoal::getTitle).toList().toString());
        profile.put("long_term_goals", goals.stream().filter(g -> !g.getGoalType().name().equals("SHORT_TERM")).map(FinancialGoal::getTitle).toList().toString());
        profile.put("investment_experience", finance.getInvestmentExperience() == null ? null : finance.getInvestmentExperience().name());
        return profile;
    }
}
