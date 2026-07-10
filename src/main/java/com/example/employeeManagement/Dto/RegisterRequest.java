package com.example.employeeManagement.Dto;

public record RegisterRequest(
        String email,
        String password,
        String roles)
{}
