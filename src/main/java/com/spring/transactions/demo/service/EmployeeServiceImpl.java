package com.spring.transactions.demo.service;

import com.spring.transactions.demo.dao.EmployeeRepository;
import com.spring.transactions.demo.entity.Employee;
import com.spring.transactions.demo.model.EmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ServiceHelpler helpler;

    @Override
    @Transactional
    public Long createEmployee(EmployeeRequest employeeRequest) {
        Employee employee = new Employee();
        employee.setFirstName(employeeRequest.getFirstName());
        employee.setLastName(employeeRequest.getLastName());

        Employee createdEmployee = employeeRepository.save(employee);
        helpler.printEmployee();
        return createdEmployee.getEmployeeId();
    }

    @Override
    public Employee fetchEmployee(Long employeeId) {
        return employeeRepository.getById(employeeId);
    }
}
