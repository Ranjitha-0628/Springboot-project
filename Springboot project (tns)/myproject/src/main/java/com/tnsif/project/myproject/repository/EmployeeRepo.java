package com.tnsif.project.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.project.myproject.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
  }
