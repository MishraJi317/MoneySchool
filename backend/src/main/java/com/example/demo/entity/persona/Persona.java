package com.example.demo.entity.persona;


import com.example.demo.entity.base.BaseEntity;
import com.example.demo.entity.user.User;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "user_personas")
public class Persona extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String persona;

    @Version
    private Long version;

    protected Persona() {}

    public Persona(User user, String persona) {
        this.user = Objects.requireNonNull(user, "User is required");
        replacePersona(persona);
    }

    public void replacePersona(String persona) {
        if (persona == null || persona.isBlank()) {
            throw new IllegalArgumentException("Persona is required");
        }
        this.persona = persona;
    }

    public Integer getId() { return id; }
    public User getUser() { return user; }
    public String getPersona() { return persona; }
}
