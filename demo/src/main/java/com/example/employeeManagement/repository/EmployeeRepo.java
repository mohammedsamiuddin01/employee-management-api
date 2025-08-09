package com.example.employeeManagement.repository;
import com.example.employeeManagement.model.employee;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepo extends JpaRepository<employee,Long> {
    
}
