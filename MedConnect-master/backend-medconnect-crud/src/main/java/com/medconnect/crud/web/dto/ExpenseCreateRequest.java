package com.medconnect.crud.web.dto;

import com.medconnect.crud.domain.Expense.ExpenseCategory;
import java.math.BigDecimal;

public record ExpenseCreateRequest(
    String description,
    ExpenseCategory category,
    BigDecimal value,
    Long costCenterId
) {}
