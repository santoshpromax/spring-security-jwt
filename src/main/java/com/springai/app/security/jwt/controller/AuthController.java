package com.springai.app.security.jwt.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springai.app.security.jwt.dto.AuthResponse;
import com.springai.app.security.jwt.dto.LoginRequest;
import com.springai.app.security.jwt.dto.RefreshTokenRequest;
import com.springai.app.security.jwt.entity.RefreshToken;
import com.springai.app.security.jwt.service.JwtService;
import com.springai.app.security.jwt.service.RefreshTokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final JwtService jwtService;
	
	
    private final AuthenticationManager authenticationManager;
    
    private final RefreshTokenService refreshTokenService;

	public AuthController(JwtService jwtService,AuthenticationManager authenticationManager, RefreshTokenService refreshTokenService) {
		
		this.jwtService = jwtService;
		this.refreshTokenService= refreshTokenService;
		this.authenticationManager=authenticationManager;
	}
	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginRequest request)
	{
		/*
		 * if("santosh".equals(request.getUsername()) &&
		 * "admin123".equals(request.getPassword())) { return
		 * jwtService.generateToken(request.getUsername()); }
		 */
		//System.out.println(request.getUsername() + request.getPassword());
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
	
		
		String accessToken= jwtService.generateToken(request.getUsername());
		RefreshToken refreshToken= refreshTokenService.createRefreshToken(request.getUsername());
		
		return new AuthResponse(accessToken, refreshToken.getToken());
		
	}
	
	@PostMapping("/refresh")
	public AuthResponse refreshToken(
	        @RequestBody RefreshTokenRequest request) {

	    String refreshTokenValue =
	            request.refreshToken();

	    RefreshToken refreshToken =
	            refreshTokenService
	                    .findByToken(
	                            refreshTokenValue)
	                    .orElseThrow(() ->
	                            new RuntimeException(
	                                    "Refresh Token Not Found"));

	    refreshTokenService
	            .verifyExpiration(
	                    refreshToken);

	    String accessToken =
	            jwtService.generateToken(
	                    refreshToken
	                            .getUser()
	                            .getUsername());

	    return new AuthResponse(
	            accessToken,
	            refreshTokenValue);
	}
	
	@PostMapping("/logout")
	public String logout(
	        @RequestBody
	        RefreshTokenRequest request) {

	    refreshTokenService
	            .deleteByToken(
	                    request.refreshToken());

	    return "Logged Out Successfully";
	}
	
}
