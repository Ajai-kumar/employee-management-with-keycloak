package com.example.employeeManagement.Mapper;

import com.example.employeeManagement.Dto.EmployeeRequestDto;
import com.example.employeeManagement.Dto.EmployeeResponseDto;
import org.mapstruct.Mapper;
import com.example.employeeManagement.Entity.Employee;

@Mapper(componentModel = "spring")
public interface EmployeeRequestMapper {
    Employee toEntity(EmployeeRequestDto employeeRequestDto);

    EmployeeResponseDto toDto(Employee employee);
}
