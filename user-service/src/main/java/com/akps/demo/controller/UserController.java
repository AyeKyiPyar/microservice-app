package com.akps.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akps.demo.dto.request.*;
import com.akps.demo.dto.response.UserResponse;
import com.akps.demo.dto.request.*;
import com.akps.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserService userService;

	@PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRequest request) {

        UserResponse result = userService.register(request);

        if (result.equals("Email already exists")) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(result);
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserRequest request) {

        try {
            UserResponse result = userService.login(request);

            return ResponseEntity
                    .ok(result);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage());
        }
    }
	

}
