package com.study.spring_practice.di.leaveconsumption;

import java.time.LocalDate;

public class LeaveConsumption {
    private final String userId;
    private final LocalDate consumedDate;
    private final int daysUsed;
    private final LocalDate usedFrom;
    private final LocalDate usedTo;

    public LeaveConsumption(String userId, LocalDate consumedDate, int daysUsed, LocalDate usedFrom, LocalDate usedTo) {
        if(!usedTo.isAfter(usedFrom) && !usedTo.isEqual(usedFrom)) {
            throw new IllegalArgumentException();
        }
        if(daysUsed <= 0) {
            throw new IllegalArgumentException();
        }

        this.userId = userId;
        this.consumedDate = consumedDate;
        this.daysUsed = daysUsed;
        this.usedFrom = usedFrom;
        this.usedTo = usedTo;
    }

    public String getUserId() {
        return userId;
    }

    public LocalDate getConsumedDate() {
        return consumedDate;
    }

    public int getDaysUsed() {
        return daysUsed;
    }

    public LocalDate getUsedFrom() {
        return usedFrom;
    }

    public LocalDate getUsedTo() {
        return usedTo;
    }
}
