package com.example.demo.controller;


import com.example.demo.dto.persona.*;
import com.example.demo.service.PersonaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/personas")
public class PersonaController {
    private final PersonaService service;
    public PersonaController(PersonaService service) { this.service = service; }
    @PostMapping
    public ResponseEntity<PersonaResponse> generatePersona(@Valid @RequestBody PersonaRequest request) {
        return ResponseEntity.ok(service.generatePersona(request));
    }
}
