package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Payment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

  List<Payment> findByPatientTokenId(String patientTokenId);

  List<Payment> findByStatus(Payment.PaymentStatus status);

  @Query("SELECT p FROM Payment p WHERE p.patient.tokenId = :patientTokenId AND p.status = :status")
  List<Payment> findByPatientAndStatus(@Param("patientTokenId") String patientTokenId,
                                      @Param("status") Payment.PaymentStatus status);

  @Query("SELECT SUM(p.value) FROM Payment p WHERE p.status = 'PAGO'")
  Double getTotalPaidAmount();
}