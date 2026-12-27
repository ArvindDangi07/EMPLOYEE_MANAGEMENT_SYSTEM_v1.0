package com.ownJWT.Helper;

 


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

//methods - for generating token
//validate
//isExpire
//util class for jwt

@Component
public class UtilOjwtHelper{

    // Token validity 5 hours
    public static final long JWT_TOKEN_VALIDITY = 5 * 60 * 60;

    // Secret key (must be 32+ chars for HS256)
    private final String SECRET = readSecret();

    private static String readSecret() {
        String s = System.getenv("JWT_SECRET");
        if (s == null || s.length() < 32) {
            throw new IllegalStateException("JWT_SECRET environment variable must be set (min 32 characters)");
        }
        return s;
    }

    // Convert secret to signing key
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // ---------------- TOKEN METHODS ----------------

    // Generate token
    public String generateToken(String username,String role) {

        Map<String,Object> claims = new HashMap<>();
        claims.put("role",role);

        return createToken(claims,username);
    }

    // Create JWT
    private String createToken(Map<String, Object> claims, String subject) {

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ---------------- CLAIM METHODS ----------------

    // Extract username from token
    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    // Extract expiration date
    public Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    // Extract single claim
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    // Extract all claims
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ---------------- VALIDATION ----------------

    // Check token expiry
    private Boolean isTokenExpired(String token) {
        return getExpirationDateFromToken(token).before(new Date());
    }

    // Validate username + expiry
    public Boolean validateToken(String token, String username) {
        final String usernameFromToken = getUsernameFromToken(token);
        return (username.equals(usernameFromToken) && !isTokenExpired(token));
    }
}
