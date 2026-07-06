package com.erasm.erasm.repository;

import com.erasm.erasm.entity.Employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Bench employees = employees not assigned to any allocation
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.id NOT IN " +
           "(SELECT a.employee.id FROM Allocation a)")
    long countBenchEmployees();

	List<Employee> findBySkillsId(Long skillId);
}