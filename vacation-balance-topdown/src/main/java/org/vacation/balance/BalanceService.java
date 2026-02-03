package org.vacation.balance;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

    @Operation(
            summary = "Pobierz saldo urlopowe",
            description = "Pobiera saldo urlopowe pracownika na podstawie ID",
            responses = {
                    @ApiResponse(responseCode = "200",
                            description = "OK",
                            content = {@Content(mediaType = "application/json",
                                    schema = @Schema(implementation = BalanceResponse.class))}),
                    @ApiResponse(responseCode = "400",
                            description = "Bad Request",
                            content = {@Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class))})
            }
    )
    @GetMapping("/balance/{employeeId}")
    public ResponseEntity<?> getBalance(@PathVariable String employeeId) {

        System.out.println("=== REST TOP-DOWN: GET /balance/" + employeeId);

        BalanceResponse balance = storage.get(employeeId);

        if (balance == null) {
            return ResponseEntity.badRequest().body(
                    new ErrorResponse("NOT_FOUND", "Pracownik " + employeeId + " nie istnieje")
            );
        }

        return ResponseEntity.ok(balance);
    }

    @Operation(
            summary = "Aktualizuj saldo urlopowe",
            description = "Dodaje lub odejmuje dni urlopowe",
            responses = {
                    @ApiResponse(responseCode = "200",
                            description = "OK",
                            content = {@Content(mediaType = "application/json",
                                    schema = @Schema(implementation = BalanceResponse.class))}),
                    @ApiResponse(responseCode = "400",
                            description = "Bad Request",
                            content = {@Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class))})
            }
    )
    @PostMapping("/balance/{employeeId}/update")
    public ResponseEntity<?> updateBalance(
            @PathVariable String employeeId,
            @RequestBody UpdateBalanceRequest request) {

        System.out.println("=== REST TOP-DOWN: POST /balance/" + employeeId + "/update");
        System.out.println("Dodaj dni: " + request.getDaysToAdd() + " | Powód: " + request.getReason());

        BalanceResponse balance = storage.get(employeeId);

        if (balance == null) {
            return ResponseEntity.badRequest().body(
                    new ErrorResponse("NOT_FOUND", "Pracownik " + employeeId + " nie istnieje")
            );
        }

        int newTotal = balance.getTotalDays() + request.getDaysToAdd();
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