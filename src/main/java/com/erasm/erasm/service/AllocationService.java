package com.erasm.erasm.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.erasm.erasm.dto.BenchEmployeeDTO;
import com.erasm.erasm.dto.EmployeeUtilizationDTO;
import com.erasm.erasm.entity.Allocation;
import com.erasm.erasm.entity.Employee;
import com.erasm.erasm.exception.AllocationException;
import com.erasm.erasm.repository.AllocationRepository;
import com.erasm.erasm.repository.EmployeeRepository;

@Service
public class AllocationService {

    private static final Logger logger =
            LoggerFactory.getLogger(AllocationService.class);

    private final AllocationRepository allocationRepository;
    private final EmployeeRepository employeeRepository;
    private final AuditLogService auditLogService;

    public AllocationService(AllocationRepository allocationRepository,
                             EmployeeRepository employeeRepository,
                             AuditLogService auditLogService) {

        this.allocationRepository = allocationRepository;
        this.employeeRepository = employeeRepository;
        this.auditLogService = auditLogService;
    }

    // ================= CREATE =================

    public Allocation createAllocation(Allocation allocation) {

        Long employeeId = allocation.getEmployee().getId();

        List<Allocation> allocations =
                allocationRepository.findByEmployeeId(employeeId);

        int totalAllocation = allocations.stream()
                .mapToInt(Allocation::getAllocationPercentage)
                .sum();

        if (totalAllocation + allocation.getAllocationPercentage() > 100) {
            throw new AllocationException(
                    "Employee allocation cannot exceed 100%");
        }

        Allocation savedAllocation = allocationRepository.save(allocation);

        logger.info("Employee {} allocated {}% to project {}",
                savedAllocation.getEmployee().getId(),
                savedAllocation.getAllocationPercentage(),
                savedAllocation.getProject().getId());

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Allocation"
        );

        return savedAllocation;
    }

    // ================= READ =================

    public List<Allocation> getAllAllocations() {
        return allocationRepository.findAll();
    }

    public Allocation getAllocationById(Long id) {

        return allocationRepository.findById(id)
                .orElseThrow(() ->
                        new AllocationException("Allocation not found"));
    }

    // ================= UPDATE =================

    public Allocation updateAllocation(Long id,
                                       Allocation updatedAllocation) {

        Allocation allocation = allocationRepository.findById(id)
                .orElseThrow(() ->
                        new AllocationException("Allocation not found"));

        Long employeeId = updatedAllocation.getEmployee().getId();

        List<Allocation> allocations =
                allocationRepository.findByEmployeeId(employeeId);

        int totalAllocation = allocations.stream()
                .filter(a -> !a.getId().equals(id))
                .mapToInt(Allocation::getAllocationPercentage)
                .sum();

        if (totalAllocation + updatedAllocation.getAllocationPercentage() > 100) {
            throw new AllocationException(
                    "Employee allocation cannot exceed 100%");
        }

        allocation.setEmployee(updatedAllocation.getEmployee());
        allocation.setProject(updatedAllocation.getProject());
        allocation.setAllocationPercentage(updatedAllocation.getAllocationPercentage());
        allocation.setStartDate(updatedAllocation.getStartDate());
        allocation.setEndDate(updatedAllocation.getEndDate());
        allocation.setStatus(updatedAllocation.getStatus());

        Allocation savedAllocation = allocationRepository.save(allocation);

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Allocation"
        );

        return savedAllocation;
    }

    // ================= DELETE =================

    public void deleteAllocation(Long id) {

        Allocation allocation = allocationRepository.findById(id)
                .orElseThrow(() ->
                        new AllocationException("Allocation not found"));

        allocationRepository.delete(allocation);

        logger.info("Allocation deleted with id {}", id);

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Allocation"
        );
    }

    // ================= UTILIZATION REPORT =================

    public List<EmployeeUtilizationDTO> getEmployeeUtilizationReport() {

        List<EmployeeUtilizationDTO> report = new ArrayList<>();

        List<Employee> employees = employeeRepository.findAll();

        for (Employee employee : employees) {

            List<Allocation> allocations =
                    allocationRepository.findByEmployeeId(employee.getId());

            int total = allocations.stream()
                    .mapToInt(Allocation::getAllocationPercentage)
                    .sum();

            String status;

            if (total == 0)
                status = "Bench";
            else if (total == 100)
                status = "Fully Allocated";
            else
                status = "Partially Allocated";

            report.add(new EmployeeUtilizationDTO(
                    employee.getId(),
                    employee.getEmployeeCode(),
                    employee.getDepartment(),
                    employee.getDesignation(),
                    total,
                    status));
        }

        return report;
    }

    // ================= BENCH EMPLOYEES =================

    public List<BenchEmployeeDTO> getBenchEmployees() {

        List<BenchEmployeeDTO> benchEmployees = new ArrayList<>();

        List<Employee> employees = employeeRepository.findAll();

        for (Employee employee : employees) {

            List<Allocation> allocations =
                    allocationRepository.findByEmployeeId(employee.getId());

            int total = allocations.stream()
                    .mapToInt(Allocation::getAllocationPercentage)
                    .sum();

            if (total == 0) {

                benchEmployees.add(new BenchEmployeeDTO(
                        employee.getId(),
                        employee.getEmployeeCode(),
                        employee.getDepartment(),
                        employee.getDesignation(),
                        employee.getExperience()
                ));
            }
        }

        return benchEmployees;
    }
}
