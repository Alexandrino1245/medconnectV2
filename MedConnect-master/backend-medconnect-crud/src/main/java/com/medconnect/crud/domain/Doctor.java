package com.medconnect.crud.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor {

  @Id
  @Column(name = "token_id", nullable = false, length = 7, updatable = false)
  @JsonIgnore
  private String tokenId;

  @Enumerated(EnumType.STRING)
  @Column(name = "user_type", nullable = false, length = 20, updatable = false)
  private UserType userType = UserType.MEDICO;

  @Column(name = "full_name", nullable = false, length = 120)
  private String fullName;

  @Column(name = "email", nullable = false, unique = true, length = 160)
  private String email;

  @Column(name = "phone", length = 30)
  private String phone;

  @Column(name = "crm", length = 40)
  private String crm;

  @Column(name = "specialty", length = 80)
  private String specialty;

  protected Doctor() {}

  public Doctor(
      String tokenId, String fullName, String email, String phone, String crm, String specialty) {
    this.tokenId = tokenId;
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.crm = crm;
    this.specialty = specialty;
  }

  public String getTokenId() {
    return tokenId;
  }

  public UserType getUserType() {
    return userType;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public String getCrm() {
    return crm;
  }

  public void setCrm(String crm) {
    this.crm = crm;
  }

  public String getSpecialty() {
    return specialty;
  }

  public void setSpecialty(String specialty) {
    this.specialty = specialty;
  }
}

