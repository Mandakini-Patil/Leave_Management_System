package com.example.leavemanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import com.example.leavemanagement.enums.LeaveStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "leave_requests")
public class LeaveRequest {

   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each leave belongs to an employee
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    @JsonIgnore
    private Employee employee;

   
    private LocalDate startDate;


    private LocalDate endDate;

   
    private String reason;

    @Enumerated(EnumType.STRING)
 
    private LeaveStatus status = LeaveStatus.PENDING;

    // --- Constructors ---
    public LeaveRequest() {}

    public LeaveRequest(Employee employee, LocalDate startDate, LocalDate endDate, String reason) {
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = LeaveStatus.PENDING;
    }

    // --- Getters & Setters ---
    public Long getId() {
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id;
    	}

    public Employee getEmployee() { 
    	return employee; 
    	}
    public void setEmployee(Employee employee) { 
    	this.employee = employee; 
    	}

    public LocalDate getStartDate() { 
    	return startDate;
    	}
    public void setStartDate(LocalDate startDate) { 
    	this.startDate = startDate; 
    	}

    public LocalDate getEndDate() { 
    	return endDate; 
    	}
    public void setEndDate(LocalDate endDate) { 
    	this.endDate = endDate; 
    	}

    public String getReason() { 
    	return reason; 
    	}
    public void setReason(String reason) { 
    	this.reason = reason; 
    	}

    public LeaveStatus getStatus() { 
    	return status; 
    	}
    public void setStatus(LeaveStatus status) { 
    	this.status = status;
    	}
}