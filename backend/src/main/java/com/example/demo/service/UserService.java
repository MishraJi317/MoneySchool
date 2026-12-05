package com.example.demo.service;


import com.example.demo.dto.user.UserRequest;
import com.example.demo.dto.user.UserResponse;
import com.example.demo.dto.user.ProfessionalProfileRequest;
import com.example.demo.dto.user.FinancialGoalRequest;
import com.example.demo.dto.user.FinancialGoalResponse;
import com.example.demo.dto.user.financial.FinancialProfileRequest;

public interface UserService {
    UserResponse addUser(UserRequest request);
    UserResponse getUser(Integer userId);
    void updateProfessionalProfile(Integer userId, ProfessionalProfileRequest request);
    Integer createFinancialProfile(Integer userId, FinancialProfileRequest request);
    FinancialGoalResponse createGoal(Integer userId, FinancialGoalRequest request);
}
