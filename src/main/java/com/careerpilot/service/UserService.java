package com.careerpilot.service;
import org.springframework.security.core.context.SecurityContextHolder;

import com.careerpilot.exception.EmailAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.careerpilot.dto.LoginRequest;
import com.careerpilot.dto.LoginResponse;

import com.careerpilot.entity.User;
import com.careerpilot.repository.UserRepository;

import com.careerpilot.security.JwtService;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtService jwtService;

	// Register User
	public User registerUser(User user) {

		// Check duplicate email
		if (userRepository.findByEmail(user.getEmail()).isPresent()) {
		    throw new EmailAlreadyExistsException("Email is already registered");
		}

		// Encrypt password using BCrypt
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		// Set default role
		user.setRole("USER");

		// Save user into database
		return userRepository.save(user);
	}

	public LoginResponse loginUser(LoginRequest request) {

		// Find user by email
		User user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new RuntimeException("Email not found!"));

		// Check password
		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid password!");
		}

		// Generate JWT token
		String token = jwtService.generateToken(user.getEmail());

		// Return response
		return new LoginResponse("Login successful", token, user.getEmail());
	
	}
	// Get Logged-in User Profile
	public User getUserProfile() {

	    String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();

	    return userRepository.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	}

}