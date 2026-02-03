package org.vacation.validation;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "VacationValidationRequest")
@XmlAccessorType(XmlAccessType.FIELD)
public class VacationValidationRequest {

    @XmlElement(required = true)
    private String employeeId;

    @XmlElement(required = true)
    private String startDate;

    @XmlElement(required = true)
    private String endDate;

    @XmlElement(required = true)
    private String vacationType;

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getVacationType() { return vacationType; }
    public void setVacationType(String vacationType) { this.vacationType = vacationType; }
}