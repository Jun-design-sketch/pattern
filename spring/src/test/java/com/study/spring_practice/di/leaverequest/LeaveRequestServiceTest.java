package com.study.spring_practice.di.leaverequest;

import com.study.spring_practice.di.leaverequest.Repository.LeaveRequestRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class LeaveRequestServiceTest {
    @Autowired
    LeaveRequestService leaveRequestService;

    @Test
    void saveTest() {
        LeaveRequest leaveRequest = new LeaveRequest("USR1", "REQ1");
        leaveRequestService.save(leaveRequest);
        assertThrows(
                IllegalStateException.class,
                () -> leaveRequestService.save(leaveRequest)
        );
    }

    @Test
    void cancelTestFail() {
        assertThrows(
                NoSuchElementException.class,
                () -> leaveRequestService.cancel("USR999"+"REQ999")
        );
    }

    @Test
    void cancelTestSuccess() {
        String u = "USR2";
        String r = "REQ2";
        LeaveRequest leaveRequest = new LeaveRequest(u, r);
        leaveRequestService.save(leaveRequest);
        assertEquals(LeaveRequest.RequestStatus.REQUESTED, leaveRequest.getStatus());
        leaveRequestService.cancel(u + r);
        assertEquals(LeaveRequest.RequestStatus.CANCELLED, leaveRequest.getStatus());
    }
}
