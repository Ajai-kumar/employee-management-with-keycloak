package com.example.employeeManagement.Controller;

import com.example.employeeManagement.Dto.EmployeeRequestDto;
import com.example.employeeManagement.Dto.EmployeeResponseDto;
import com.example.employeeManagement.Dto.EmployeeUpdateReqDto;
import com.example.employeeManagement.Entity.Employee;
import com.example.employeeManagement.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeResponseDto>> fetchEmployeeList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "true") boolean asc){
        Sort sort = Sort.unsorted();
        if(sortBy != null)
            sort = asc? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,size,sort);

        return new ResponseEntity<>((employeeService.fetchEmployeeList(pageable)),HttpStatus.OK);
    }

    @GetMapping("/employees/{id}")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public  ResponseEntity<EmployeeResponseDto> fetchEmployeeById(@PathVariable Long id){
        return  new ResponseEntity<>(employeeService.fetchEmployeeById(id),HttpStatus.OK);
    }

    @PostMapping("/admin/create-employee")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<EmployeeResponseDto> saveEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto){
        return new ResponseEntity<>(employeeService.saveEmployee(employeeRequestDto),HttpStatus.CREATED);
    }

    @PutMapping("/admin/update-employee/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateEmployee(@RequestBody EmployeeUpdateReqDto employeeUpdateReqDto, @PathVariable long id) {
        if (employeeService.updateEmployee(employeeUpdateReqDto, id))
            return new ResponseEntity<>("Employee details updated successfully!", HttpStatus.OK);
        else
            return new ResponseEntity<>("Updation failed!", HttpStatus.NOT_ACCEPTABLE);
    }

    @DeleteMapping("/admin/delete-employee/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> deleteEmployee(@PathVariable long id){
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("Employee deleted successfully!", HttpStatus.OK);
    }
}
