package com.study.spring_practice.di.leavegrant.dynamic;

import com.study.spring_practice.di.leavegrant.Repository.LeaveGrantRepository;
import com.study.spring_practice.di.leavegrant.Strategy.LeaveGrantStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class LeaveGrantDynamicService {
    private final Map<String, ILeaveGrantPolicy> leaveGrantStrategyDynamicMap;

    public LeaveGrantDynamicService(
            Map<String, ILeaveGrantPolicy> leaveGrantStrategyDynamicMap
    ) {
        this.leaveGrantStrategyDynamicMap = leaveGrantStrategyDynamicMap;
    }

    public int leaveGrantCalculate(String workType, int yearsOfService) {
        if (workType == null || yearsOfService < 0) {
            throw new IllegalArgumentException();
        }
        ILeaveGrantPolicy leaveGrantPolicy = leaveGrantStrategyDynamicMap.get(workType);
        if (leaveGrantPolicy == null) {
            throw new NoSuchElementException();
        }

        return leaveGrantPolicy.calculateGrantDays(yearsOfService);
    }
}
