package com.edutech.progressive.jwt;
 
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;
 
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
 
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Base64;
 
@Component
public class JwtUtil {
 
    @Autowired
    private CustomerRepository customerRepository;
 
    private final String secret = System.getenv("JWT_SECRET");
 
    private final int expiration = 86400;
 
    private final Key signingKey = createSigningKey();
 
    private Key createSigningKey() {
 
        if (secret == null || secret.isBlank()) {
            return Keys.secretKeyFor(SignatureAlgorithm.HS256);
        }
 
        return Keys.hmacShaKeyFor(
                Base64.getDecoder().decode(secret));
    }
 
    public String generateToken(String username) {
 
        Customers customer =
                customerRepository.findByUsername(username);
 
        if (customer == null) {
 
            throw new UsernameNotFoundException(
                    "User not found: " + username);
        }
 
        Map<String, Object> claims = new HashMap<>();
 
        claims.put("role", customer.getRole());
 
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(
                        System.currentTimeMillis()
                                + expiration * 1000L))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }
 
    public Claims extractAllClaims(String token) {
 
        return Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
 
    public String extractUsername(String token) {
 
        return extractAllClaims(token).getSubject();
    }
 
    public boolean isTokenExpired(String token) {
 
        try {
 
            return extractAllClaims(token)
                    .getExpiration()
                    .before(new Date());
 
        } catch (ExpiredJwtException e) {
 
            return true;
        }
    }
 
    public boolean validateToken(
            String token, UserDetails userDetails) {
 
        try {
 
            String username = extractUsername(token);
 
            return username.equals(userDetails.getUsername())
                    && !isTokenExpired(token);
 
        } catch (JwtException | IllegalArgumentException e) {
 
            return false;
        }
    }
}