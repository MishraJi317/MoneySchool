package com.example.demo.service;

import java.util.Optional;

import com.example.demo.dto.user.UserRequest;
import com.example.demo.dto.user.UserResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.user.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository repo;
	
	public Optional<User> findUser(int id)
	{
		try
		{
			return repo.findById(id);
		}
		catch(Exception ex)
		{
			return null;
		}
	}


	public UserResponse addUser(@Valid UserRequest request) {
		return null;
	}
}
