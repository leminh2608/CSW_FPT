package com.aptech.csw.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aptech.csw.model.Employee;
import com.aptech.csw.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getEmployees() {
        return employeeRepository.findAllByOrderByIdAsc();
    }

    public List<Employee> searchEmployees(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getEmployees();
        }
        return employeeRepository.findByNameContainingIgnoreCaseOrderByIdAsc(keyword.trim());
    }

    public Employee addEmployees(Employee employee) {
        employee.setId(null);
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Employee employee) {
        Employee existing = employeeRepository.findById(employee.getId())
                .orElseThrow(() -> new EmployeeNotFoundException(employee.getId()));
        existing.setName(employee.getName());
        existing.setSalary(employee.getSalary());
        return employeeRepository.save(existing);
    }
}
