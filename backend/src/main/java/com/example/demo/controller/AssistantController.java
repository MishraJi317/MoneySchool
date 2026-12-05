package com.example.demo.controller;

import com.example.demo.dto.assistant.AssistantResponse;
import com.example.demo.service.AssistantService;
import com.example.demo.dto.assistant.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/assitant")
public class AssistantController {

    private final AssistantService assistantService;


    public AssistantController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }


    @PostMapping("/chat")
    public ResponseEntity<AssistantResponse> chat(
            @Valid @RequestBody AssistantRequest request){
        AssistantResponse response = assistantService.
                chat(request);

        return ResponseEntity.ok(response);
    }

}
