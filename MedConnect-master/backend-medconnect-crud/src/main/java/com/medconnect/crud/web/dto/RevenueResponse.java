package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Revenue.RevenueCategory;
import java.math.BigDecimal;

public record RevenueResponse(
    Long id,
    String description,
    RevenueCategory category,
    BigDecimal value,
    String date,
    String costCenterName
) {}
