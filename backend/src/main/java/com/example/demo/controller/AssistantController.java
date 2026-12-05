package com.example.demo.controller;


import com.example.demo.dto.assistant.*;
import com.example.demo.service.AssistantService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assistant")
public class AssistantController {
    private final AssistantService service;
    public AssistantController(AssistantService service) { this.service = service; }
    @PostMapping("/chat")
    public ResponseEntity<AssistantResponse> chat(@Valid @RequestBody AssistantRequest request) {
        return ResponseEntity.ok(service.chat(request));
    }
}
