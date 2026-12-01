package com.springai.app.security.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springai.app.security.jwt.dto.LoginRequest;
import com.springai.app.security.jwt.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final JwtService jwtService;
	
	
    private final AuthenticationManager authenticationManager;

	public AuthController(JwtService jwtService,AuthenticationManager authenticationManager) {
		
		this.jwtService = jwtService;
		this.authenticationManager=authenticationManager;
	}
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request)
	{
		/*
		 * if("santosh".equals(request.getUsername()) &&
		 * "admin123".equals(request.getPassword())) { return
		 * jwtService.generateToken(request.getUsername()); }
		 */
		System.out.println(request.getUsername() + request.getPassword());
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
	
		return jwtService.generateToken(request.getUsername());
		
	}
	
}
