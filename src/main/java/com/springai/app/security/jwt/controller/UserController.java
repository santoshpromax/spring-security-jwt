package com.springai.app.security.jwt.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springai.app.security.jwt.repository.UserRepository;
import com.springai.app.security.jwt.service.CustomUserDetailsService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	@Autowired
	private  PasswordEncoder encoder;
	
	/*
	 * //GET /user/santosh
	 * 
	 * @GetMapping("/{username}") public Optional<User> getUser(@PathVariable String
	 * username) { return userRepository.findByUsername(username); }
	 */

	@GetMapping("/{username}")
    public Object getUser(
            @PathVariable String username) {

        return customUserDetailsService.loadUserByUsername(
                username);
    }
	
	@GetMapping("/encode/{password}")
	public String encode(@PathVariable String password) {

	    return encoder.encode("password");
	}
	

	@GetMapping("/me")
	public Map<String , Object> currentUser()
	{
		Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
		
		 
				 UserDetails userDetails =  (UserDetails) authentication.getPrincipal();
				 
		 Map<String,Object> response =
		            new HashMap<>();
		 response.put(
		            "username",
		            userDetails.getUsername());
		 response.put(
		            "authorities",
		            userDetails.getAuthorities());
		 return 
				 //retrun string type
				 //authentication.getName(); 
		//retrun Objecttype
		//authentication.getPrincipal();
				 response; 
	}
	
	@GetMapping("/profile")
    @PreAuthorize("hasRole('USER')")
    public String userProfile() {

        return "User Profile";
    }
	
	
	
}
