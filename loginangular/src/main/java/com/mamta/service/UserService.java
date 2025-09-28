package com.mamta.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mamta.entity.UserLogin;
import com.mamta.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repo;
	
	public UserLogin saveUserLogin(UserLogin ul) {
		return repo.save(ul);
	}
	
	public List<UserLogin> getUser(){
		return repo.findAll();
	}

}
