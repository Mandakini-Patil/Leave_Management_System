package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.enums.LeaveStatus;
import com.example.leavemanagement.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService service;   // Interface, not Impl

    //  Apply for leave
    @PostMapping("/apply/{empId}")
    public LeaveRequest applyLeave(@PathVariable Long empId, @RequestBody LeaveRequest request) {
        return service.applyLeave(empId, request);
    }

    //  Approve leave
    @PutMapping("/{leaveId}/approve")
    public LeaveRequest approveLeave(@PathVariable Long leaveId) {
        return service.approveLeave(leaveId, false);
    }

    //  Reject leave
    @PutMapping("/{leaveId}/reject")
    public LeaveRequest rejectLeave(@PathVariable Long leaveId) {
        return service.rejectLeave(leaveId);
    }

    //  Get all leaves
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return service.getAllLeaves();
    }

    //  Get leaves of a single employee
    @GetMapping("/employee/{empId}")
    public List<LeaveRequest> getLeavesByEmployee(@PathVariable Long empId) {
        return service.getLeavesByEmployee(empId);
    }

    //  Get leaves by status
    @GetMapping("/status/{status}")
    public List<LeaveRequest> getLeavesByStatus(@PathVariable LeaveStatus status) {
        return service.getLeavesByStatus(status);
    }
}