package com.medconnect.crud.domain;

public enum AppRole {
  PATIENT("patient"),
  DOCTOR("doctor"),
  SECRETARY("secretary"),
  MANAGER("manager");

  private final String jwtName;

  AppRole(String jwtName) {
    this.jwtName = jwtName;
  }

  public String jwtName() {
    return jwtName;
  }

  public String springRole() {
    return "ROLE_" + name();
  }

  public static AppRole fromJwtName(String jwtName) {
    for (AppRole r : values()) {
      if (r.jwtName().equalsIgnoreCase(jwtName)) {
        return r;
      }
    }
    throw new IllegalArgumentException("Unknown role: " + jwtName);
  }
}
