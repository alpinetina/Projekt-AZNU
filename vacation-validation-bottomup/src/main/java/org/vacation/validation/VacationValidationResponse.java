package org.vacation.validation;

import javax.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "VacationValidationResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class VacationValidationResponse {

    @XmlElement(required = true)
    private boolean isValid;

    @XmlElement(name = "errorMessage")
    private List<String> errorMessages = new ArrayList<>();

    @XmlElement(required = true)
    private int validatedDays;

    public boolean isValid() { return isValid; }
    public void setValid(boolean valid) { isValid = valid; }

    public List<String> getErrorMessages() { return errorMessages; }
    public void setErrorMessages(List<String> errorMessages) { this.errorMessages = errorMessages; }

    public int getValidatedDays() { return validatedDays; }
    public void setValidatedDays(int validatedDays) { this.validatedDays = validatedDays; }
}