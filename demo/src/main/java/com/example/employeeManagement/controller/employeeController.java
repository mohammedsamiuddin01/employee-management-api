package com.example.employeeManagement.controller;
import com.example.employeeManagement.model.employee;
import com.example.employeeManagement.repository.EmployeeRepo;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@SecurityRequirement(name = "basicAuth")
@RestController
@RequestMapping("/employees")
public class employeeController {
    @Autowired 
    private EmployeeRepo employeeRepo;

    @GetMapping
    public List<employee> getAllEmployees() {
        return employeeRepo.findAll();
    }
    @PostMapping()
    public employee createEmployee(@Valid @RequestBody employee employee) {
        return employeeRepo.save(employee);
    }

   
    // GET a single employee by id
    @GetMapping("/{id}")
    public employee getEmployeeById(@PathVariable Long id) {
        return employeeRepo.findById(id).orElse(null);
    }

    // PUT (update) an employee
   @PutMapping("/{id}")
public ResponseEntity<employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody employee updatedEmployee) {
    Optional<employee> optionalEmployee = employeeRepo.findById(id);

    if (optionalEmployee.isPresent()) {
        employee employee = optionalEmployee.get();
        employee.setName(updatedEmployee.getName());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setSalary(updatedEmployee.getSalary());
        employee.setRole(updatedEmployee.getRole());
        

        employeeRepo.save(employee);
        return ResponseEntity.ok(employee);
    } else {
        return ResponseEntity.notFound().build();
    }
}


    // DELETE an employee
    @DeleteMapping("/{id}")
public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
    Optional<employee> optionalEmployee = employeeRepo.findById(id);

    if (optionalEmployee.isPresent()) {
        employeeRepo.deleteById(id);
        return ResponseEntity.ok("Employee with ID " + id + " deleted successfully.");
    } else {
        return ResponseEntity.notFound().build();
    }
}

    
}
