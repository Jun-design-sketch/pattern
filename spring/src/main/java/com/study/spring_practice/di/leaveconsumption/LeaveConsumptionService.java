package com.study.spring_practice.di.leaveconsumption;

import com.study.spring_practice.di.leaveconsumption.Repository.LeaveConsumptionRepository;
import com.study.spring_practice.di.leavegrant.Repository.LeaveGrantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LeaveConsumptionService {
    LeaveConsumptionRepository leaveConsumptionRepository;
    LeaveGrantRepository leaveGrantRepository;

    public LeaveConsumptionService(
            LeaveConsumptionRepository leaveConsumptionRepository,
            LeaveGrantRepository leaveGrantRepository
    ) {
        this.leaveConsumptionRepository = leaveConsumptionRepository;
        this.leaveGrantRepository = leaveGrantRepository;
    }

    public void consume(
            String userId, LocalDate consumedDate, int daysUsed, LocalDate usedFrom, java.time.LocalDate usedTo
    ) {
        LeaveConsumption leaveConsumption = new LeaveConsumption(userId, consumedDate, daysUsed, usedFrom, usedTo);
        leaveGrantRepository.consume(leaveConsumption);
        leaveConsumptionRepository.consume(leaveConsumption);
    }
}
