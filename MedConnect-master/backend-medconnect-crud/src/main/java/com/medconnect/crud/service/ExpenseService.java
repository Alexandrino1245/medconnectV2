package com.medconnect.crud.service;

import com.medconnect.crud.domain.CostCenter;
import com.medconnect.crud.domain.Expense;
import com.medconnect.crud.repo.CostCenterRepository;
import com.medconnect.crud.repo.ExpenseRepository;
import com.medconnect.crud.web.dto.ExpenseCreateRequest;
import com.medconnect.crud.web.dto.ExpenseResponse;
import com.medconnect.crud.web.dto.ExpenseUpdateRequest;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ExpenseService {

  private final ExpenseRepository expenseRepository;
  private final CostCenterRepository costCenterRepository;

  public ExpenseService(ExpenseRepository expenseRepository, CostCenterRepository costCenterRepository) {
    this.expenseRepository = expenseRepository;
    this.costCenterRepository = costCenterRepository;
  }

  public List<ExpenseResponse> findAll() {
    return expenseRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public List<ExpenseResponse> findByCostCenter(Long costCenterId) {
    return expenseRepository.findByCostCenterId(costCenterId).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public ExpenseResponse findById(Long id) {
    Expense expense = expenseRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Expense not found"));
    return toResponse(expense);
  }

  public ExpenseResponse create(ExpenseCreateRequest request) {
    CostCenter costCenter = costCenterRepository.findById(request.costCenterId())
        .orElseThrow(() -> new RuntimeException("Cost center not found"));

    Expense expense = new Expense(
        request.description(),
        request.category(),
        request.value(),
        costCenter
    );

    expense = expenseRepository.save(expense);
    return toResponse(expense);
  }

  public ExpenseResponse update(Long id, ExpenseUpdateRequest request) {
    Expense expense = expenseRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Expense not found"));

    CostCenter costCenter = costCenterRepository.findById(request.costCenterId())
        .orElseThrow(() -> new RuntimeException("Cost center not found"));

    expense.setDescription(request.description());
    expense.setCategory(request.category());
    expense.setValue(request.value());
    expense.setCostCenter(costCenter);

    expense = expenseRepository.save(expense);
    return toResponse(expense);
  }

  public void delete(Long id) {
    if (!expenseRepository.existsById(id)) {
      throw new RuntimeException("Expense not found");
    }
    expenseRepository.deleteById(id);
  }

  public BigDecimal getTotalExpenses() {
    Double total = expenseRepository.findAll().stream()
        .mapToDouble(e -> e.getValue().doubleValue())
        .sum();
    return BigDecimal.valueOf(total);
  }

  public BigDecimal getTotalExpensesByCostCenter(Long costCenterId) {
    Double total = expenseRepository.getTotalByCostCenter(costCenterId);
    return total != null ? BigDecimal.valueOf(total) : BigDecimal.ZERO;
  }

  private ExpenseResponse toResponse(Expense expense) {
    return new ExpenseResponse(
        expense.getId(),
        expense.getDescription(),
        expense.getCategory(),
        expense.getValue(),
        expense.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
        expense.getCostCenter().getName()
    );
  }
}