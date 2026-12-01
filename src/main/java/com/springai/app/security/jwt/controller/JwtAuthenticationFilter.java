package com.springai.app.security.jwt.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.springai.app.security.jwt.entity.User;
import com.springai.app.security.jwt.repository.UserRepository;
import com.springai.app.security.jwt.service.CustomUserDetailsService;
import com.springai.app.security.jwt.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final UserRepository userRepository;
	private final CustomUserDetailsService customUserDetailsService;
	/*
	 * @Autowired private PasswordEncoder encoder;
	 */
	private final JwtService jwtServcie;

	JwtAuthenticationFilter(CustomUserDetailsService customerDetailsService,JwtService jwtServcie, UserRepository userRepository) {
		this.customUserDetailsService = customerDetailsService;
		this.jwtServcie=jwtServcie;
		this.userRepository = userRepository;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String authHeader= request.getHeader("Authorization");
		if(authHeader==null || !authHeader.startsWith("Bearer "))
		{
			filterChain.doFilter(request, response);
			return;
		}
		
		String token=authHeader.substring(7);
		String username= jwtServcie.extractUsername(token);
		
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null)
		{
			
			  UserDetails
			  userDetails=customUserDetailsService.loadUserByUsername(username);
			 
				/*
				 * User user= userRepository.findByUsername(username).orElseThrow(() -> new
				 * UsernameNotFoundException( "User Not Found"));
				 */
			/*
			 * System.out.println( encoder.matches( "rahul123", user.getPassword() ));
			 */
		
		
		if(jwtServcie.isTokenValid(token, username))
		{
			UsernamePasswordAuthenticationToken authToken=  new UsernamePasswordAuthenticationToken(
					userDetails, null, userDetails.getAuthorities());
			
			SecurityContextHolder.getContext().setAuthentication(authToken);
		}
		}
		
		filterChain.doFilter(request, response);
		
		
		
		
		}

}
