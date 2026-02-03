package org.vacation.balance;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vacation.balance.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class BalanceService {

    private Map<String, BalanceResponse> storage = new HashMap<>();

    public BalanceService() {
        storage.put("EMP001", new BalanceResponse("EMP001", "Jan Kowalski", 26, 10, 16));
        storage.put("EMP002", new BalanceResponse("EMP002", "Anna Nowak", 26, 5, 21));
        storage.put("EMP003", new BalanceResponse("EMP003", "Piotr Wiśniewski", 20, 15, 5));
    }

    @GetMapping("/balance/{employeeId}")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable String employeeId) {

        System.out.println("=== REST BOTTOM-UP: GET /balance/" + employeeId);

        BalanceResponse balance = storage.get(employeeId);

        if (balance == null) {
            throw new BalanceException("Pracownik " + employeeId + " nie istnieje");
        }

        return ResponseEntity.ok(balance);
    }

    @PostMapping("/balance/{employeeId}/update")
    public ResponseEntity<BalanceResponse> updateBalance(
            @PathVariable String employeeId,
            @RequestBody UpdateBalanceRequest request) {

        System.out.println("=== REST BOTTOM-UP: POST /balance/" + employeeId + "/update");
        System.out.println("Dodaj dni: " + request.getDaysToAdd());
        System.out.println("Powód: " + request.getReason());

        BalanceResponse balance = storage.get(employeeId);

        if (balance == null) {
            throw new BalanceException("Pracownik " + employeeId + " nie istnieje");
        }

        int newTotal = balance.getTotalDays() + request.getDaysToAdd();
        if (newTotal < 0) {
            throw new BalanceException("Niewystarczająca liczba dni urlopowych");
        }

        int newRemaining = newTotal - balance.getUsedDays();

        BalanceResponse updated = new BalanceResponse(
                balance.getEmployeeId(),
                balance.getEmployeeName(),
                newTotal,
                balance.getUsedDays(),
                newRemaining
        );

        storage.put(employeeId, updated);

        return ResponseEntity.ok(updated);
    }
}