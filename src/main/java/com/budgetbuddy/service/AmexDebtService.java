package com.budgetbuddy.service;

import com.budgetbuddy.entity.AmexDebt;
import com.budgetbuddy.repository.AmexDebtRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AmexDebtService {
    private final AmexDebtRepository repository;

    public List<AmexDebt> getAllAmexDebts() {
        return repository.findAll();
    }

    public Optional<AmexDebt> getAmexDebtById(UUID id) {
        return repository.findById(id);
    }

    public List<AmexDebt> getUnpaidDebts() {
        return repository.findByPaid(false);
    }

    public List<AmexDebt> getPaidDebts() {
        return repository.findByPaid(true);
    }

    public List<AmexDebt> getDebtsByDueDateRange(LocalDate startDate, LocalDate endDate) {
        return repository.findByDueDateBetween(startDate, endDate);
    }

    public AmexDebt createAmexDebt(AmexDebt debt) {
        return repository.save(debt);
    }

    public AmexDebt updateAmexDebt(UUID id, AmexDebt debt) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setStatementDate(debt.getStatementDate());
                    existing.setDueDate(debt.getDueDate());
                    existing.setAmount(debt.getAmount());
                    existing.setCurrentMonthPortion(debt.getCurrentMonthPortion());
                    existing.setNextMonthPortion(debt.getNextMonthPortion());
                    existing.setPaid(debt.getPaid());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Amex Debt not found"));
    }

    public void deleteAmexDebt(UUID id) {
        repository.deleteById(id);
    }
}
