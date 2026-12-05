package com.example.demo.repository.financial;


import com.example.demo.entity.financial.FinancialProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FinancialProfileRepository extends JpaRepository<FinancialProfile, Integer> {
    Optional<FinancialProfile> findByUser_Id(Integer userId);
}
