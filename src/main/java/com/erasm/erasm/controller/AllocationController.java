package com.erasm.erasm.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.erasm.dto.BenchEmployeeDTO;
import com.erasm.erasm.dto.EmployeeUtilizationDTO;
import com.erasm.erasm.entity.Allocation;
import com.erasm.erasm.service.AllocationService;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Allocation createAllocation(@RequestBody Allocation allocation) {
        return allocationService.createAllocation(allocation);
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    public List<Allocation> getAllAllocations() {
        return allocationService.getAllAllocations();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public Allocation getAllocationById(@PathVariable Long id) {
        return allocationService.getAllocationById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Allocation updateAllocation(@PathVariable Long id,
                                       @RequestBody Allocation allocation) {
        return allocationService.updateAllocation(id, allocation);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteAllocation(@PathVariable Long id) {
        allocationService.deleteAllocation(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/utilization")
    public List<EmployeeUtilizationDTO> getEmployeeUtilizationReport() {
        return allocationService.getEmployeeUtilizationReport();
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/bench")
    public List<BenchEmployeeDTO> getBenchEmployees() {
        return allocationService.getBenchEmployees();
    }
}