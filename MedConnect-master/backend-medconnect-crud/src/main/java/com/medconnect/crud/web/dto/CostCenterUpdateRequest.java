package com.medconnect.crud.web.dto;

public record CostCenterUpdateRequest(
    String name,
    String description,
    Boolean active
) {}
