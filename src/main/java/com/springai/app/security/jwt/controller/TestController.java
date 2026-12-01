package com.springai.app.security.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springai.app.security.jwt.service.JwtService;

import io.jsonwebtoken.Claims;

@RestController
@RequestMapping("/test")
public class TestController {

	@Autowired
	private  JwtService jwtService;
	
	//localhost:8080/test
	/*
	 * token= eyJhbGciOiJIUzI1NiJ9.
	 * eyJzdWIiOiJzYW50b3NoIiwiaWF0IjoxNzk1NjY2MDY0LCJleHAiOjE3OTU2NjY2NjR9.
	 * XJwRHZJFtmW-TgCaG7twyYtxKHhOTPAVEvSoYCJladk
	 */
	@GetMapping
	public String genrateToken()
	{
		return jwtService.generateToken("santosh");
	}
	
	
	//GET http://localhost:8080/test/username?token=your token 
	@GetMapping("/username")
	public String getUsername(@RequestParam String token)
	{
		return jwtService.extractUsername(token);
	}
	
	//GET http://localhost:8080/test/extract-token?token=<JWT_TOKEN>
	@GetMapping("/extract-token")
	public Claims extractAllClaims(String token)
	
	{
		/*
		 * System.out.println(jwtService.isTokenValid(token,jwtService.extractUsername(
		 * token))); System.out.println(jwtService.isTokenExpired(token));
		 * System.out.println(jwtService.extractExpiration(token));
		 * System.out.println(jwtService.extractAllClaims(token));
		 */
		return jwtService.extractAllClaims(token);
		
	}
}
