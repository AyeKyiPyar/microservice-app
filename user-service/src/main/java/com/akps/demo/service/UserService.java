package com.akps.demo.service;

import com.akps.demo.dto.request.*;
import com.akps.demo.dto.response.AuthResponse;
import com.akps.demo.dto.response.UserResponse;

public interface UserService {

	UserResponse register(UserRequest request);

	UserResponse login(UserRequest request);
	
	

}
