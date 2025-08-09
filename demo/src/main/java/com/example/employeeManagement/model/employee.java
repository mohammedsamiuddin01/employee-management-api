package com.example.employeeManagement.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class employee {
    @Id
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Department is required")
    private String department;

    @Min(value = 1000, message = "Salary must be at least 1000")
    private double salary;

   @NotBlank(message = "Role is required")
    private String role;


    
}
