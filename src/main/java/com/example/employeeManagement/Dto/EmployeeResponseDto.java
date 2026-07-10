package com.example.employeeManagement.Dto;

public record EmployeeResponseDto(
        Long id,
        String name,
        String email,
        int age,
        double salary,
        String department
) {
}
