package com.example.demoJWT.config;


import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import io.jsonwebtoken.security.Keys;

@Configuration //Le dice a Spring que esta clase contiene definiciones de beans (objetos que Spring gestiona). 
@EnableMethodSecurity // Habilita seguridad por anotaciones (@PreAuthorize)

public class SecurityConfig {
    @Value("${jwt.secret}") // Lee la clave desde application.properties
    private String secret; 
        
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{ // El método filterChain define el flujo de seguridad para cada petición HTTP.

        http
        .csrf(csrf -> csrf.disable()) // desactiva la protección CSRF, esto es seguro en APIs REST cuando la seguridad se basa en JWT
        .authorizeHttpRequests(auth -> auth // define las reglas de acceso
        .requestMatchers("/auth/**").permitAll() // permite el acceso a las rutas /auth/** sin autenticación
        .anyRequest().authenticated()) // cualquier otra petición debe estar autenticada: Tokens
        .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> // configura la seguridad basada en JWT
            jwt.decoder(jwtDecoder()) // configura el decodificador de JWT
                .jwtAuthenticationConverter(jwtAuthenticationConverter()))); // configura el convertidor de autenticación JWT
        return http.build();
  
    }

    // Este código es el experto en firmas que revisa si los tokens JWT son auténticos: Compara la firma con la clave secreta.
    @Bean
    public JwtDecoder jwtDecoder() {
      SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
        return NimbusJwtDecoder.withSecretKey(key).build();
    }
    
    //Convierte los roles de tu token JWT al formato específico que Spring Security necesita para funcionar con anotaciones de seguridad.
    // Es el puente entre tu JWT y la seguridad de Spring.
    @Bean 
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        grantedAuthoritiesConverter.setAuthoritiesClaimName("roles");
        grantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
             jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(grantedAuthoritiesConverter);
        return jwtAuthenticationConverter;
    }
}
