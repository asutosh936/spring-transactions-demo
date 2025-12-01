package com.spring.transactions.demo.controller;

import com.spring.transactions.demo.entity.Employee;
import com.spring.transactions.demo.model.EmployeeRequest;
import com.spring.transactions.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping(path = "/")
    public Long createEmployee(@RequestBody EmployeeRequest employeeRequest){
        return employeeService.createEmployee(employeeRequest);
    }

    @GetMapping(path = "/{userId}")
    public Employee fetchEmployee(@PathVariable String userId){
        return employeeService.fetchEmployee(Long.valueOf(userId));
    }
}
