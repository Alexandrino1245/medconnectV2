package com.medconnect.crud.web.dto;

public class DoctorResponse {
  private String fullName;
  private String email;
  private String phone;
  private String crm;
  private String specialty;

  public DoctorResponse() {}

  public DoctorResponse(String fullName, String email, String phone, String crm, String specialty) {
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.crm = crm;
    this.specialty = specialty;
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

