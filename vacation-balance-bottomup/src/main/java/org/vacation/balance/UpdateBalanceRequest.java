package org.vacation.balance;

public class UpdateBalanceRequest {

    private int daysToAdd;
    private String reason;

    public UpdateBalanceRequest() {}

    public int getDaysToAdd() { return daysToAdd; }
    public void setDaysToAdd(int daysToAdd) { this.daysToAdd = daysToAdd; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}