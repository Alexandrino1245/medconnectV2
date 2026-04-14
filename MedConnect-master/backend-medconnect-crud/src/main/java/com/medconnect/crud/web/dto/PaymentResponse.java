package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Payment.PaymentMethod;
import com.medconnect.crud.domain.Payment.PaymentStatus;
import java.math.BigDecimal;

public record PaymentResponse(
    Long id,
    String patientName,
    String doctorName,
    String appointmentDate,
    String serviceType,
    PaymentMethod paymentMethod,
    BigDecimal value,
    PaymentStatus status,
    String notes,
    String createdAt
) {}
