package com.medconnect.crud.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
public class Patient {

  @Id
  @Column(name = "token_id", nullable = false, length = 11, updatable = false)
  @JsonIgnore
  private String tokenId;

  @Enumerated(EnumType.STRING)
  @Column(name = "user_type", nullable = false, length = 20, updatable = false)
  private UserType userType = UserType.PACIENTE;

  @Column(name = "full_name", nullable = false, length = 120)
  private String fullName;

  @Column(name = "email", nullable = false, unique = true, length = 160)
  private String email;

  @Column(name = "phone", length = 30)
  private String phone;

  @Column(name = "birth_date")
  private LocalDate birthDate;

  protected Patient() {}

  public Patient(String tokenId, String fullName, String email, String phone, LocalDate birthDate) {
    this.tokenId = tokenId;
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.birthDate = birthDate;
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

  public LocalDate getBirthDate() {
    return birthDate;
  }

  public void setBirthDate(LocalDate birthDate) {
    this.birthDate = birthDate;
  }
}

