package com.example.demo.service.impl;


import com.example.demo.common.exception.*;
import com.example.demo.dto.user.*;
import com.example.demo.dto.user.financial.FinancialProfileRequest;
import com.example.demo.entity.user.*;
import com.example.demo.mapper.user.*;
import com.example.demo.repository.user.*;
import com.example.demo.repository.financial.FinancialProfileRepository;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository users;
    private final ProfessionalProfileRepository professionalProfiles;
    private final FinancialProfileRepository financialProfiles;
    private final FinancialGoalRepository goals;
    private final UserMapper userMapper;
    private final FinancialProfileMapper profileMapper;
    private final FinancialGoalMapper goalMapper;

    public UserServiceImpl(UserRepository users, ProfessionalProfileRepository professionalProfiles,
                           FinancialProfileRepository financialProfiles, FinancialGoalRepository goals,
                           UserMapper userMapper, FinancialProfileMapper profileMapper,
                           FinancialGoalMapper goalMapper) {
        this.users = users;
        this.professionalProfiles = professionalProfiles;
        this.financialProfiles = financialProfiles;
        this.goals = goals;
        this.userMapper = userMapper;
        this.profileMapper = profileMapper;
        this.goalMapper = goalMapper;
    }

    @Override
    @Transactional
    public UserResponse addUser(UserRequest request) {
        return userMapper.toResponse(users.save(userMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUser(Integer userId) {
        return userMapper.toResponse(requireUser(userId));
    }

    @Override
    @Transactional
    public void updateProfessionalProfile(Integer userId, ProfessionalProfileRequest request) {
        User user = requireUser(userId);
        ProfessionalProfile profile = professionalProfiles.findByUser_Id(userId)
                .orElseGet(() -> new ProfessionalProfile(user, request.occupation(),
                        request.industry(), request.education()));
        profile.updateProfile(request.occupation(), request.industry(), request.education());
        professionalProfiles.save(profile);
    }

    @Override
    @Transactional
    public Integer createFinancialProfile(Integer userId, FinancialProfileRequest request) {
        User user = requireUser(userId);
        if (financialProfiles.findByUser_Id(userId).isPresent()) {
            throw new ConflictException("Financial profile already exists");
        }
        return financialProfiles.save(profileMapper.toEntity(user, request)).getId();
    }

    @Override
    @Transactional
    public FinancialGoalResponse createGoal(Integer userId, FinancialGoalRequest request) {
        return goalMapper.toResponse(goals.save(goalMapper.toEntity(requireUser(userId), request)));
    }

    private User requireUser(Integer userId) {
        return users.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
