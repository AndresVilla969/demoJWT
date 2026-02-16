package com.example.demoJWT.controller;


import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoJWT.model.UserCredentials;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@RestController // Marca esta clase como CONTROLADOR REST
@RequestMapping("/auth") //Todas las rutas empiezan con /auth


public class AuthController {

    @Value("${jwt.secret}")
    private String secret;
    private Key secretKey;
    private static final long EXPIRATION_TIME = 3600000; // 1 Hora
    
    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
    }
  
@PostMapping("/login") // Endpoint principal
    public ResponseEntity<String> login(@RequestBody UserCredentials creds) {
        if ("user".equals(creds.getUsername()) && "password".equals(creds.getPassword())){ // Validacion de credenciales 
            String token = Jwts.builder() // Generación del token 
                .setSubject(creds.getUsername()) // Quién es el usuario
                .claim("roles", List.of ("USER")) // qué permisos tiene 
                .setIssuedAt(new Date()) // Cuando se creo 
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Cuando expira 
                .signWith(secretKey, SignatureAlgorithm.HS256) // Firma con clave secreta
                .compact(); 
            return ResponseEntity.ok(token); // Credenciales correctas → Token
        } else{
            return ResponseEntity.status(401).body("Invalid credentials"); // Credenciales incorrectas
        }  
    } 
}
