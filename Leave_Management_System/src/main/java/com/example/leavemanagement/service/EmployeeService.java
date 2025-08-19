package com.example.leavemanagement.service;

import com.example.leavemanagement.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee addEmployee(Employee emp);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    void deleteEmployee(Long id);
}