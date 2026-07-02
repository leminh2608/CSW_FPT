package com.aptech.csw.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.aptech.csw.model.Employee;
import com.aptech.csw.repository.EmployeeRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    public DataSeeder(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            employeeRepository.save(new Employee("Nguyen Van An", new BigDecimal("1200.00")));
            employeeRepository.save(new Employee("Tran Thi Binh", new BigDecimal("1500.00")));
            employeeRepository.save(new Employee("Le Minh Chi", new BigDecimal("1800.00")));
        }
    }
}
