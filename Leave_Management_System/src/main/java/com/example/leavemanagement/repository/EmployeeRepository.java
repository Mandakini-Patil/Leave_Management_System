package com.example.leavemanagement.repository;


import com.example.leavemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // we can add custom queries if needed, e.g.:
    boolean existsByEmail(String email);
}