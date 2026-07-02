package com.aptech.csw.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aptech.csw.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findAllByOrderByIdAsc();

    List<Employee> findByNameContainingIgnoreCaseOrderByIdAsc(String keyword);
}
