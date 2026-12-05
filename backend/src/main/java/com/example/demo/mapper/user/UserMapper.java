package com.example.demo.mapper.user;


import com.example.demo.dto.user.UserRequest;
import com.example.demo.dto.user.UserResponse;
import com.example.demo.entity.user.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequest request) {
        return new User(request.name(), 
                        request.age(), 
                        request.gender(),
                        request.martialStatus(), 
                        request.city(), 
                        request.preferredLanguage());
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), 
                                user.getName(), 
                                user.getAge(),
                                user.getGender(), 
                                user.getMartialStatus(), 
                                user.getCity(), 
                                user.getPreferredLanguages());

    }
}
