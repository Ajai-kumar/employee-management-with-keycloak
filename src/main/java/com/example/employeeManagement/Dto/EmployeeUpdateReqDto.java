package com.example.employeeManagement.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;

public record EmployeeUpdateReqDto(
        String name,
        @Email(message = "Invalid Email ID!")
        String email,
//        @Min(value=0, message = "Age should be positive!")
        Integer age,
//        @Min(value=0, message = "Salary should be positive!")
        Double salary,
        String department,
        String status
) {
}
