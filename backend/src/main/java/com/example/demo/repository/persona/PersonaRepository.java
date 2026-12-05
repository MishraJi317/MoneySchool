package com.example.demo.repository.persona;


import com.example.demo.entity.persona.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    Optional<Persona> findByUser_Id(Integer userId);
}
