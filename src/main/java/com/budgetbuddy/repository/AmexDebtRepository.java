package com.budgetbuddy.repository;

import com.budgetbuddy.entity.AmexDebt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface AmexDebtRepository extends JpaRepository<AmexDebt, UUID> {
    List<AmexDebt> findByPaid(Boolean paid);
    List<AmexDebt> findByDueDateBetween(LocalDate startDate, LocalDate endDate);
}
