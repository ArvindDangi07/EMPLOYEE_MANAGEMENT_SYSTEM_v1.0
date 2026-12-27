package com.Api_Gateway.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtUtil {

    private final String SECRET = readSecret();

    private static String readSecret() {
        String s = System.getenv("JWT_SECRET");
        if (s == null || s.length() < 32) {
            throw new IllegalStateException("JWT_SECRET environment variable must be set (min 32 characters)");
        }
        return s;
    }

    private SecretKey getKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public Claims validateToken(String token){

        return Jwts
                .parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}