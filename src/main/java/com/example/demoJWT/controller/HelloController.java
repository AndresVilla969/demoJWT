package com.example.demoJWT.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController // Devuelve respuestas JSON

public class HelloController {
    @GetMapping("/hello")
    @PreAuthorize("hasRole('USER')") //Solo usuarios con rol USER pueden acceder
        public String hello() {
            return "Hola usuario User estas logueado";
        }
 
}