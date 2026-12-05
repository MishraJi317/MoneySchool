package com.example.demo.service;


import com.example.demo.dto.assistant.*;
public interface AssistantService {
    AssistantResponse chat(AssistantRequest request);
}
