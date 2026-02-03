package org.vacation.balance;

public class BalanceResponse {

    private String employeeId;
    private String employeeName;
    private int totalDays;
    private int usedDays;
    private int remainingDays;

    public BalanceResponse() {}

    public BalanceResponse(String employeeId, String employeeName,
                           int totalDays, int usedDays, int remainingDays) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.totalDays = totalDays;
        this.usedDays = usedDays;
        this.remainingDays = remainingDays;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public int getTotalDays() { return totalDays; }
    public void setTotalDays(int totalDays) { this.totalDays = totalDays; }

    public int getUsedDays() { return usedDays; }
    public void setUsedDays(int usedDays) { this.usedDays = usedDays; }

    public int getRemainingDays() { return remainingDays; }
    public void setRemainingDays(int remainingDays) { this.remainingDays = remainingDays; }
}