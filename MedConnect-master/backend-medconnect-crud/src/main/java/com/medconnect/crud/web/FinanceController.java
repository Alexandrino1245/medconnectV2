package com.medconnect.crud.web;

import com.medconnect.crud.service.CostCenterService;
import com.medconnect.crud.service.ExpenseService;
import com.medconnect.crud.service.PaymentService;
import com.medconnect.crud.service.RevenueService;
import com.medconnect.crud.web.dto.CostCenterCreateRequest;
import com.medconnect.crud.web.dto.CostCenterResponse;
import com.medconnect.crud.web.dto.CostCenterUpdateRequest;
import com.medconnect.crud.web.dto.ExpenseCreateRequest;
import com.medconnect.crud.web.dto.ExpenseResponse;
import com.medconnect.crud.web.dto.ExpenseUpdateRequest;
import com.medconnect.crud.web.dto.PaymentCreateRequest;
import com.medconnect.crud.web.dto.PaymentResponse;
import com.medconnect.crud.web.dto.PaymentUpdateRequest;
import com.medconnect.crud.web.dto.RevenueCreateRequest;
import com.medconnect.crud.web.dto.RevenueResponse;
import com.medconnect.crud.web.dto.RevenueUpdateRequest;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

  private final RevenueService revenueService;
  private final ExpenseService expenseService;
  private final CostCenterService costCenterService;
  private final PaymentService paymentService;

  public FinanceController(RevenueService revenueService, ExpenseService expenseService,
                          CostCenterService costCenterService, PaymentService paymentService) {
    this.revenueService = revenueService;
    this.expenseService = expenseService;
    this.costCenterService = costCenterService;
    this.paymentService = paymentService;
  }

  // Dashboard Summary
  @GetMapping("/summary")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<Map<String, Object>> getSummary() {
    Map<String, Object> summary = new HashMap<>();
    summary.put("totalRevenue", revenueService.getTotalRevenue());
    summary.put("totalExpenses", expenseService.getTotalExpenses());
    summary.put("netIncome", revenueService.getTotalRevenue().subtract(expenseService.getTotalExpenses()));
    summary.put("totalPaidPayments", paymentService.getTotalPaidAmount());
    summary.put("costCenters", costCenterService.findActive());
    return ResponseEntity.ok(summary);
  }

  // Cash Flow Data
  @GetMapping("/cashflow")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<List<Map<String, Object>>> getCashFlow() {
    // Mock data for now - in real implementation, this would query actual data
    List<Map<String, Object>> cashFlow = List.of(
        Map.of("month", "Jan", "receitas", 85000.0, "despesas", 65000.0, "saldo", 20000.0),
        Map.of("month", "Fev", "receitas", 92000.0, "despesas", 72000.0, "saldo", 20000.0),
        Map.of("month", "Mar", "receitas", 87500.0, "despesas", 68000.0, "saldo", 19500.0),
        Map.of("month", "Abr", "receitas", 95000.0, "despesas", 75000.0, "saldo", 20000.0),
        Map.of("month", "Mai", "receitas", 98000.0, "despesas", 78000.0, "saldo", 20000.0),
        Map.of("month", "Jun", "receitas", 102000.0, "despesas", 82000.0, "saldo", 20000.0)
    );
    return ResponseEntity.ok(cashFlow);
  }

  // Revenue Endpoints
  @GetMapping("/revenues")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<List<RevenueResponse>> getRevenues(@RequestParam(required = false) Long costCenterId) {
    List<RevenueResponse> revenues = costCenterId != null
        ? revenueService.findByCostCenter(costCenterId)
        : revenueService.findAll();
    return ResponseEntity.ok(revenues);
  }

  @GetMapping("/revenues/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<RevenueResponse> getRevenue(@PathVariable Long id) {
    return ResponseEntity.ok(revenueService.findById(id));
  }

  @PostMapping("/revenues")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<RevenueResponse> createRevenue(@RequestBody RevenueCreateRequest request) {
    return ResponseEntity.ok(revenueService.create(request));
  }

  @PutMapping("/revenues/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<RevenueResponse> updateRevenue(@PathVariable Long id, @RequestBody RevenueUpdateRequest request) {
    return ResponseEntity.ok(revenueService.update(id, request));
  }

  @DeleteMapping("/revenues/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<Void> deleteRevenue(@PathVariable Long id) {
    revenueService.delete(id);
    return ResponseEntity.noContent().build();
  }

  // Expense Endpoints
  @GetMapping("/expenses")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<List<ExpenseResponse>> getExpenses(@RequestParam(required = false) Long costCenterId) {
    List<ExpenseResponse> expenses = costCenterId != null
        ? expenseService.findByCostCenter(costCenterId)
        : expenseService.findAll();
    return ResponseEntity.ok(expenses);
  }

  @GetMapping("/expenses/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<ExpenseResponse> getExpense(@PathVariable Long id) {
    return ResponseEntity.ok(expenseService.findById(id));
  }

  @PostMapping("/expenses")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<ExpenseResponse> createExpense(@RequestBody ExpenseCreateRequest request) {
    return ResponseEntity.ok(expenseService.create(request));
  }

  @PutMapping("/expenses/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<ExpenseResponse> updateExpense(@PathVariable Long id, @RequestBody ExpenseUpdateRequest request) {
    return ResponseEntity.ok(expenseService.update(id, request));
  }

  @DeleteMapping("/expenses/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
    expenseService.delete(id);
    return ResponseEntity.noContent().build();
  }

  // Cost Center Endpoints
  @GetMapping("/cost-centers")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<List<CostCenterResponse>> getCostCenters(@RequestParam(defaultValue = "false") boolean activeOnly) {
    List<CostCenterResponse> costCenters = activeOnly
        ? costCenterService.findActive()
        : costCenterService.findAll();
    return ResponseEntity.ok(costCenters);
  }

  @GetMapping("/cost-centers/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<CostCenterResponse> getCostCenter(@PathVariable Long id) {
    return ResponseEntity.ok(costCenterService.findById(id));
  }

  @PostMapping("/cost-centers")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<CostCenterResponse> createCostCenter(@RequestBody CostCenterCreateRequest request) {
    return ResponseEntity.ok(costCenterService.create(request));
  }

  @PutMapping("/cost-centers/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<CostCenterResponse> updateCostCenter(@PathVariable Long id, @RequestBody CostCenterUpdateRequest request) {
    return ResponseEntity.ok(costCenterService.update(id, request));
  }

  @DeleteMapping("/cost-centers/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<Void> deleteCostCenter(@PathVariable Long id) {
    costCenterService.delete(id);
    return ResponseEntity.noContent().build();
  }

  // Payment Endpoints
  @GetMapping("/payments")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<List<PaymentResponse>> getPayments(
      @RequestParam(required = false) String patientTokenId,
      @RequestParam(required = false) String status) {
    List<PaymentResponse> payments;
    if (patientTokenId != null) {
      payments = paymentService.findByPatient(patientTokenId);
    } else if (status != null) {
      payments = paymentService.findByStatus(com.medconnect.crud.domain.Payment.PaymentStatus.valueOf(status.toUpperCase()));
    } else {
      payments = paymentService.findAll();
    }
    return ResponseEntity.ok(payments);
  }

  @GetMapping("/payments/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<PaymentResponse> getPayment(@PathVariable Long id) {
    return ResponseEntity.ok(paymentService.findById(id));
  }

  @PostMapping("/payments")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentCreateRequest request) {
    return ResponseEntity.ok(paymentService.create(request));
  }

  @PutMapping("/payments/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<PaymentResponse> updatePayment(@PathVariable Long id, @RequestBody PaymentUpdateRequest request) {
    return ResponseEntity.ok(paymentService.update(id, request));
  }

  @PutMapping("/payments/{id}/confirm")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<PaymentResponse> confirmPayment(@PathVariable Long id) {
    return ResponseEntity.ok(paymentService.confirmPayment(id));
  }

  @DeleteMapping("/payments/{id}")
  @PreAuthorize("hasRole('MANAGER')")
  public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
    paymentService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
