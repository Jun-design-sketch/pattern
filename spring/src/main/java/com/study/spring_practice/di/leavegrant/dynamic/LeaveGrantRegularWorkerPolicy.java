package com.study.spring_practice.di.leavegrant.dynamic;

import org.springframework.stereotype.Component;

@Component(value="REGULAR_WORKER")
public class LeaveGrantRegularWorkerPolicy implements ILeaveGrantPolicy{
    @Override
    public int calculateGrantDays(int yearOfService) {
        if(yearOfService <= 0) {
            throw new IllegalArgumentException();
        } else {
            return Integer.min(yearOfService + 9, 20);
        }
    }
}
