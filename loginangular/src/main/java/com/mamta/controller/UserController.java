package com.mamta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mamta.entity.UserLogin;
import com.mamta.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
	@Autowired UserService service;
	
	@PostMapping("/login")
	public UserLogin addUser(@RequestBody UserLogin ul) {
		return service.saveUserLogin(ul);
	}
	@GetMapping
	public List<UserLogin> getUser(){
		return service.getUser();
	}

}
