package com.example.leavemanagement.service;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.enums.LeaveStatus;

import java.util.List;

public interface LeaveRequestService {
    LeaveRequest applyLeave(Long empId, LeaveRequest request);
    LeaveRequest approveLeave(Long leaveId,boolean approve);
    LeaveRequest rejectLeave(Long leaveId);
    List<LeaveRequest> getAllLeaves();
    List<LeaveRequest> getLeavesByEmployee(Long empId);
    List<LeaveRequest> getLeavesByStatus(LeaveStatus status);
}