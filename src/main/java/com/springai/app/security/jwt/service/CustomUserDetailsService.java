package com.springai.app.security.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.springai.app.security.jwt.entity.User;
import com.springai.app.security.jwt.repository.UserRepository;

@Service
//@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService  {
	
	@Autowired
	private  UserRepository userRepository;
	
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		User user=userRepository.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("user not found"));
		
		return org.springframework.security
                .core.userdetails.User
                .builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities("ROLE_" + user.getRole())
                .build();
	}
	
	

}
