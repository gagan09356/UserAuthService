package com.userauthrization.service;

import com.userauthrization.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private SecretKey secretKey;
    private Long expiration;

    JwtService(@Value("${jwt.secret.key}") String secretKey, @Value("${jwt.expiration.time}") Long expiration) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    public String generateToken(User user) {
        Date now = new Date();
        return Jwts.builder()
                .subject(user.getEmail())
                .issuer("UserAuthService")
                .issuedAt(now)
                .expiration(new Date(now.getTime() + (expiration * 1000)))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .claim("role", user.getRole().name())
                .compact();
    }

    public Claims validateTokenAndParse(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getBody();
    }
}
