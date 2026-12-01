package com.springai.app.security.jwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springai.app.security.jwt.entity.User;


public interface UserRepository  extends JpaRepository<User,Long>{
	
	Optional<User> findByUsername(String username);
	

	
}
