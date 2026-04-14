package com.medconnect.crud.repo;

import com.medconnect.crud.domain.UserSession;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
  Optional<UserSession> findByJti(String jti);

  List<UserSession> findByUserIdOrderByCreatedAtAsc(Long userId);

  void deleteByUserId(Long userId);
}
