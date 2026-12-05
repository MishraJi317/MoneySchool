package com.example.demo.service.impl;


import com.example.demo.dto.persona.*;
import com.example.demo.integration.ai.client.AiAgentClient;
import com.example.demo.service.PersonaService;
import org.springframework.stereotype.Service;

@Service
public class PersonaServiceImpl implements PersonaService {
    private final PersonaPersistence persistence;
    private final AiAgentClient client;
    public PersonaServiceImpl(PersonaPersistence persistence, AiAgentClient client) {
        this.persistence = persistence;
        this.client = client;
    }

    @Override
    public PersonaResponse generatePersona(PersonaRequest request) {
        // TODO: require authenticated ownership and explicit consent to send financial data.
        var profile = persistence.loadProfile(request.userId());
        String text = client.generatePersona(profile);
        return persistence.savePersona(request.userId(), text);
    }
}
