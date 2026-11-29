package com.study.spring_practice.di.leavegrant.Strategy;

import org.springframework.stereotype.Component;

@Component
public class LeaveGrantPartWorkerStrategy implements LeaveGrantStrategy {
    @Override
    public int calculate(int workYears) {
        int grantDays;

        if(workYears >= 1 && workYears < 3) {
            grantDays = 5;
        }else if(workYears >= 3) {
            grantDays = 8;
        }else {
            throw new IllegalArgumentException();
        }

        return grantDays;
    }
}
