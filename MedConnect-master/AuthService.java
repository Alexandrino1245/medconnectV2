package com.medconnect.crud.service;

import com.medconnect.crud.repository.DoctorRepository;
import com.medconnect.crud.repository.ManagerRepository;
import com.medconnect.crud.repository.PatientRepository;
import com.medconnect.crud.repository.SecretaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private SecretaryRepository secretaryRepository;
    @Autowired
    private ManagerRepository managerRepository;

    /**
     * Realiza o login buscando o usuário pelo email e tipo.
     * Retorna o objeto do usuário encontrado ou lança uma exceção.
     *
     * @param email O email do usuário.
     * @param userType O tipo de perfil ("PACIENTE", "MEDICO", etc.).
     * @return O objeto do usuário (Paciente, Medico, etc.).
     */
    public Object login(String email, String userType) {
        // O ideal é usar um Enum para userType para evitar erros de digitação
        switch (userType.toUpperCase()) {
            case "PACIENTE":
                return patientRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos."));
            case "MEDICO":
                return doctorRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos."));
            case "SECRETARIA":
                return secretaryRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos."));
            case "GESTOR":
                return managerRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos."));
            default:
                throw new IllegalArgumentException("Tipo de usuário inválido: " + userType);
        }
    }
}