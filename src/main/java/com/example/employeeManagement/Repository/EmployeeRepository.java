package com.example.employeeManagement.Repository;

import com.example.employeeManagement.Entity.Employee;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Page<Employee> findAllByStatus(String status, Pageable pageable);
    List<Employee> findByEmail(String email);
}
