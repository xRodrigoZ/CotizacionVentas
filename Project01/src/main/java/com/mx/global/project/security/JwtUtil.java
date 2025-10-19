package com.mx.global.project.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import javax.annotation.PostConstruct;

@Component
public class JwtUtil {

    private final String SECRET_KEY_STRING = Base64.getEncoder().encodeToString(
        "gN4zD0vT3wq591RkX2A8yCm9LtxoQKVuZ715aWfRBE63cnyXjULMmv0dAeZHbPoFq923bXNgLs".
                getBytes(StandardCharsets.UTF_8));

    private SecretKey secretKey;

    private final long EXPIRATION_TIME = 3600000;

    @PostConstruct
    public void init() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY_STRING);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generarToken(String nombreUsuario) {
        return Jwts.builder()
                .setSubject(nombreUsuario)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(secretKey, SignatureAlgorithm.HS512)
                .compact();
    }

    public String obtenerNombreDeToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validarToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
