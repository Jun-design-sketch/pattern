package com.study.spring_practice.di.leaverequest.Repository;

import com.study.spring_practice.di.leaverequest.LeaveRequest;
import org.springframework.stereotype.Repository;

import java.util.HashMap;

@Repository
public class InMemoryLeaveRequestRepository implements LeaveRequestRepository{
    private final HashMap<String, LeaveRequest> memory = new HashMap<>();

    @Override
    public void save(LeaveRequest leaveRequest) {
        String key = leaveRequest.getUserId() + leaveRequest.getRequestId();
        if(!memory.containsKey(key)) {
            memory.put(leaveRequest.getUserId() + leaveRequest.getRequestId(), leaveRequest);
        } else {
            throw new IllegalStateException();
        }

    }

    @Override
    public LeaveRequest find(String key) {
        return memory.get(key);
    }
}
