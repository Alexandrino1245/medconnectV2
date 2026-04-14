package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Secretary;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecretaryRepository extends JpaRepository<Secretary, String> {
  Optional<Secretary> findByEmailIgnoreCase(String email);
  boolean existsByEmailIgnoreCase(String email);
}

