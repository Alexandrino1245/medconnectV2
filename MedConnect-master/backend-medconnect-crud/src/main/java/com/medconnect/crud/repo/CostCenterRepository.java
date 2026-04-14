package com.medconnect.crud.repo;

import com.medconnect.crud.domain.CostCenter;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CostCenterRepository extends JpaRepository<CostCenter, Long> {

  List<CostCenter> findByActiveTrue();

  CostCenter findByName(String name);
}