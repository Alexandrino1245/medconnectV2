package com.medconnect.crud.web.dto;

public record CostCenterResponse(
    Long id,
    String name,
    String description,
    Boolean active
) {}
