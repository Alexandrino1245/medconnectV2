package com.medconnect.crud.service;

import com.medconnect.crud.domain.UserSession;
import com.medconnect.crud.repo.UserSessionRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SessionService {

  private static final int MAX_SESSIONS = 3;

  private final UserSessionRepository userSessionRepository;

  public SessionService(UserSessionRepository userSessionRepository) {
    this.userSessionRepository = userSessionRepository;
  }

  @Transactional
  public String registerNewSession(Long userId, Instant expiresAt) {
    String jti = UUID.randomUUID().toString();
    Instant now = Instant.now();
    List<UserSession> existing = userSessionRepository.findByUserIdOrderByCreatedAtAsc(userId);
    while (existing.size() >= MAX_SESSIONS) {
      UserSession oldest = existing.get(0);
      userSessionRepository.delete(oldest);
      existing = userSessionRepository.findByUserIdOrderByCreatedAtAsc(userId);
    }
    userSessionRepository.save(new UserSession(userId, jti, now, expiresAt));
    return jti;
  }

  @Transactional(readOnly = true)
  public boolean isSessionActive(String jti) {
    return userSessionRepository.findByJti(jti).filter(s -> s.getExpiresAt().isAfter(Instant.now())).isPresent();
  }

  @Transactional
  public void revokeSession(String jti) {
    userSessionRepository.findByJti(jti).ifPresent(userSessionRepository::delete);
  }

  @Transactional
  public void revokeAllSessionsForUser(Long userId) {
    userSessionRepository.deleteByUserId(userId);
  }
}
