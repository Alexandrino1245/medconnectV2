package com.medconnect.crud.web.dto;

import java.time.LocalDate;

public class PatientResponse {
  private String fullName;
  private String email;
  private String phone;
  private LocalDate birthDate;

  public PatientResponse() {}

  public PatientResponse(String fullName, String email, String phone, LocalDate birthDate) {
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.birthDate = birthDate;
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

