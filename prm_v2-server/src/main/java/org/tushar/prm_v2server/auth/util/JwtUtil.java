package org.tushar.prm_v2server.auth.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.tushar.prm_v2server.auth.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    public static final String MUST_CHANGE_PASSWORD_CLAIM = "should_update_password";

    private final SecretKey signingKey;
    private final long expirationMs;

    public JwtUtil(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration-ms}") long expirationMs) {
        this.signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationMs = expirationMs;
    }

    public String generateToken(User user, boolean mustChangePassword) {
        Date issuedAt = new Date();
        Date expiry = new Date(issuedAt.getTime() + expirationMs);
        return Jwts.builder()
                .subject(user.getUsername())
                .claim(MUST_CHANGE_PASSWORD_CLAIM, mustChangePassword)
                .issuedAt(issuedAt)
                .expiration(expiry)
                .signWith(signingKey)
                .compact();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isMustChangePassword(String token) {
        return Boolean.TRUE.equals(extractAllClaims(token).get(MUST_CHANGE_PASSWORD_CLAIM, Boolean.class));
    }
}
