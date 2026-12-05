package com.example.demo.mapper.persona;


import com.example.demo.dto.persona.PersonaResponse;
import com.example.demo.entity.persona.Persona;
import org.springframework.stereotype.Component;

@Component
public class PersonaMapper {
    public PersonaResponse toResponse(Persona persona) {
        return new PersonaResponse(persona.getId(), 
                                   persona.getUser().getId(), 
                                   persona.getPersona());
    }
}
