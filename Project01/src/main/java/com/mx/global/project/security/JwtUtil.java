package com.mx.global.project.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET_KEY_STRING = Base64.getEncoder().encodeToString(
        "Aby315023264Ro315023264L22280680AbyadeMontserratMendozaHernandez315023264".
                getBytes(StandardCharsets.UTF_8));

    private SecretKey secretKey;

    private final long EXPIRATION_TIME = 3600000; // 1 hora

    @PostConstruct
    public void init() {
        // Convertimos la cadena a base64 si no lo está
        byte[] keyBytes = SECRET_KEY_STRING.getBytes();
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
