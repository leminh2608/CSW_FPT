package com.aptech.csw.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.aptech.csw.model.Employee;
import com.aptech.csw.repository.EmployeeRepository;

@SpringBootTest
@Transactional
class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void getEmployeesReturnsAllEmployeesOrderedById() {
        employeeRepository.deleteAll();
        Employee first = employeeRepository.save(new Employee("An Nguyen", new BigDecimal("1200.00")));
        Employee second = employeeRepository.save(new Employee("Binh Tran", new BigDecimal("1500.00")));

        List<Employee> employees = employeeService.getEmployees();

        assertThat(employees).extracting(Employee::getId).containsExactly(first.getId(), second.getId());
    }

    @Test
    void addEmployeesStoresNewEmployeeRecord() {
        Employee saved = employeeService.addEmployees(new Employee("Chi Le", new BigDecimal("1800.00")));

        assertThat(saved.getId()).isNotNull();
        assertThat(employeeRepository.findById(saved.getId())).get()
                .extracting(Employee::getName, Employee::getSalary)
                .containsExactly("Chi Le", new BigDecimal("1800.00"));
    }

    @Test
    void updateEmployeeModifiesExistingEmployeeRecord() {
        Employee saved = employeeRepository.save(new Employee("Duc Pham", new BigDecimal("2000.00")));
        Employee update = new Employee("Duc Pham Updated", new BigDecimal("2300.00"));
        update.setId(saved.getId());

        Employee updated = employeeService.updateEmployee(update);

        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getName()).isEqualTo("Duc Pham Updated");
        assertThat(updated.getSalary()).isEqualByComparingTo("2300.00");
    }
}
