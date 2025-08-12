package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Aspect
public class EmployeeService {

    private final EmployeeRepository repo;

    public Employee saveEmployee(Employee employee) {
        return repo.save(employee);
    }


    public Employee findEmployeeById(UUID id) {

        return  repo.findById(id).orElseThrow(()->new RuntimeException("Employee Id not found"));
    }
}

