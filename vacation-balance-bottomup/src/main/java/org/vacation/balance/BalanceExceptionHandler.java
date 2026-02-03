package org.vacation.balance;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.vacation.balance.BalanceException;
import org.vacation.balance.ErrorResponse;

@ControllerAdvice
public class BalanceExceptionHandler {

    @ExceptionHandler(BalanceException.class)
    public ResponseEntity<ErrorResponse> handleBalanceException(BalanceException ex) {
        ErrorResponse error = new ErrorResponse("BALANCE_ERROR", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}