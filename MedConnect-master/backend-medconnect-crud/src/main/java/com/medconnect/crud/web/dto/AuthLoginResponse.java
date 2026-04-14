package com.medconnect.crud.web.dto;

import java.util.List;

public class AuthLoginResponse {
  private String accessToken;
  private String tokenType;
  private long expiresInSeconds;
  private String role;
  private List<String> permissions;
  private String email;
  private String fullName;

  public AuthLoginResponse() {}

  public AuthLoginResponse(
      String accessToken,
      String tokenType,
      long expiresInSeconds,
      String role,
      List<String> permissions,
      String email,
      String fullName) {
    this.accessToken = accessToken;
    this.tokenType = tokenType;
    this.expiresInSeconds = expiresInSeconds;
    this.role = role;
    this.permissions = permissions;
    this.email = email;
    this.fullName = fullName;
  }

  public String getAccessToken() {
    return accessToken;
  }

  public void setAccessToken(String accessToken) {
    this.accessToken = accessToken;
  }

  public String getTokenType() {
    return tokenType;
  }

  public void setTokenType(String tokenType) {
    this.tokenType = tokenType;
  }

  public long getExpiresInSeconds() {
    return expiresInSeconds;
  }

  public void setExpiresInSeconds(long expiresInSeconds) {
    this.expiresInSeconds = expiresInSeconds;
  }

  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public List<String> getPermissions() {
    return permissions;
  }

  public void setPermissions(List<String> permissions) {
    this.permissions = permissions;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }
}
