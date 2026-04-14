package com.medconnect.crud.controller;

import com.medconnect.crud.dto.LoginRequest;
import com.medconnect.crud.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", allowedHeaders = "*") // Ajuste conforme sua configuração de CORS
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // O authService.login vai procurar o usuário e retornar seus dados
            // O 'Object' pode ser um DTO de resposta com nome, email, tipo, etc.
            Object userResponse = authService.login(loginRequest.getEmail(), loginRequest.getUserType());
            return ResponseEntity.ok(userResponse);
        } catch (RuntimeException e) {
            // Se o usuário não for encontrado, o serviço lança uma exceção
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}