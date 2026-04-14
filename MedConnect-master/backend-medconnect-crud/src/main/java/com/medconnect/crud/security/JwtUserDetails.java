package com.medconnect.crud.security;

import com.medconnect.crud.domain.AppRole;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class JwtUserDetails implements UserDetails {

  private final Long userId;
  private final String email;
  private final String passwordHash;
  private final boolean enabled;
  private final AppRole primaryRole;
  private final List<String> permissions;
  private final String jti;
  private final String patientTokenId;
  private final String doctorTokenId;
  private final String secretaryTokenId;
  private final String managerTokenId;

  public JwtUserDetails(
      Long userId,
      String email,
      String passwordHash,
      boolean enabled,
      AppRole primaryRole,
      List<String> permissions,
      String jti,
      String patientTokenId,
      String doctorTokenId,
      String secretaryTokenId,
      String managerTokenId) {
    this.userId = userId;
    this.email = email;
    this.passwordHash = passwordHash;
    this.enabled = enabled;
    this.primaryRole = primaryRole;
    this.permissions = permissions;
    this.jti = jti;
    this.patientTokenId = patientTokenId;
    this.doctorTokenId = doctorTokenId;
    this.secretaryTokenId = secretaryTokenId;
    this.managerTokenId = managerTokenId;
  }

  public Long getUserId() {
    return userId;
  }

  public AppRole getPrimaryRole() {
    return primaryRole;
  }

  public List<String> getPermissions() {
    return permissions;
  }

  public String getJti() {
    return jti;
  }

  public String getPatientTokenId() {
    return patientTokenId;
  }

  public String getDoctorTokenId() {
    return doctorTokenId;
  }

  public String getSecretaryTokenId() {
    return secretaryTokenId;
  }

  public String getManagerTokenId() {
    return managerTokenId;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    Set<GrantedAuthority> auths = new LinkedHashSet<>();
    auths.add(new SimpleGrantedAuthority(primaryRole.springRole()));
    for (String p : permissions) {
      auths.add(new SimpleGrantedAuthority(p));
    }
    return auths;
  }

  @Override
  public String getPassword() {
    return passwordHash;
  }

  @Override
  public String getUsername() {
    return email;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return enabled;
  }
}
