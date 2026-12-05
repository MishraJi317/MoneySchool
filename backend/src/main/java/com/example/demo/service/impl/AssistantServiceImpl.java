package com.example.demo.service.impl;


import com.example.demo.common.exception.ResourceNotFoundException;
import com.example.demo.dto.assistant.*;
import com.example.demo.integration.ai.client.AiAgentClient;
import com.example.demo.repository.persona.PersonaRepository;
import com.example.demo.service.AssistantService;
import org.springframework.stereotype.Service;

@Service
public class AssistantServiceImpl implements AssistantService {
    private final PersonaRepository personas;
    private final AiAgentClient client;
    public AssistantServiceImpl(PersonaRepository personas, AiAgentClient client) {
        this.personas = personas;
        this.client = client;
    }

    @Override
    public AssistantResponse chat(AssistantRequest request) {
        String persona = personas.findByUser_Id(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Persona not found"))
                .getPersona();
        return new AssistantResponse(client.chat(request.query(), persona));
    }
}
