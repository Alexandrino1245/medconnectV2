package com.medconnect.crud.web.dto;

public class SecretaryResponse {
  private String fullName;
  private String email;
  private String phone;
  private String department;

  public SecretaryResponse() {}

  public SecretaryResponse(String fullName, String email, String phone, String department) {
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.department = department;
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

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }
}

