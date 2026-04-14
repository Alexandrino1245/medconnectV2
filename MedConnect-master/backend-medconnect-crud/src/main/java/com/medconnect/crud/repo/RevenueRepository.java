package com.medconnect.crud.repo;

import com.medconnect.crud.domain.Revenue;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RevenueRepository extends JpaRepository<Revenue, Long> {

  List<Revenue> findByCostCenterId(Long costCenterId);

  @Query("SELECT r FROM Revenue r WHERE r.date BETWEEN :startDate AND :endDate")
  List<Revenue> findByDateRange(@Param("startDate") LocalDateTime startDate,
                               @Param("endDate") LocalDateTime endDate);

  @Query("SELECT SUM(r.value) FROM Revenue r WHERE r.costCenter.id = :costCenterId")
  Double getTotalByCostCenter(@Param("costCenterId") Long costCenterId);
}