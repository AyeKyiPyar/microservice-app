package com.akps.demo.mapper;

import com.akps.demo.dto.request.*;

import com.akps.demo.dto.response.UserResponse;
import com.akps.demo.model.User;

public class UserMapper {

	// Entity → Response (Builder pattern)
    public static UserResponse toResponse(User user) {

        if (user == null) {
            return null;
        }

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }
    
    public static User toEntity(UserRequest request)
    {
    	return User.builder()
    			.name(request.getName())
    			.email(request.getEmail())
    			.password(request.getPassword())
    			.phone(request.getPhone())
    			.role(request.getRole())
    			.build();
    }
	
	
}
