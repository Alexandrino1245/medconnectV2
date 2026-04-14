package com.medconnect.crud.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medconnect.crud.domain.patient.Patient;
import com.medconnect.crud.dto.LoginRequest;
import com.medconnect.crud.service.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class) // Indica que estamos testando apenas a camada do AuthController
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc; // Objeto para simular requisições HTTP

    @Autowired
    private ObjectMapper objectMapper; // Converte objetos Java para JSON e vice-versa

    @MockBean // Cria uma versão "falsa" do AuthService para não depender do banco de dados
    private AuthService authService;

    @Test
    @DisplayName("Deve retornar status 200 e dados do usuário ao fazer login com sucesso")
    void login_Success() throws Exception {
        // 1. Cenário
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("joao.silva@example.com");
        loginRequest.setUserType("PACIENTE");

        Patient mockPatient = new Patient(); // Supondo que você tenha uma entidade Patient
        mockPatient.setNome("João da Silva");
        mockPatient.setEmail("joao.silva@example.com");

        // Quando o authService.login for chamado com esses parâmetros, retorne o paciente mockado
        when(authService.login("joao.silva@example.com", "PACIENTE")).thenReturn(mockPatient);

        // 2. Ação e 3. Verificação
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk()) // Espera que o status seja 200 OK
                .andExpect(jsonPath("$.email").value("joao.silva@example.com")) // Verifica se o JSON de resposta tem o email correto
                .andExpect(jsonPath("$.nome").value("João da Silva")); // Verifica se o JSON de resposta tem o nome correto
    }

    @Test
    @DisplayName("Deve retornar status 401 quando as credenciais forem inválidas")
    void login_InvalidCredentials() throws Exception {
        // 1. Cenário
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("nao.existe@example.com");
        loginRequest.setUserType("PACIENTE");

        // Quando o authService.login for chamado, lance a exceção que simula um usuário não encontrado
        when(authService.login(anyString(), anyString()))
                .thenThrow(new RuntimeException("Usuário ou senha inválidos."));

        // 2. Ação e 3. Verificação
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isUnauthorized()) // Espera que o status seja 401 Unauthorized
                .andExpect(content().string("Usuário ou senha inválidos.")); // Verifica a mensagem de erro
    }

    @Test
    @DisplayName("Deve retornar status 400 quando os dados de entrada forem inválidos (ex: email em branco)")
    void login_ValidationFailure() throws Exception {
        // 1. Cenário
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(""); // Email inválido
        loginRequest.setUserType("PACIENTE");

        // 2. Ação e 3. Verificação
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isBadRequest()); // Espera que o status seja 400 Bad Request devido à validação
    }
}
