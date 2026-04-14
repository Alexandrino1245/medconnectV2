package com.medconnect.crud.web.config;

import com.medconnect.crud.service.AuditLogService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuditInterceptor implements HandlerInterceptor {

  private final AuditLogService auditLogService;

  public AuditInterceptor(AuditLogService auditLogService) {
    this.auditLogService = auditLogService;
  }

  @Override
  public void afterCompletion(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull Object handler,
      Exception ex) {
    String path = request.getRequestURI();
    if (!path.startsWith("/api/") || path.startsWith("/api/auth/login")) {
      return;
    }
    auditLogService.recordApiAccess(request);
  }
}
