package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Expense;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

  List<Expense> findByCostCenterId(Long costCenterId);

  @Query("SELECT e FROM Expense e WHERE e.date BETWEEN :startDate AND :endDate")
  List<Expense> findByDateRange(@Param("startDate") LocalDateTime startDate,
                               @Param("endDate") LocalDateTime endDate);

  @Query("SELECT SUM(e.value) FROM Expense e WHERE e.costCenter.id = :costCenterId")
  Double getTotalByCostCenter(@Param("costCenterId") Long costCenterId);
}