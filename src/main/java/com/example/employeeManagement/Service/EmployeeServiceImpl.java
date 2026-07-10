package com.example.employeeManagement.Service;

import com.example.employeeManagement.Dto.EmployeeRequestDto;
import com.example.employeeManagement.Mapper.EmployeeRequestMapper;
import com.example.employeeManagement.Dto.EmployeeResponseDto;
import com.example.employeeManagement.Dto.EmployeeUpdateReqDto;
import com.example.employeeManagement.Entity.Employee;
import com.example.employeeManagement.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    static List<String> statusList = new ArrayList<>();
    static {
        statusList.add("ACTIVE");
        statusList.add("INACTIVE");
    }

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeRequestMapper employeeRequestMapper;

    @Override
    public List<EmployeeResponseDto> fetchEmployeeList(Pageable pageable){
        Page<Employee> employeePageList = employeeRepository.findAllByStatus("ACTIVE",pageable);
        List<Employee> employeeList = employeePageList.getContent();
        if(employeeList.isEmpty()){
            throw new NoSuchElementException("No employee registered yet!");
        }
        List<EmployeeResponseDto> list = new ArrayList<>();
        employeeList.forEach(each -> {
            list.add(employeeRequestMapper.toDto(each));
        });
        return list;
    }

    @Override
    public EmployeeResponseDto fetchEmployeeById(long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Employee Id not found!"));
        return employeeRequestMapper.toDto(employee);
    }

    @Override
    public EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto){
        Employee emp = employeeRequestMapper.toEntity(employeeRequestDto);

            if(!employeeRepository.findByEmail(emp.getEmail()).isEmpty())
                throw new IllegalArgumentException("Provided Email already exists!");

        if(employeeRequestDto.status() == null)
            emp.setStatus("ACTIVE");
        else if(statusList.contains(employeeRequestDto.status().toUpperCase()))
            emp.setStatus(employeeRequestDto.status().toUpperCase());
        else
            throw new IllegalArgumentException("Invalid status!");

        emp.setCreatedAt(LocalDateTime.now());
        emp.setUpdatedAt(LocalDateTime.now());
        employeeRepository.save(emp);

        return employeeRequestMapper.toDto(emp);
    }

    @Override
    public boolean updateEmployee(EmployeeUpdateReqDto employeeUpdateReqDto, long id){
        Optional<Employee> employeeOpt = employeeRepository.findById(id);
        Employee emp = employeeOpt.orElseThrow(() -> new NoSuchElementException("Employee Id not found!"));

        if (!(employeeUpdateReqDto.name() == null || employeeUpdateReqDto.name().isEmpty()))
            emp.setName(employeeUpdateReqDto.name());

        if (!(employeeUpdateReqDto.age() == null)){
            emp.setAge(employeeUpdateReqDto.age());
        }

        if (!(employeeUpdateReqDto.salary() == null)){
            emp.setSalary(employeeUpdateReqDto.salary());
        }

        if (!(employeeUpdateReqDto.email() == null || employeeUpdateReqDto.email().isEmpty()))
            if(employeeRepository.findByEmail(employeeUpdateReqDto.email()).isEmpty())
                emp.setEmail(employeeUpdateReqDto.email());
            else
                throw new IllegalArgumentException("Provided Email already exists!");

        if (!(employeeUpdateReqDto.status() == null || employeeUpdateReqDto.status().isEmpty()))
            if(statusList.contains(employeeUpdateReqDto.status().toUpperCase()))
                emp.setStatus(employeeUpdateReqDto.status().toUpperCase());
            else
                throw new IllegalArgumentException("Invalid status!");

        if (!(employeeUpdateReqDto.department() == null)){
            emp.setDepartment(employeeUpdateReqDto.department());
        }

        emp.setUpdatedAt(LocalDateTime.now());

        employeeRepository.save(emp);

        return true;
    }

    @Override
    public void deleteEmployee(long id){
        Optional<Employee> employeeOpt= employeeRepository.findById(id);
        Employee employee = employeeOpt.orElseThrow(()-> new NoSuchElementException("Employee Id not found!"));

        employee.setStatus("INACTIVE");
        employeeRepository.save(employee);
    }

}
