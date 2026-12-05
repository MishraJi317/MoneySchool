package com.example.demo.service;

import com.example.demo.entity.user.User;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

@Service
public class HealthService {

    private final WebClient webClient = WebClient.create();
    private final ObjectMapper mapper;

    public HealthService(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public String health(){
        return webClient.get()
                .uri("https://moneyschoolagents.onrender.com/")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String generatePersona(User user){
        ObjectNode profile = mapper.valueToTree(user);
        return profile.toString();
    }

    public String getAgentStatus() {
        return "";
    }
}
