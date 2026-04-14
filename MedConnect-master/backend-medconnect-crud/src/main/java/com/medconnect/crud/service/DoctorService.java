package com.medconnect.crud.service;

import com.medconnect.crud.domain.Doctor;
import com.medconnect.crud.domain.UserType;
import com.medconnect.crud.repo.DoctorRepository;
import com.medconnect.crud.web.dto.DoctorCreateRequest;
import com.medconnect.crud.web.dto.DoctorUpdateRequest;
import com.medconnect.crud.web.error.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorService {

  private final DoctorRepository doctorRepository;
  private final NumericTokenIdGenerator tokenIdGenerator;

  public DoctorService(DoctorRepository doctorRepository, NumericTokenIdGenerator tokenIdGenerator) {
    this.doctorRepository = doctorRepository;
    this.tokenIdGenerator = tokenIdGenerator;
  }

  @Transactional
  public Doctor create(DoctorCreateRequest req) {
    if (doctorRepository.existsByEmailIgnoreCase(req.getEmail())) {
      throw new IllegalArgumentException("Email já cadastrado.");
    }

    String tokenId = generateUniqueToken(UserType.MEDICO);
    Doctor d =
        new Doctor(
            tokenId,
            req.getFullName(),
            req.getEmail(),
            req.getPhone(),
            req.getCrm(),
            req.getSpecialty());
    return doctorRepository.save(d);
  }

  @Transactional(readOnly = true)
  public List<Doctor> list() {
    return doctorRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Doctor getByEmail(String email) {
    return doctorRepository
        .findByEmailIgnoreCase(email)
        .orElseThrow(() -> new NotFoundException("Médico não encontrado para o email informado."));
  }

  @Transactional
  public Doctor updateByEmail(String email, DoctorUpdateRequest req) {
    Doctor d = getByEmail(email);

    if (req.getEmail() != null && !req.getEmail().equalsIgnoreCase(d.getEmail())) {
      if (doctorRepository.existsByEmailIgnoreCase(req.getEmail())) {
        throw new IllegalArgumentException("Email já cadastrado.");
      }
      d.setEmail(req.getEmail());
    }

    if (req.getFullName() != null) d.setFullName(req.getFullName());
    if (req.getPhone() != null) d.setPhone(req.getPhone());
    if (req.getCrm() != null) d.setCrm(req.getCrm());
    if (req.getSpecialty() != null) d.setSpecialty(req.getSpecialty());

    return doctorRepository.save(d);
  }

  @Transactional
  public void deleteByEmail(String email) {
    Doctor d = getByEmail(email);
    doctorRepository.delete(d);
  }

  private String generateUniqueToken(UserType type) {
    int length = tokenIdGenerator.lengthFor(type);
    for (int i = 0; i < 50; i++) {
      String candidate = tokenIdGenerator.generateDigits(length);
      if (!doctorRepository.existsById(candidate)) {
        return candidate;
      }
    }
    throw new IllegalStateException("Não foi possível gerar um token único. Tente novamente.");
  }
}

