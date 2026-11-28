package com.example.demo.controller;


import com.example.demo.dto.persona.PersonaRequest;
import com.example.demo.dto.persona.PersonaResponse;
import com.moneyschool.backend.dto.persona.PersonaRequest;
import com.moneyschool.backend.dto.persona.PersonaResponse;
import com.moneyschool.backend.service.PersonaService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/Personas")
public class PersonaController {

    public final PersonaController personaController;

    public PersonaController(PersonaController personaController) {
        this.personaController = personaController;
    }

    @PostMapping("/persona")
    public ResponseEntity<String> generatePersona( @Valid @RequestBody PersonaRequest request){
        PersonaResponse response = personaService.generatePersona(request);
        return ResponseEntity.ok(status);
    }

}
