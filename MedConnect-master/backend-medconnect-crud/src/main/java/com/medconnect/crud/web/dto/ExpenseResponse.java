package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Expense.ExpenseCategory;
import java.math.BigDecimal;

public record ExpenseResponse(
    Long id,
    String description,
    ExpenseCategory category,
    BigDecimal value,
    String date,
    String costCenterName
) {}
