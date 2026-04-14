package com.medconnect.crud.service;

import com.medconnect.crud.domain.Patient;
import com.medconnect.crud.domain.UserType;
import com.medconnect.crud.repo.PatientRepository;
import com.medconnect.crud.web.dto.PatientCreateRequest;
import com.medconnect.crud.web.dto.PatientUpdateRequest;
import com.medconnect.crud.web.error.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {

  private final PatientRepository patientRepository;
  private final NumericTokenIdGenerator tokenIdGenerator;

  public PatientService(PatientRepository patientRepository, NumericTokenIdGenerator tokenIdGenerator) {
    this.patientRepository = patientRepository;
    this.tokenIdGenerator = tokenIdGenerator;
  }

  @Transactional
  public Patient create(PatientCreateRequest req) {
    if (patientRepository.existsByEmailIgnoreCase(req.getEmail())) {
      throw new IllegalArgumentException("Email já cadastrado.");
    }

    String tokenId = generateUniqueToken(UserType.PACIENTE);
    Patient p = new Patient(tokenId, req.getFullName(), req.getEmail(), req.getPhone(), req.getBirthDate());
    return patientRepository.save(p);
  }

  @Transactional(readOnly = true)
  public List<Patient> list() {
    return patientRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Patient getByEmail(String email) {
    return patientRepository
        .findByEmailIgnoreCase(email)
        .orElseThrow(() -> new NotFoundException("Paciente não encontrado para o email informado."));
  }

  @Transactional
  public Patient updateByEmail(String email, PatientUpdateRequest req) {
    Patient p = getByEmail(email);

    if (req.getEmail() != null && !req.getEmail().equalsIgnoreCase(p.getEmail())) {
      if (patientRepository.existsByEmailIgnoreCase(req.getEmail())) {
        throw new IllegalArgumentException("Email já cadastrado.");
      }
      p.setEmail(req.getEmail());
    }

    if (req.getFullName() != null) {
      p.setFullName(req.getFullName());
    }
    if (req.getPhone() != null) {
      p.setPhone(req.getPhone());
    }
    if (req.getBirthDate() != null) {
      p.setBirthDate(req.getBirthDate());
    }

    return patientRepository.save(p);
  }

  @Transactional
  public void deleteByEmail(String email) {
    Patient p = getByEmail(email);
    patientRepository.delete(p);
  }

  private String generateUniqueToken(UserType type) {
    int length = tokenIdGenerator.lengthFor(type);
    for (int i = 0; i < 50; i++) {
      String candidate = tokenIdGenerator.generateDigits(length);
      if (!patientRepository.existsById(candidate)) {
        return candidate;
      }
    }
    throw new IllegalStateException("Não foi possível gerar um token único. Tente novamente.");
  }
}

