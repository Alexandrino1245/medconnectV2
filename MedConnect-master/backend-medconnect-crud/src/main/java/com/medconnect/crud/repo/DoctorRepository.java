package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Doctor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, String> {
  Optional<Doctor> findByEmailIgnoreCase(String email);
  boolean existsByEmailIgnoreCase(String email);
}

