package com.mamta.service;

import java.util.Base64.Encoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.mamta.service.JWTService;
import com.mamta.dto.JwtResponse;
import com.mamta.dto.ProfileResponse;
import com.mamta.entity.User;
import com.mamta.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
	
	public List<User> getUser(){
		return repo.findAll();
	}
	
	//user profile
	public ProfileResponse getProfile(String username) {
		User user=repo.findByUsername(username);
		return new ProfileResponse(user.getUsername(),user.getEmail());
	}

	public User register(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		
		// TODO Auto-generated method stub
		return repo.save(user);
	}

	public JwtResponse verify(User user) {
	    Authentication authentication = authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	    );

	    if (authentication.isAuthenticated()) {
	    	
	    	String token= jwtService.generateToken(user.getUsername());	
	    	 String username = user.getUsername();
	        return new JwtResponse(token,"User login successfully",username);
	    } else {
	        throw new RuntimeException("Invalid username or password");
	    }
	}

}
