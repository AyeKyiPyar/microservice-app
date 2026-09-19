package com.akps.demo.dto.response;

import com.akps.demo.model.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

	private Long id;

    private String name;
    
  
    private String email;
    private String password;
    
    private String phone;

   
    private Role role;
}