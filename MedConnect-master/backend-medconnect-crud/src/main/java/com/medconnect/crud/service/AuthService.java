package com.medconnect.crud.service;

import com.medconnect.crud.domain.AppRole;
import com.medconnect.crud.domain.UserAccount;
import com.medconnect.crud.domain.UserRoleAssignment;
import com.medconnect.crud.repo.UserAccountRepository;
import com.medconnect.crud.security.JwtProperties;
import com.medconnect.crud.security.JwtService;
import com.medconnect.crud.web.dto.AuthLoginRequest;
import com.medconnect.crud.web.dto.AuthLoginResponse;
import com.medconnect.crud.web.dto.ChangePasswordRequest;
import com.medconnect.crud.web.error.InvalidCredentialsException;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

  private final UserAccountRepository userAccountRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final JwtProperties jwtProperties;
  private final SessionService sessionService;
  private final PermissionCatalog permissionCatalog;
  private final UserProfileService userProfileService;

  public AuthService(
      UserAccountRepository userAccountRepository,
      PasswordEncoder passwordEncoder,
      JwtService jwtService,
      JwtProperties jwtProperties,
      SessionService sessionService,
      PermissionCatalog permissionCatalog,
      UserProfileService userProfileService) {
    this.userAccountRepository = userAccountRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
    this.jwtProperties = jwtProperties;
    this.sessionService = sessionService;
    this.permissionCatalog = permissionCatalog;
    this.userProfileService = userProfileService;
  }

  @Transactional
  public AuthLoginResponse login(AuthLoginRequest req) {
    UserAccount user =
        userAccountRepository
            .findByEmailIgnoreCase(req.getEmail().trim())
            .orElseThrow(InvalidCredentialsException::new);
    if (!user.isEnabled()) {
      throw new InvalidCredentialsException();
    }
    if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
      throw new InvalidCredentialsException();
    }
    Instant expiresAt = Instant.now().plusMillis(jwtProperties.getExpirationMs());
    String jti = sessionService.registerNewSession(user.getId(), expiresAt);
    List<String> permissions = mergedPermissions(user);
    String token =
        jwtService.createAccessToken(
            user.getId(),
            user.getEmail(),
            user.getPrimaryRole(),
            permissions,
            jti,
            user.getPatientTokenId(),
            user.getDoctorTokenId(),
            user.getSecretaryTokenId(),
            user.getManagerTokenId());
    String fullName = userProfileService.resolveFullName(user);
    return new AuthLoginResponse(
        token,
        "Bearer",
        jwtProperties.getExpirationMs() / 1000,
        user.getPrimaryRole().jwtName(),
        permissions,
        user.getEmail(),
        fullName);
  }

  private List<String> mergedPermissions(UserAccount user) {
    Set<AppRole> roles = new HashSet<>();
    roles.add(user.getPrimaryRole());
    for (UserRoleAssignment ur : user.getRoles()) {
      roles.add(ur.getRole());
    }
    return permissionCatalog.permissionsForRoles(roles);
  }

  @Transactional
  public void changePassword(Long userId, ChangePasswordRequest req) {
    UserAccount user =
        userAccountRepository.findById(userId).orElseThrow(InvalidCredentialsException::new);
    if (!passwordEncoder.matches(req.getCurrentPassword(), user.getPasswordHash())) {
      throw new InvalidCredentialsException();
    }
    user.setPasswordHash(passwordEncoder.encode(req.getNewPassword()));
    userAccountRepository.save(user);
    sessionService.revokeAllSessionsForUser(userId);
  }

  @Transactional
  public void logout(String jti) {
    sessionService.revokeSession(jti);
  }
}
