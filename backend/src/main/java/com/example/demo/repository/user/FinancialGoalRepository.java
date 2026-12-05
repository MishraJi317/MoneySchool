package com.example.demo.repository.user;


import com.example.demo.entity.user.FinancialGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FinancialGoalRepository extends JpaRepository<FinancialGoal, Integer> {
    List<FinancialGoal> findAllByUser_Id(Integer userId);
    Optional<FinancialGoal> findByIdAndUser_Id(Integer id, Integer userId);
}
