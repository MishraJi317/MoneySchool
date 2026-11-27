package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Persona;
import com.example.demo.repository.PersonaRepository;


@Service
public class PersonaService {

	@Autowired
	PersonaRepository repo;
	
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
}
