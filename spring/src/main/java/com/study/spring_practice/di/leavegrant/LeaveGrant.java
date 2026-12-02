package com.study.spring_practice.di.leavegrant;

import java.time.LocalDate;

public class LeaveGrant {
    private final String userId;
    private final String leaveGrantId;
    private final LocalDate validFrom;
    private final LocalDate validTo;
    private final int grantDays;
    private int leftDays;

    public LeaveGrant(String userId, String leaveGrantId, LocalDate validFrom, LocalDate validTo, int grantDays) {
        this.userId = userId;
        this.leaveGrantId = leaveGrantId;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.grantDays = grantDays;
        this.leftDays = grantDays;
    }

    public String getUserId() {
        return userId;
    }

    public String getLeaveGrantId() {
        return leaveGrantId;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public int getGrantDays() {
        return grantDays;
    }

    public int getLeftDays() {
        return leftDays;
    }

    public void setLeftDays(int leftDays) {
        this.leftDays = leftDays;
    }
}
