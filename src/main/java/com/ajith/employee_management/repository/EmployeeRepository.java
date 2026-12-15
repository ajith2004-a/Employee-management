package com.ajith.employee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ajith.employee_management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}