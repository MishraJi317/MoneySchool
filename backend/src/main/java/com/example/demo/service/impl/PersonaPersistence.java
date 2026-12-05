package com.example.demo.service.impl;


import com.example.demo.common.exception.ResourceNotFoundException;
import com.example.demo.dto.persona.PersonaResponse;
import com.example.demo.entity.persona.Persona;
import com.example.demo.entity.user.User;
import com.example.demo.integration.ai.mapper.AiProfileMapper;
import com.example.demo.mapper.persona.PersonaMapper;
import com.example.demo.repository.user.*;
import com.example.demo.repository.financial.FinancialProfileRepository;
import com.example.demo.repository.persona.PersonaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;

@Component
public class PersonaPersistence {
    private final UserRepository users;
    private final ProfessionalProfileRepository jobs;
    private final FinancialProfileRepository finances;
    private final FinancialGoalRepository goals;
    private final PersonaRepository personas;
    private final PersonaMapper mapper;
    private final AiProfileMapper aiMapper;
    public PersonaPersistence(UserRepository users, ProfessionalProfileRepository jobs,
            FinancialProfileRepository finances, FinancialGoalRepository goals,
            PersonaRepository personas, PersonaMapper mapper, AiProfileMapper aiMapper) {
        this.users = users; this.jobs = jobs; this.finances = finances; this.goals = goals;
        this.personas = personas; this.mapper = mapper; this.aiMapper = aiMapper;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> loadProfile(Integer userId) {
        User user = users.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return aiMapper.toProfile(user, jobs.findByUser_Id(userId).orElse(null),
                finances.findByUser_Id(userId).orElseThrow(() -> new ResourceNotFoundException("Financial profile not found")),
                goals.findAllByUser_Id(userId));
    }

    @Transactional
    public PersonaResponse savePersona(Integer userId, String text) {
        User user = users.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Persona persona = personas.findByUser_Id(userId).orElseGet(() -> new Persona(user, text));
        persona.replacePersona(text);
        return mapper.toResponse(personas.save(persona));
    }
}
