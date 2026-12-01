package com.example.demo.entity.user;

import com.example.demo.entity.base.BaseEntity;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = " professional_profiles")
public class ProfessionalProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private User user;

    @Column(length = 100)
    private String occupation;

    @Column(length = 100)
    private String industry;

    @Column(length = 100)
    private String education;

    @Column(nullable = false,updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    public ProfessionalProfile(Integer id,
                               User user,
                               String occupation,
                               String industry,
                               String education,
                               Instant createdAt,
                               Instant updatedAt) {
        this.id = id;
        this.user = user;
        this.occupation = occupation;
        this.industry = industry;
        this.education = education;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void updateProfile(String occupation,
                              String industry,
                              String education){
        this.occupation = occupation;
        this.industry = industry;
        this.education = education;
    }

    public ProfessionalProfile() {
    }

    public ProfessionalProfile(User user,
                               String occupation,
                               String industry,
                               String education) {
        this.user = Objects.requireNonNull(user, "User is required");
        this.occupation = occupation;
        this.industry = industry;
        this.education = education;
    }

    public Integer getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getIndustry() {
        return industry;
    }

    public String getEducation() {
        return education;
    }

}
