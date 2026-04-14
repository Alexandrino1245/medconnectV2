package com.medconnect.crud.service;

import com.medconnect.crud.domain.AuditLog;
import com.medconnect.crud.repo.AuditLogRepository;
import com.medconnect.crud.security.JwtUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditLogService {

  private final AuditLogRepository auditLogRepository;

  public AuditLogService(AuditLogRepository auditLogRepository) {
    this.auditLogRepository = auditLogRepository;
  }

  @Transactional
  public void recordApiAccess(HttpServletRequest request) {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth == null || !auth.isAuthenticated()) {
      return;
    }
    if (!(auth.getPrincipal() instanceof JwtUserDetails user)) {
      return;
    }
    String path = request.getRequestURI();
    if (path.startsWith("/api/auth/login")) {
      return;
    }
    String action =
        switch (request.getMethod()) {
          case "GET", "HEAD" -> "READ";
          default -> "WRITE";
        };
    String resource = request.getMethod() + " " + path;
    String role = user.getPrimaryRole() != null ? user.getPrimaryRole().jwtName() : "";
    auditLogRepository.save(
        new AuditLog(
            user.getUserId(),
            role,
            action,
            resource,
            null,
            Instant.now(),
            request.getRemoteAddr()));
  }
}
