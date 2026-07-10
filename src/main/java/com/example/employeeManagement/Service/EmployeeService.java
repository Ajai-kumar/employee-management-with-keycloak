package com.example.employeeManagement.Service;

import com.example.employeeManagement.Dto.EmployeeRequestDto;
import com.example.employeeManagement.Dto.EmployeeResponseDto;
import com.example.employeeManagement.Dto.EmployeeUpdateReqDto;
import com.example.employeeManagement.Entity.Employee;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponseDto> fetchEmployeeList(Pageable pageable);

    EmployeeResponseDto fetchEmployeeById(long id);

    EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto);

    boolean updateEmployee(EmployeeUpdateReqDto employeeUpdateReqDto, long id);

    void deleteEmployee(long id);
}
