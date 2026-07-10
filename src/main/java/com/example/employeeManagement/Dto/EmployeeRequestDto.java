package com.example.employeeManagement.Dto;

import jakarta.validation.constraints.*;

public record EmployeeRequestDto(
        @NotBlank(message = "Name should not be null or Empty!")
        String name,

        @NotNull(message = "Age should not be null or Empty!")
        @Min(value=1, message = "Age should be greater than zero!")
        Integer age,

        @NotNull(message = "Salary should not be null or Empty!")
        @Min(value=1, message = "Salary should be greater than zero!")
        Double salary,

        @NotNull(message = "Email should not be null or Empty!")
        @Email(message = "Invalid mail ID!")
        String email,

        @NotNull(message = "Department should not be null or Empty!")
        String department,

        String status
) {
}
