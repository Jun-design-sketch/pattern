package com.study.spring_practice.di.leaverequest;

import com.study.spring_practice.di.leaverequest.Repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;

    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public void save(LeaveRequest leaveRequest) {
            leaveRequestRepository.save(leaveRequest);
    }

    public void cancel(String key) {
        LeaveRequest leaveRequest = leaveRequestRepository.find(key);
        if(leaveRequest == null) {
            throw new NoSuchElementException();
        }
        leaveRequest.cancel();
    }
}
