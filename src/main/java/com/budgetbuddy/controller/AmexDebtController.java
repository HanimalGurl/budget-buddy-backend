package com.budgetbuddy.controller;

import com.budgetbuddy.entity.AmexDebt;
import com.budgetbuddy.service.AmexDebtService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/amex-debts")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AmexDebtController {
    private final AmexDebtService service;

    @GetMapping
    public ResponseEntity<List<AmexDebt>> getAllAmexDebts() {
        return ResponseEntity.ok(service.getAllAmexDebts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AmexDebt> getAmexDebtById(@PathVariable UUID id) {
        return service.getAmexDebtById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/unpaid")
    public ResponseEntity<List<AmexDebt>> getUnpaidDebts() {
        return ResponseEntity.ok(service.getUnpaidDebts());
    }

    @GetMapping("/paid")
    public ResponseEntity<List<AmexDebt>> getPaidDebts() {
        return ResponseEntity.ok(service.getPaidDebts());
    }

    @GetMapping("/by-due-date")
    public ResponseEntity<List<AmexDebt>> getByDueDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(service.getDebtsByDueDateRange(startDate, endDate));
    }

    @PostMapping
    public ResponseEntity<AmexDebt> createAmexDebt(@RequestBody AmexDebt debt) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAmexDebt(debt));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AmexDebt> updateAmexDebt(
            @PathVariable UUID id,
            @RequestBody AmexDebt debt) {
        return ResponseEntity.ok(service.updateAmexDebt(id, debt));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAmexDebt(@PathVariable UUID id) {
        service.deleteAmexDebt(id);
        return ResponseEntity.noContent().build();
    }
}
