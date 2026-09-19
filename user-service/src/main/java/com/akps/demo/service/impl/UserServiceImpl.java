package com.akps.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.akps.demo.repository.*;

import com.akps.demo.service.*;

import com.akps.demo.dto.request.*;
import com.akps.demo.dto.response.*;
import com.akps.demo.mapper.UserMapper;
import com.akps.demo.model.Role;
import com.akps.demo.model.User;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
    private  RoleRepository roleRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
    public UserResponse register(UserRequest request) {

        // Check email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // Convert request → entity
        User user = UserMapper.toEntity(request);

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Default role
      //  user.setRole(Role.USER);

        // Save
        User savedUser = userRepository.save(user);

        // Return response
        return UserMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse login(UserRequest request) {

        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email")
                );

        // Verify password
        boolean isMatch = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!isMatch) {
            throw new RuntimeException("Invalid password");
        }

        // Return logged-in user
        return UserMapper.toResponse(user);
    }
	
	
	 
}
