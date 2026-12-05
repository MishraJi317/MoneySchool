package com.example.demo.mapper.user;


import com.example.demo.dto.user.FinancialGoalRequest;
import com.example.demo.dto.user.FinancialGoalResponse;
import com.example.demo.entity.user.FinancialGoal;
import com.example.demo.entity.user.User;
import org.springframework.stereotype.Component;

@Component
public class FinancialGoalMapper {
    public FinancialGoal toEntity(User user, FinancialGoalRequest request) {
        return new FinancialGoal(request.title(),
        request.description(),
        request.targetAmount(),
                request.targetDate(), 
                request.goalType(), 
                user);
    }

    public FinancialGoalResponse toResponse(FinancialGoal goal) {
        return new FinancialGoalResponse(goal.getId(), 
                                         goal.getTitle(), 
                                         goal.getDescription(),
                                         goal.getTargetAmount(), 
                                         goal.getAmountSaved(), 
                                         goal.getTargetDate(),
                                         goal.getGoalType(), 
                                         goal.getGoalStatus(), 
                                         goal.getProgressPercentage());
    }
}
