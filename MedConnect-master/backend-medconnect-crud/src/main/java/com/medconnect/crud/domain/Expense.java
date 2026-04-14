package com.medconnect.crud.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expense {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "description", nullable = false, length = 255)
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(name = "category", nullable = false, length = 50)
  private ExpenseCategory category;

  @Column(name = "amount", nullable = false, precision = 10, scale = 2)
  private BigDecimal value;

  @Column(name = "date", nullable = false)
  private LocalDateTime date;

  @ManyToOne
  @JoinColumn(name = "cost_center_id", nullable = false)
  private CostCenter costCenter;

  protected Expense() {}

  public Expense(String description, ExpenseCategory category, BigDecimal value, CostCenter costCenter) {
    this.description = description;
    this.category = category;
    this.value = value;
    this.date = LocalDateTime.now();
    this.costCenter = costCenter;
  }

  // Getters and setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public ExpenseCategory getCategory() {
    return category;
  }

  public void setCategory(ExpenseCategory category) {
    this.category = category;
  }

  public BigDecimal getValue() {
    return value;
  }

  public void setValue(BigDecimal value) {
    this.value = value;
  }

  public LocalDateTime getDate() {
    return date;
  }

  public void setDate(LocalDateTime date) {
    this.date = date;
  }

  public CostCenter getCostCenter() {
    return costCenter;
  }

  public void setCostCenter(CostCenter costCenter) {
    this.costCenter = costCenter;
  }

  public enum ExpenseCategory {
    PESSOAL, INFRAESTRUTURA, SUPRIMENTOS, MARKETING
  }
}