package com.myapp.security_2;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

@Component
public class JwtToken {

    @Value("${jwt.token.validity}")
    private long JWT_VALIDITY;
    @Value("${jwt.secret}")
    private String SECRET_KEY;

    public String generateMyToken(UserDetails userDetails){
        List<String> roles = new ArrayList<>(); //List of roles
        for(GrantedAuthority grantedAuthority :userDetails.getAuthorities()){
            roles.add(grantedAuthority.getAuthority());
        }
        Map<String,Object> claims = new HashMap<>();
        claims.put("roles",roles);

        String token = Jwts.builder()
                .claims(claims) //Roles
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + JWT_VALIDITY * 1000))
                .signWith(getKey(), Jwts.SIG.HS512)
                .compact(); //Username

        return token;
    }

    private SecretKey getKey(){
        byte[] bytes = SECRET_KEY.getBytes();
        SecretKey secretKey = Keys.hmacShaKeyFor(bytes);
        return secretKey;
    }

    public String getUsernameFromToken(String token) {
        return getAllClaims(token).getSubject();
    }

    public List<String> getRolesFromToken(String token) {
        return getAllClaims(token).get("roles", List.class);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return getAllClaims(token).getExpiration().before(new Date());
    }

    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey()) // NEW API SYNTAX
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
