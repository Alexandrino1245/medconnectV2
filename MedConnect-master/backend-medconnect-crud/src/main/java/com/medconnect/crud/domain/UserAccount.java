package com.medconnect.crud.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "user_accounts")
public class UserAccount {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 160)
  private String email;

  @Column(name = "password_hash", nullable = false, length = 120)
  private String passwordHash;

  @Column(nullable = false)
  private boolean enabled = true;

  @Enumerated(EnumType.STRING)
  @Column(name = "primary_role", nullable = false, length = 20)
  private AppRole primaryRole;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<UserRoleAssignment> roles = new HashSet<>();

  @Column(name = "patient_token_id", length = 20)
  private String patientTokenId;

  @Column(name = "doctor_token_id", length = 20)
  private String doctorTokenId;

  @Column(name = "secretary_token_id", length = 20)
  private String secretaryTokenId;

  @Column(name = "manager_token_id", length = 20)
  private String managerTokenId;

  protected UserAccount() {}

  public UserAccount(
      String email,
      String passwordHash,
      AppRole primaryRole,
      String patientTokenId,
      String doctorTokenId,
      String secretaryTokenId,
      String managerTokenId) {
    this.email = email;
    this.passwordHash = passwordHash;
    this.primaryRole = primaryRole;
    this.patientTokenId = patientTokenId;
    this.doctorTokenId = doctorTokenId;
    this.secretaryTokenId = secretaryTokenId;
    this.managerTokenId = managerTokenId;
  }

  public Long getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }

  public boolean isEnabled() {
    return enabled;
  }

  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
  }

  public AppRole getPrimaryRole() {
    return primaryRole;
  }

  public void setPrimaryRole(AppRole primaryRole) {
    this.primaryRole = primaryRole;
  }

  public Set<UserRoleAssignment> getRoles() {
    return roles;
  }

  public void setRoles(Set<UserRoleAssignment> roles) {
    this.roles = roles;
  }

  public String getPatientTokenId() {
    return patientTokenId;
  }

  public void setPatientTokenId(String patientTokenId) {
    this.patientTokenId = patientTokenId;
  }

  public String getDoctorTokenId() {
    return doctorTokenId;
  }

  public void setDoctorTokenId(String doctorTokenId) {
    this.doctorTokenId = doctorTokenId;
  }

  public String getSecretaryTokenId() {
    return secretaryTokenId;
  }

  public void setSecretaryTokenId(String secretaryTokenId) {
    this.secretaryTokenId = secretaryTokenId;
  }

  public String getManagerTokenId() {
    return managerTokenId;
  }

  public void setManagerTokenId(String managerTokenId) {
    this.managerTokenId = managerTokenId;
  }

  public void addRole(AppRole role) {
    UserRoleAssignment assignment = new UserRoleAssignment(this, role);
    roles.add(assignment);
  }
}
