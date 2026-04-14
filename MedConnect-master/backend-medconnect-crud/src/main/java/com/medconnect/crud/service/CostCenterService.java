package com.medconnect.crud.service;

import com.medconnect.crud.domain.CostCenter;
import com.medconnect.crud.repo.CostCenterRepository;
import com.medconnect.crud.web.dto.CostCenterCreateRequest;
import com.medconnect.crud.web.dto.CostCenterResponse;
import com.medconnect.crud.web.dto.CostCenterUpdateRequest;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CostCenterService {

  private final CostCenterRepository costCenterRepository;

  public CostCenterService(CostCenterRepository costCenterRepository) {
    this.costCenterRepository = costCenterRepository;
  }

  public List<CostCenterResponse> findAll() {
    return costCenterRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public List<CostCenterResponse> findActive() {
    return costCenterRepository.findByActiveTrue().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public CostCenterResponse findById(Long id) {
    CostCenter costCenter = costCenterRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Cost center not found"));
    return toResponse(costCenter);
  }

  public CostCenterResponse create(CostCenterCreateRequest request) {
    if (costCenterRepository.findByName(request.name()) != null) {
      throw new RuntimeException("Cost center with this name already exists");
    }

    CostCenter costCenter = new CostCenter(request.name(), request.description());
    costCenter = costCenterRepository.save(costCenter);
    return toResponse(costCenter);
  }

  public CostCenterResponse update(Long id, CostCenterUpdateRequest request) {
    CostCenter costCenter = costCenterRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Cost center not found"));

    CostCenter existingByName = costCenterRepository.findByName(request.name());
    if (existingByName != null && !existingByName.getId().equals(id)) {
      throw new RuntimeException("Cost center with this name already exists");
    }

    costCenter.setName(request.name());
    costCenter.setDescription(request.description());
    costCenter.setActive(request.active());

    costCenter = costCenterRepository.save(costCenter);
    return toResponse(costCenter);
  }

  public void delete(Long id) {
    if (!costCenterRepository.existsById(id)) {
      throw new RuntimeException("Cost center not found");
    }
    costCenterRepository.deleteById(id);
  }

  private CostCenterResponse toResponse(CostCenter costCenter) {
    return new CostCenterResponse(
        costCenter.getId(),
        costCenter.getName(),
        costCenter.getDescription(),
        costCenter.getActive()
    );
  }
}