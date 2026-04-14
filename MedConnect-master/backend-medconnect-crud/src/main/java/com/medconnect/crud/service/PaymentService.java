package com.medconnect.crud.service;

import com.medconnect.crud.domain.Patient;
import com.medconnect.crud.domain.Payment;
import com.medconnect.crud.domain.Payment.PaymentMethod;
import com.medconnect.crud.domain.Payment.PaymentStatus;
import com.medconnect.crud.repo.PatientRepository;
import com.medconnect.crud.repo.PaymentRepository;
import com.medconnect.crud.web.dto.PaymentCreateRequest;
import com.medconnect.crud.web.dto.PaymentResponse;
import com.medconnect.crud.web.dto.PaymentUpdateRequest;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentService {

  private final PaymentRepository paymentRepository;
  private final PatientRepository patientRepository;

  public PaymentService(PaymentRepository paymentRepository, PatientRepository patientRepository) {
    this.paymentRepository = paymentRepository;
    this.patientRepository = patientRepository;
  }

  public List<PaymentResponse> findAll() {
    return paymentRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public List<PaymentResponse> findByPatient(String patientTokenId) {
    return paymentRepository.findByPatientTokenId(patientTokenId).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public List<PaymentResponse> findByStatus(PaymentStatus status) {
    return paymentRepository.findByStatus(status).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  public PaymentResponse findById(Long id) {
    Payment payment = paymentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Payment not found"));
    return toResponse(payment);
  }

  public PaymentResponse create(PaymentCreateRequest request) {
    Patient patient = patientRepository.findById(request.patientTokenId())
        .orElseThrow(() -> new RuntimeException("Patient not found"));

    Payment payment = new Payment(
        patient,
        request.doctorName(),
        request.appointmentDate(),
        request.serviceType(),
        request.paymentMethod(),
        request.value()
    );

    if (request.notes() != null) {
      payment.setNotes(request.notes());
    }

    payment = paymentRepository.save(payment);
    return toResponse(payment);
  }

  public PaymentResponse update(Long id, PaymentUpdateRequest request) {
    Payment payment = paymentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Payment not found"));

    payment.setPaymentMethod(request.paymentMethod());
    payment.setValue(request.value());
    payment.setStatus(request.status());
    payment.setNotes(request.notes());

    payment = paymentRepository.save(payment);
    return toResponse(payment);
  }

  public void delete(Long id) {
    if (!paymentRepository.existsById(id)) {
      throw new RuntimeException("Payment not found");
    }
    paymentRepository.deleteById(id);
  }

  public PaymentResponse confirmPayment(Long id) {
    Payment payment = paymentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Payment not found"));

    payment.setStatus(PaymentStatus.PAGO);
    payment = paymentRepository.save(payment);
    return toResponse(payment);
  }

  public BigDecimal getTotalPaidAmount() {
    Double total = paymentRepository.getTotalPaidAmount();
    return total != null ? BigDecimal.valueOf(total) : BigDecimal.ZERO;
  }

  private PaymentResponse toResponse(Payment payment) {
    return new PaymentResponse(
        payment.getId(),
        payment.getPatient().getFullName(),
        payment.getDoctorName(),
        payment.getAppointmentDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
        payment.getServiceType(),
        payment.getPaymentMethod(),
        payment.getValue(),
        payment.getStatus(),
        payment.getNotes(),
        payment.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
    );
  }
}