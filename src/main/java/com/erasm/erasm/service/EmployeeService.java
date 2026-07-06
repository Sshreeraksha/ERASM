
package com.erasm.erasm.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.erasm.dto.EmployeeRecommendationDTO;
import com.erasm.erasm.entity.Allocation;
import com.erasm.erasm.entity.Employee;
import com.erasm.erasm.repository.AllocationRepository;
import com.erasm.erasm.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AllocationRepository allocationRepository;
    private final AuditLogService auditLogService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           AllocationRepository allocationRepository,
                           AuditLogService auditLogService) {

        this.employeeRepository = employeeRepository;
        this.allocationRepository = allocationRepository;
        this.auditLogService = auditLogService;
    }

    // ================= CRUD =================

    public Employee createEmployee(Employee employee) {

        Employee savedEmployee = employeeRepository.save(employee);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Employee"
        );

        return savedEmployee;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setEmployeeCode(updatedEmployee.getEmployeeCode());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setDesignation(updatedEmployee.getDesignation());
        employee.setExperience(updatedEmployee.getExperience());
        employee.setPhone(updatedEmployee.getPhone());
        employee.setUser(updatedEmployee.getUser());
        employee.setSkills(updatedEmployee.getSkills());

        Employee savedEmployee = employeeRepository.save(employee);

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Employee"
        );

        return savedEmployee;
    }

    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employeeRepository.delete(employee);

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Employee"
        );
    }

    // ================= Employee Recommendation =================

    public List<EmployeeRecommendationDTO> recommendEmployees(Long skillId) {

        List<Employee> employees = employeeRepository.findBySkillsId(skillId);

        List<EmployeeRecommendationDTO> recommendations = new ArrayList<>();

        for (Employee employee : employees) {

            List<Allocation> allocations =
                    allocationRepository.findByEmployeeId(employee.getId());

            int totalAllocation = allocations.stream()
                    .mapToInt(Allocation::getAllocationPercentage)
                    .sum();

            if (totalAllocation < 100) {

                recommendations.add(
                        new EmployeeRecommendationDTO(
                                employee.getId(),
                                employee.getEmployeeCode(),
                                employee.getDepartment(),
                                employee.getDesignation(),
                                employee.getExperience(),
                                totalAllocation
                        )
                );
            }
        }

        recommendations.sort(
                Comparator.comparingInt(EmployeeRecommendationDTO::getCurrentAllocation)
                        .thenComparing(
                                EmployeeRecommendationDTO::getExperience,
                                Comparator.reverseOrder()
                        )
        );

        return recommendations;
    }
}

