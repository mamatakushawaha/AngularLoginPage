package com.mamta.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mamta.dto.JwtResponse;
import com.mamta.dto.ProfileResponse;
import com.mamta.entity.User;
import com.mamta.service.UserService;

@RestController


public class UserController {
	@Autowired
	UserService service;

	@PostMapping("/register")
	public User register(@RequestBody User user) {

		return service.register(user);
	}

	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@RequestBody User user) {
		
		JwtResponse response=service.verify(user);
		return ResponseEntity.ok(response) ;
	}

	
	//get logged-in user profile
	
	@GetMapping("/profile")
	public ResponseEntity<ProfileResponse> getProfile(Authentication auth){
		
		ProfileResponse profile=service.getProfile(auth.getName());
		return ResponseEntity.ok(profile);
	}
	
	
	@GetMapping("/getAll")
	public List<User> getUser(){
		return service.getUser();
	}
	
	
}
