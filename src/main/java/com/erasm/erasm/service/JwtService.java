package com.erasm.erasm.service;


import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;



@Service
public class JwtService {


    private final String SECRET_KEY = "mysecretkeymysecretkeymysecretkey12345";



    private SecretKey getKey() {

        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    }



    public String generateToken(String email, String role) {


        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getKey())
                .compact();

    }



    public String extractEmail(String token) {


        Claims claims = Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();


        return claims.getSubject();

    }

    public String extractRole(String token) {


        Claims claims = Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();


        return claims.get("role", String.class);

    }

}