package com.study.spring_practice.di.leavegrant;

import com.study.spring_practice.di.leavegrant.Repository.LeaveGrantRepository;
import com.study.spring_practice.di.leavegrant.Strategy.LeaveGrantStrategy;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Map;

@Service
public class LeaveGrantService {
    private final LeaveGrantRepository leaveGrantRepository;
    private final Map<String, LeaveGrantStrategy> leaveGrantStrategyMap;

    public LeaveGrantService(
            LeaveGrantRepository leaveGrantRepository,
            Map<String, LeaveGrantStrategy> leaveGrantStrategyMap
    ) {
        this.leaveGrantRepository = leaveGrantRepository;
        this.leaveGrantStrategyMap = leaveGrantStrategyMap;
    }

    // TODO: Open-Closed Principle
    public int leaveGrantCalculate(String workType, int yearsOfService) {
        if (workType == null) {
            throw new IllegalArgumentException();
        }

        if(workType.equals("REGULAR")) {
            LeaveGrantStrategy leaveGrantStrategy = leaveGrantStrategyMap.get("leaveGrantRegularWorkerStrategy");
            return leaveGrantStrategy.calculate(yearsOfService);
        } else if(workType.equals("PART")) {
            LeaveGrantStrategy leaveGrantStrategy = leaveGrantStrategyMap.get("leaveGrantPartWorkerStrategy");
            return leaveGrantStrategy.calculate(yearsOfService);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void leaveGrantSave(String leaveGrantId, String userId, LocalDate validFrom, int grantDays) {
        if(grantDays <= 0){
            throw new IllegalArgumentException();
        }
        LocalDate validTo = validFrom.plusYears(2).minusDays(1);
        LeaveGrant leaveGrant = new LeaveGrant(userId, leaveGrantId, validFrom, validTo, grantDays);
        leaveGrantRepository.grant(leaveGrant);
    }
}
