package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Payment.PaymentMethod;
import com.medconnect.crud.domain.Payment.PaymentStatus;
import java.math.BigDecimal;

public record PaymentUpdateRequest(
    PaymentMethod paymentMethod,
    BigDecimal value,
    PaymentStatus status,
    String notes
) {}
