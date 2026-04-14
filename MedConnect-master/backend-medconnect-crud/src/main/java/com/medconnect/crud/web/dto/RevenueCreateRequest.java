package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Revenue.RevenueCategory;
import java.math.BigDecimal;

public record RevenueCreateRequest(
    String description,
    RevenueCategory category,
    BigDecimal value,
    Long costCenterId
) {}
