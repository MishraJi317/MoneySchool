package com.example.demo.repository.user;


import com.example.demo.entity.user.ProfessionalProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProfessionalProfileRepository extends JpaRepository<ProfessionalProfile, Integer> {
    Optional<ProfessionalProfile> findByUser_Id(Integer userId);
}
