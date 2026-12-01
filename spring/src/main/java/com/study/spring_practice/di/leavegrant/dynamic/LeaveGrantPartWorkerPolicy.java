package com.study.spring_practice.di.leavegrant.dynamic;

import org.springframework.boot.context.properties.bind.Name;
import org.springframework.stereotype.Component;

@Component(value="PART_WORKER")
public class LeaveGrantPartWorkerPolicy implements ILeaveGrantPolicy{
    private final int PART_WORKER_GRANT_DAYS = 5;

    @Override
    public int calculateGrantDays(int yearOfService) {
        if(yearOfService <= 0) {
            throw new IllegalArgumentException();
        } else {
            return PART_WORKER_GRANT_DAYS;
        }
    }
}
