package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService service;


@PostMapping("/save")
    public ResponseEntity<?>saveEmployee(@RequestBody Employee employee){

        return  new ResponseEntity<Employee>(service.saveEmployee(employee),HttpStatus.OK);
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<?> findEmployeeById(@PathVariable UUID id){

        return  new ResponseEntity<Employee>(service.findEmployeeById(id),HttpStatus.OK);
    }
}
