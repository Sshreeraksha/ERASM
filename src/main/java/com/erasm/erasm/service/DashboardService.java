
package com.erasm.erasm.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.erasm.erasm.dto.DashboardDTO;
import com.erasm.erasm.repository.AllocationRepository;
import com.erasm.erasm.repository.EmployeeRepository;
import com.erasm.erasm.repository.ProjectRepository;
import com.erasm.erasm.repository.SkillRepository;

@Service
public class DashboardService {

    private static final Logger logger = LoggerFactory.getLogger(DashboardService.class);

    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;
    private final AllocationRepository allocationRepository;

    public DashboardService(
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            SkillRepository skillRepository,
            AllocationRepository allocationRepository) {

        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.skillRepository = skillRepository;
        this.allocationRepository = allocationRepository;
    }

    public DashboardDTO getDashboardData() {

        logger.info("Dashboard accessed");

        long totalEmployees = employeeRepository.count();
        long totalProjects = projectRepository.count();
        long totalSkills = skillRepository.count();
        long totalAllocations = allocationRepository.count();

        // Employees not allocated to any project
        long benchEmployees = employeeRepository.countBenchEmployees();

        /*
         * TODO:
         * Replace this with ResourceRequestRepository.countByStatus("PENDING")
         * after the Resource Request module is fully implemented.
         */
        long pendingRequests = 0;

        return new DashboardDTO(
                totalEmployees,
                totalProjects,
                totalSkills,
                totalAllocations,
                benchEmployees,
                pendingRequests
        );
    
}
}

