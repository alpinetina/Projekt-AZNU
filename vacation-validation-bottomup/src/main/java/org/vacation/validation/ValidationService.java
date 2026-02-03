package org.vacation.validation;

import org.springframework.stereotype.Service;

import javax.jws.WebService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@WebService
@Service
public class ValidationService {

    public VacationValidationResponse validateVacation(VacationValidationRequest request) {

        System.out.println("=== SOAP BOTTOM-UP: Walidacja ===");
        System.out.println("Pracownik: " + request.getEmployeeId());

        List<String> errors = new ArrayList<>();
        VacationValidationResponse response = new VacationValidationResponse();

        LocalDate start = LocalDate.parse(request.getStartDate());
        LocalDate end = LocalDate.parse(request.getEndDate());
        LocalDate today = LocalDate.now();

        if (start.isBefore(today)) {
            errors.add("Data rozpoczęcia w przeszłości");
        }

        if (end.isBefore(start) || end.isEqual(start)) {
            errors.add("Data końca musi być po dacie startu");
        }

        long days = ChronoUnit.DAYS.between(start, end) + 1;

        if (days > 30) {
            errors.add("Urlop max 30 dni (żądano: " + days + ")");
        }

        if (request.getVacationType() == null || request.getVacationType().trim().isEmpty()) {
            errors.add("Typ urlopu wymagany");
        }

        response.setValid(errors.isEmpty());
        response.setErrorMessages(errors);
        response.setValidatedDays((int) days);

        System.out.println("Wynik: " + (errors.isEmpty() ? "VALID" : "INVALID"));
        return response;
    }
}