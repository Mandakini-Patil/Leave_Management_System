package com.example.leavemanagement.serviceimpl;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.enums.LeaveStatus;
import com.example.leavemanagement.repository.EmployeeRepository;
import com.example.leavemanagement.repository.LeaveRequestRepository;
import com.example.leavemanagement.service.LeaveRequestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRepo;

    @Autowired
    private EmployeeRepository empRepo;

    @Override
    public LeaveRequest applyLeave(Long empId, LeaveRequest leave) {
        Employee emp = empRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        //  edge case: joining date
        if (leave.getStartDate().isBefore(emp.getJoiningDate())) {
            throw new RuntimeException("Leave cannot start before joining date");
        }
        // ✅ edge case: end date before start
        if (leave.getEndDate().isBefore(leave.getStartDate())) {
            throw new RuntimeException("End date cannot be before start date");
        }

        // ✅ calculate number of days
        long days = ChronoUnit.DAYS.between(leave.getStartDate(), leave.getEndDate()) + 1;
        if (days > emp.getLeaveBalance()) {
            throw new RuntimeException("Not enough leave balance");
        }

        leave.setEmployee(emp);
        leave.setStatus(LeaveStatus.PENDING);
        return leaveRepo.save(leave);
    }

    @Override
    public LeaveRequest approveLeave(Long leaveId, boolean approve) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        if (approve) {
            leave.setStatus(LeaveStatus.APPROVED);

            Employee emp = leave.getEmployee();
            long days = ChronoUnit.DAYS.between(leave.getStartDate(), leave.getEndDate()) + 1;
            emp.setLeaveBalance(emp.getLeaveBalance() - (int) days);
            empRepo.save(emp);
        } else {
            leave.setStatus(LeaveStatus.REJECTED);
        }

        return leaveRepo.save(leave);
    }

    // ✅ Optional method for direct rejection (can be used in a "Reject Leave" API)
    public LeaveRequest rejectLeave(Long leaveId) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        leave.setStatus(LeaveStatus.REJECTED);
        return leaveRepo.save(leave);
    }

    public List<LeaveRequest> getAllLeaves() {
        return leaveRepo.findAll();
    }

    @Override
    public List<LeaveRequest> getLeavesByEmployee(Long empId) {
        Employee emp = empRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return leaveRepo.findByEmployee(emp);
    }

    @Override
    public List<LeaveRequest> getLeavesByStatus(LeaveStatus status) {
        return leaveRepo.findByStatus(status);
    }
}