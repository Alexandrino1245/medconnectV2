package com.medconnect.crud.service;

import com.medconnect.crud.domain.Manager;
import com.medconnect.crud.domain.UserType;
import com.medconnect.crud.repo.ManagerRepository;
import com.medconnect.crud.web.dto.ManagerCreateRequest;
import com.medconnect.crud.web.dto.ManagerUpdateRequest;
import com.medconnect.crud.web.error.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ManagerService {

  private final ManagerRepository managerRepository;
  private final NumericTokenIdGenerator tokenIdGenerator;

  public ManagerService(ManagerRepository managerRepository, NumericTokenIdGenerator tokenIdGenerator) {
    this.managerRepository = managerRepository;
    this.tokenIdGenerator = tokenIdGenerator;
  }

  @Transactional
  public Manager create(ManagerCreateRequest req) {
    if (managerRepository.existsByEmailIgnoreCase(req.getEmail())) {
      throw new IllegalArgumentException("Email já cadastrado.");
    }
    String tokenId = generateUniqueToken(UserType.GESTOR);
    Manager m = new Manager(tokenId, req.getFullName(), req.getEmail(), req.getPhone());
    return managerRepository.save(m);
  }

  @Transactional(readOnly = true)
  public List<Manager> list() {
    return managerRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Manager getByEmail(String email) {
    return managerRepository
        .findByEmailIgnoreCase(email)
        .orElseThrow(() -> new NotFoundException("Gestor não encontrado para o email informado."));
  }

  @Transactional
  public Manager updateByEmail(String email, ManagerUpdateRequest req) {
    Manager m = getByEmail(email);
    if (req.getEmail() != null && !req.getEmail().equalsIgnoreCase(m.getEmail())) {
      if (managerRepository.existsByEmailIgnoreCase(req.getEmail())) {
        throw new IllegalArgumentException("Email já cadastrado.");
      }
      m.setEmail(req.getEmail());
    }
    if (req.getFullName() != null) m.setFullName(req.getFullName());
    if (req.getPhone() != null) m.setPhone(req.getPhone());
    return managerRepository.save(m);
  }

  @Transactional
  public void deleteByEmail(String email) {
    Manager m = getByEmail(email);
    managerRepository.delete(m);
  }

  private String generateUniqueToken(UserType type) {
    int length = tokenIdGenerator.lengthFor(type);
    for (int i = 0; i < 50; i++) {
      String candidate = tokenIdGenerator.generateDigits(length);
      if (!managerRepository.existsById(candidate)) {
        return candidate;
      }
    }
    throw new IllegalStateException("Não foi possível gerar um token único. Tente novamente.");
  }
}
