package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Manager;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager, String> {
  Optional<Manager> findByEmailIgnoreCase(String email);

  boolean existsByEmailIgnoreCase(String email);
}
