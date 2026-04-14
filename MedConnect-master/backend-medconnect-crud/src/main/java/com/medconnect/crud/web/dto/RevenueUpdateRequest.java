package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Revenue.RevenueCategory;
import java.math.BigDecimal;

public record RevenueUpdateRequest(
    String description,
    RevenueCategory category,
    BigDecimal value,
    Long costCenterId
) {}
