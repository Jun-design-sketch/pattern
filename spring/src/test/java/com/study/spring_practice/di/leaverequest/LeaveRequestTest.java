package com.study.spring_practice.di.leaverequest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LeaveRequestTest {
    @Test
    void cancelTest() {
        LeaveRequest leaveRequest1 = new LeaveRequest("USR1", "REQ1");
        LeaveRequest.RequestStatus status = leaveRequest1.getStatus();
        assertEquals(LeaveRequest.RequestStatus.REQUESTED, status);
        leaveRequest1.cancel();
        status = leaveRequest1.getStatus();
        assertEquals(LeaveRequest.RequestStatus.CANCELLED, status);
        assertThrows(
                IllegalStateException.class,
                () -> leaveRequest1.cancel()
        );
        status = leaveRequest1.getStatus();
        assertEquals(LeaveRequest.RequestStatus.CANCELLED, status);
    }
}
