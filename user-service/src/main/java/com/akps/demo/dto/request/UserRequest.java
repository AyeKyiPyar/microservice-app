package com.akps.demo.dto.request;

import com.akps.demo.model.Role;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
	
	private String name;
    private String email;
    private String password;
    private String phone;
    
    private Role role;
}