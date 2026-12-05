package com.example.demo.service;

import com.example.demo.dto.persona.PersonaRequest;
import com.example.demo.dto.persona.PersonaResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import com.example.demo.entity.persona.Persona;
import com.example.demo.repository.PersonaRepository;


@Service
public class PersonaService {

	public final PersonaRepository repo;

    public PersonaService(PersonaRepository repo) {
        this.repo = repo;
    }

    public String savePersona(Persona p)
	{
		try
		{
			repo.save(p);
			return "success";
		}
		catch(Exception ex)
		{
			return ex.getLocalizedMessage();
		}
	}
	
	public Persona getPersona(int id)
	{
		return repo.findById(id).orElse(null);
	}


	public PersonaResponse generatePersona(@Valid PersonaRequest request) {
		return null;
	}
}
