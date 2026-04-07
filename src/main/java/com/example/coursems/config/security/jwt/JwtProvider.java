package com.example.coursems.config.security.jwt;

import com.example.coursems.config.security.handler.JwtAuthenticationException;
import com.example.coursems.exception.exceptions.BadRequestException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Component;

import javax.naming.AuthenticationException;
import java.security.Key;
import java.util.Date;

@Component
public class JwtProvider {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    private Key key;

    // 🔥 init key từ secret
    @PostConstruct
    public void init() {
        key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public void validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
        } catch (ExpiredJwtException e) {
            throw new JwtAuthenticationException("Token đã hết hạn");

        } catch (MalformedJwtException | SignatureException e) {
            throw new JwtAuthenticationException("Token không hợp lệ");

        } catch (UnsupportedJwtException e) {
            throw new JwtAuthenticationException("Token không được hỗ trợ");

        } catch (IllegalArgumentException e) {
            throw new JwtAuthenticationException("Token rỗng hoặc sai định dạng");
        }
    }
}