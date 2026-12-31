package com.kisangear.userservice.dto;

import com.kisangear.userservice.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {
	 private String token;
	    private Long userId;
	    private String name;
	    private String email;
	    private Role role;
}
