package com.myapp.security_2.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import com.myapp.security_2.config.JwtConfigProps;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenService {

	private final JwtConfigProps jwtConfigProps;

	public String generateToken(UserDetails userDetails) {

		List<String> roles = new ArrayList<>();

		for(GrantedAuthority authority : userDetails.getAuthorities()){
			roles.add(authority.getAuthority());
		}

		Map<String, List<String>> claims = new HashMap<>();
		claims.put("roles", roles);

		return Jwts.builder()
				.subject(userDetails.getUsername()) //username
				.claims(claims) //claims
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + jwtConfigProps.getValidity() * 1000))
				.signWith(SignatureAlgorithm.HS512, getKey())
				.compact();
	}

	public String getUsernameFromToken(String token){
		return getAllClaims(token)
				.getPayload()
				.getSubject();
	}

	public boolean isTokenExpired(String token){
		Date exp = getAllClaims(token)
				.getPayload()
				.getExpiration();

		return exp.before(new Date());
	}

	public boolean validateToken(String token, UserDetails userDetails){
		String username = getUsernameFromToken(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	private Jws<Claims> getAllClaims(String token){
		return Jwts.parser()
				.verifyWith(getKey())
				.build()
				.parseSignedClaims(token);
	}

	private SecretKey getKey(){
		byte[] bytes = jwtConfigProps.getSecretKey().getBytes();
		SecretKey secretKey = Keys.hmacShaKeyFor(bytes);
		return secretKey;
	}
}
