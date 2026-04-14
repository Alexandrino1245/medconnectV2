package com.medconnect.crud.service;

import com.medconnect.crud.security.JwtUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service("authz")
public class AuthorizationService {

  public boolean isOwnEmail(String email) {
    JwtUserDetails u = currentUser();
    if (u == null) {
      return false;
    }
    return u.getUsername().equalsIgnoreCase(email.trim());
  }

  private JwtUserDetails currentUser() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth == null || !auth.isAuthenticated()) {
      return null;
    }
    Object principal = auth.getPrincipal();
    if (principal instanceof JwtUserDetails jwt) {
      return jwt;
    }
    return null;
  }
}
