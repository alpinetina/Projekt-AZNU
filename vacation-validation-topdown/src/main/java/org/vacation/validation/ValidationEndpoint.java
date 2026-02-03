package org.vacation.validation;

import org.springframework.stereotype.Service;
import org.vacation.validation.*;
import javax.jws.WebService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;

@WebService(
        serviceName = "VacationValidationService",
        portName = "VacationValidationPort",
        targetNamespace = "http://vacation.org/validation",
        endpointInterface = "org.vacation.validation.VacationValidationPortType"
)
@Service
public class ValidationEndpoint implements VacationValidationPortType {

    @Override
    public VacationValidationResponse validateVacation(
            VacationValidationRequest request) throws ValidationFaultMsg {

        System.out.println("=== SOAP TOP-DOWN: Walidacja ===");
        System.out.println("Pracownik: " + request.getEmployeeId());

        VacationValidationResponse response = new VacationValidationResponse();
        List<String> errors = response.getErrorMessages();

        LocalDate start = toLocalDate(request.getStartDate());
        LocalDate end = toLocalDate(request.getEndDate());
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

        response.setIsValid(errors.isEmpty());
        response.setValidatedDays((int) days);

        if (days > 60) {
            ValidationFault faultInfo = new ValidationFault();
            faultInfo.setFaultCode("CRITICAL_ERROR");
            faultInfo.setFaultMessage("Przekroczono limit 60 dni");
            throw new ValidationFaultMsg("Validation failed", faultInfo);
        }

        System.out.println("Wynik: " + (errors.isEmpty() ? "VALID" : "INVALID"));
        return response;
    }

    private LocalDate toLocalDate(XMLGregorianCalendar cal) {
        return LocalDate.of(cal.getYear(), cal.getMonth(), cal.getDay());
    }
}