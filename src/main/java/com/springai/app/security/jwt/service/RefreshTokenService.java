package com.springai.app.security.jwt.service;

import java.sql.Savepoint;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.springai.app.security.jwt.entity.RefreshToken;
import com.springai.app.security.jwt.entity.User;
import com.springai.app.security.jwt.repository.RefreshTokenRepository;
import com.springai.app.security.jwt.repository.UserRepository;

@Service
public class RefreshTokenService {
	
	private static final long REFRESH_TOKEN_EXPIRY_DAYS = 7;
	private final UserRepository userRepository;
	private final RefreshTokenRepository refreshTokenRepository;
	public RefreshTokenService(UserRepository userRepository, RefreshTokenRepository refreshTokenRepository) {
		super();
		this.userRepository = userRepository;
		this.refreshTokenRepository = refreshTokenRepository;
	}
	
	public RefreshToken createRefreshToken(String username)
	{
		User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException(
                        		"User Not Found"));
		
		RefreshToken refreshToken = new RefreshToken();		
		refreshToken.setUser(user);
		refreshToken.setExpiryDate(LocalDateTime.now().plusDays(REFRESH_TOKEN_EXPIRY_DAYS));
		refreshToken.setToken(

				UUID.randomUUID().toString());
		return refreshTokenRepository.save(refreshToken);
		
	}
	
	public Optional<RefreshToken> findByToken(String token)
	{
		return refreshTokenRepository.findByToken(token);
		
		
		}

	public RefreshToken verifyExpiration(RefreshToken refreshToken)
	{
		if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now()))
		{
			refreshTokenRepository.delete(refreshToken);
			
			throw new RuntimeException("Refresh token expired");
		}
		return refreshToken;
	}
	
	public void deleteByToken(
            String token) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByToken(token)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Refresh Token Not Found"));

        refreshTokenRepository
                .delete(refreshToken);
    }
}
