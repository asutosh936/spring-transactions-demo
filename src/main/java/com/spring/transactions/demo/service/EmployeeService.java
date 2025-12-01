package com.spring.transactions.demo.service;

import com.spring.transactions.demo.entity.Employee;
import com.spring.transactions.demo.model.EmployeeRequest;

public interface EmployeeService {

    Long createEmployee(EmployeeRequest employeeRequest);
    Employee fetchEmployee(Long employeeId);
}
