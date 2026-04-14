package com.medconnect.crud.service;

import com.medconnect.crud.domain.Secretary;
import com.medconnect.crud.domain.UserType;
import com.medconnect.crud.repo.SecretaryRepository;
import com.medconnect.crud.web.dto.SecretaryCreateRequest;
import com.medconnect.crud.web.dto.SecretaryUpdateRequest;
import com.medconnect.crud.web.error.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SecretaryService {

  private final SecretaryRepository secretaryRepository;
  private final NumericTokenIdGenerator tokenIdGenerator;

  public SecretaryService(
      SecretaryRepository secretaryRepository, NumericTokenIdGenerator tokenIdGenerator) {
    this.secretaryRepository = secretaryRepository;
    this.tokenIdGenerator = tokenIdGenerator;
  }

  @Transactional
  public Secretary create(SecretaryCreateRequest req) {
    if (secretaryRepository.existsByEmailIgnoreCase(req.getEmail())) {
      throw new IllegalArgumentException("Email já cadastrado.");
    }

    String tokenId = generateUniqueToken(UserType.SECRETARIA);
    Secretary s =
        new Secretary(tokenId, req.getFullName(), req.getEmail(), req.getPhone(), req.getDepartment());
    return secretaryRepository.save(s);
  }

  @Transactional(readOnly = true)
  public List<Secretary> list() {
    return secretaryRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Secretary getByEmail(String email) {
    return secretaryRepository
        .findByEmailIgnoreCase(email)
        .orElseThrow(
            () -> new NotFoundException("Secretária não encontrada para o email informado."));
  }

  @Transactional
  public Secretary updateByEmail(String email, SecretaryUpdateRequest req) {
    Secretary s = getByEmail(email);

    if (req.getEmail() != null && !req.getEmail().equalsIgnoreCase(s.getEmail())) {
      if (secretaryRepository.existsByEmailIgnoreCase(req.getEmail())) {
        throw new IllegalArgumentException("Email já cadastrado.");
      }
      s.setEmail(req.getEmail());
    }

    if (req.getFullName() != null) s.setFullName(req.getFullName());
    if (req.getPhone() != null) s.setPhone(req.getPhone());
    if (req.getDepartment() != null) s.setDepartment(req.getDepartment());

    return secretaryRepository.save(s);
  }

  @Transactional
  public void deleteByEmail(String email) {
    Secretary s = getByEmail(email);
    secretaryRepository.delete(s);
  }

  private String generateUniqueToken(UserType type) {
    int length = tokenIdGenerator.lengthFor(type);
    for (int i = 0; i < 50; i++) {
      String candidate = tokenIdGenerator.generateDigits(length);
      if (!secretaryRepository.existsById(candidate)) {
        return candidate;
      }
    }
    throw new IllegalStateException("Não foi possível gerar um token único. Tente novamente.");
  }
}

