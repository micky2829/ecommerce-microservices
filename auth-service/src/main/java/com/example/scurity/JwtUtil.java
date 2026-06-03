package com.example.scurity;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.example.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {

    private static final String SECRET =
            "mySecretKeyForJwtGenerationMySecretKeyForJwtGeneration";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(User user) {

   
    	
    	return Jwts.builder()
    	        .setSubject(user.getEmail())
    	        .claim("role", user.getRole())
    	        .setIssuedAt(new Date())
    	        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
    	        .signWith(key, SignatureAlgorithm.HS256)
    	        .compact();
    }
}