package com.budgetbuddy.service;

import com.budgetbuddy.entity.Transaction;
import com.budgetbuddy.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository repository;

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public Optional<Transaction> getTransactionById(UUID id) {
        return repository.findById(id);
    }

    public List<Transaction> getTransactionsByDateRange(LocalDate startDate, LocalDate endDate) {
        return repository.findByDateBetween(startDate, endDate);
    }

    public List<Transaction> getTransactionsByType(String type) {
        return repository.findByType(type);
    }

    public List<Transaction> getTransactionsByCategory(String category) {
        return repository.findByCategory(category);
    }

    public Transaction createTransaction(Transaction transaction) {
        return repository.save(transaction);
    }

    public Transaction updateTransaction(UUID id, Transaction transaction) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setDate(transaction.getDate());
                    existing.setDescription(transaction.getDescription());
                    existing.setAmount(transaction.getAmount());
                    existing.setCategory(transaction.getCategory());
                    existing.setType(transaction.getType());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    public void deleteTransaction(UUID id) {
        repository.deleteById(id);
    }
}
