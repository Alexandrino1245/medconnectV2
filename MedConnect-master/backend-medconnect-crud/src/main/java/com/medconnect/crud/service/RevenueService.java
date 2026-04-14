package com.medconnect.crud.service;

import com.medconnect.crud.domain.CostCenter;
import com.medconnect.crud.domain.Revenue;
import com.medconnect.crud.repo.CostCenterRepository;
import com.medconnect.crud.repo.RevenueRepository;
import com.medconnect.crud.web.dto.RevenueCreateRequest;
import com.medconnect.crud.web.dto.RevenueResponse;
import com.medconnect.crud.web.dto.RevenueUpdateRequest;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RevenueService {

  private final RevenueRepository revenueRepository;
  private final CostCenterRepository costCenterRepository;

  public RevenueService(RevenueRepository revenueRepository, CostCenterRepository costCenterRepository) {
    this.revenueRepository = revenueRepository;
    this.costCenterRepository = costCenterRepository;
  }

  public List<RevenueResponse> findAll() {
    return revenueRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public List<RevenueResponse> findByCostCenter(Long costCenterId) {
    return revenueRepository.findByCostCenterId(costCenterId).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public RevenueResponse findById(Long id) {
    Revenue revenue = revenueRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Revenue not found"));
    return toResponse(revenue);
  }

  public RevenueResponse create(RevenueCreateRequest request) {
    CostCenter costCenter = costCenterRepository.findById(request.costCenterId())
        .orElseThrow(() -> new RuntimeException("Cost center not found"));

    Revenue revenue = new Revenue(
        request.description(),
        request.category(),
        request.value(),
        costCenter
    );

    revenue = revenueRepository.save(revenue);
    return toResponse(revenue);
  }

  public RevenueResponse update(Long id, RevenueUpdateRequest request) {
    Revenue revenue = revenueRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Revenue not found"));

    CostCenter costCenter = costCenterRepository.findById(request.costCenterId())
        .orElseThrow(() -> new RuntimeException("Cost center not found"));

    revenue.setDescription(request.description());
    revenue.setCategory(request.category());
    revenue.setValue(request.value());
    revenue.setCostCenter(costCenter);

    revenue = revenueRepository.save(revenue);
    return toResponse(revenue);
  }

  public void delete(Long id) {
    if (!revenueRepository.existsById(id)) {
      throw new RuntimeException("Revenue not found");
    }
    revenueRepository.deleteById(id);
  }

  public BigDecimal getTotalRevenue() {
    Double total = revenueRepository.findAll().stream()
        .mapToDouble(r -> r.getValue().doubleValue())
        .sum();
    return BigDecimal.valueOf(total);
  }

  public BigDecimal getTotalRevenueByCostCenter(Long costCenterId) {
    Double total = revenueRepository.getTotalByCostCenter(costCenterId);
    return total != null ? BigDecimal.valueOf(total) : BigDecimal.ZERO;
  }

  private RevenueResponse toResponse(Revenue revenue) {
    return new RevenueResponse(
        revenue.getId(),
        revenue.getDescription(),
        revenue.getCategory(),
        revenue.getValue(),
        revenue.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
        revenue.getCostCenter().getName()
    );
  }
}