package com.study.spring_practice.di.leavegrant.Repository;

import com.study.spring_practice.di.leaveconsumption.LeaveConsumption;
import com.study.spring_practice.di.leavegrant.LeaveGrant;

public interface LeaveGrantRepository {
    public void grant(LeaveGrant leaveGrant);

    public void consume(LeaveConsumption leaveConsumption);
}
