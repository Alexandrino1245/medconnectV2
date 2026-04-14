package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Patient;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, String> {
  Optional<Patient> findByEmailIgnoreCase(String email);
  boolean existsByEmailIgnoreCase(String email);
}

