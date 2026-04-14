package com.medconnect.crud.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    @NotBlank(message = "O email não pode estar em branco.")
    @Email(message = "O formato do email é inválido.")
    private String email;

    @NotBlank(message = "O tipo de usuário (userType) não pode estar em branco.")
    private String userType; // Ex: "PACIENTE", "MEDICO"

    // Getters e Setters
    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) { this.userType = userType; }
}