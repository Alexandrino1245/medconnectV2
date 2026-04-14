package com.medconnect.crud.service;

import com.medconnect.crud.domain.UserAccount;
import com.medconnect.crud.repo.DoctorRepository;
import com.medconnect.crud.repo.ManagerRepository;
import com.medconnect.crud.repo.PatientRepository;
import com.medconnect.crud.repo.SecretaryRepository;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService {

  private final PatientRepository patientRepository;
  private final DoctorRepository doctorRepository;
  private final SecretaryRepository secretaryRepository;
  private final ManagerRepository managerRepository;

  public UserProfileService(
      PatientRepository patientRepository,
      DoctorRepository doctorRepository,
      SecretaryRepository secretaryRepository,
      ManagerRepository managerRepository) {
    this.patientRepository = patientRepository;
    this.doctorRepository = doctorRepository;
    this.secretaryRepository = secretaryRepository;
    this.managerRepository = managerRepository;
  }

  public String resolveFullName(UserAccount user) {
    if (user.getPatientTokenId() != null) {
      return patientRepository
          .findById(user.getPatientTokenId())
          .map(p -> p.getFullName())
          .orElse("");
    }
    if (user.getDoctorTokenId() != null) {
      return doctorRepository
          .findById(user.getDoctorTokenId())
          .map(d -> d.getFullName())
          .orElse("");
    }
    if (user.getSecretaryTokenId() != null) {
      return secretaryRepository
          .findById(user.getSecretaryTokenId())
          .map(s -> s.getFullName())
          .orElse("");
    }
    if (user.getManagerTokenId() != null) {
      return managerRepository
          .findById(user.getManagerTokenId())
          .map(m -> m.getFullName())
          .orElse("");
    }
    return "";
  }
}
