package com.example.demo.controller;


import com.example.demo.dto.user.*;
import com.example.demo.dto.user.financial.FinancialProfileRequest;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addUser(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getUser(id));
    }

    @PutMapping("/{id}/profession")
    public ResponseEntity<Void> updateProfession(@PathVariable Integer id,
            @Valid @RequestBody ProfessionalProfileRequest request) {
        service.updateProfessionalProfile(id, request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/finances")
    public ResponseEntity<Integer> createFinancialProfile(@PathVariable Integer id,
            @Valid @RequestBody FinancialProfileRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createFinancialProfile(id, request));
    }

    @PostMapping("/{id}/goals")
    public ResponseEntity<FinancialGoalResponse> createGoal(@PathVariable Integer id,
            @Valid @RequestBody FinancialGoalRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createGoal(id, request));
    }
}
