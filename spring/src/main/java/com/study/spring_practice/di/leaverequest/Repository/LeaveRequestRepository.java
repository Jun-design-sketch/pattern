package com.study.spring_practice.di.leaverequest.Repository;

import com.study.spring_practice.di.leaverequest.LeaveRequest;

public interface LeaveRequestRepository {
    public void save(LeaveRequest leaveRequest);

    LeaveRequest find(String key);
}
