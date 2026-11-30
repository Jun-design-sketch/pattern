package com.study.spring_practice.di.leaverequest;

public class LeaveRequest {
    public enum RequestStatus {
        REQUESTED, REJECTED, APPROVED, CANCELLED
    }
    private RequestStatus requestStatus;
    private final String userId;
    private final String requestId;

    public LeaveRequest(String userId, String requestId) {
        this.requestStatus = RequestStatus.REQUESTED;
        this.userId = userId;
        this.requestId = requestId;
    }

    public RequestStatus getStatus() {
        return requestStatus;
    }

    public String getUserId() {
        return userId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void approve() {
        if(requestStatus.equals(RequestStatus.REQUESTED)) {
            requestStatus = RequestStatus.APPROVED;
        } else {
            throw new IllegalStateException();
        }
    }

    public void reject() {
        if(requestStatus.equals(RequestStatus.REQUESTED)) {
            requestStatus = RequestStatus.REJECTED;
        } else {
            throw new IllegalStateException();
        }
    }

    public void cancel() {
        if(requestStatus.equals(RequestStatus.REQUESTED)){
            requestStatus = RequestStatus.CANCELLED;
        } else {
            throw new IllegalStateException();
        }
    }
}
