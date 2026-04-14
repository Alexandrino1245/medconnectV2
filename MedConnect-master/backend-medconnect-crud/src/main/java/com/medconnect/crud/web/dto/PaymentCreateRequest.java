package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Payment.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentCreateRequest(
    String patientTokenId,
    String doctorName,
    LocalDateTime appointmentDate,
    String serviceType,
    PaymentMethod paymentMethod,
    BigDecimal value,
    String notes
) {}
