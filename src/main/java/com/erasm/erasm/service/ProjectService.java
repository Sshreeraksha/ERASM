
package com.erasm.erasm.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.Project;
import com.erasm.erasm.exception.ProjectNotFoundException;
import com.erasm.erasm.repository.ProjectRepository;

@Service
public class ProjectService {

    private static final Logger logger = LoggerFactory.getLogger(ProjectService.class);

    private final ProjectRepository projectRepository;
    private final AuditLogService auditLogService;

    public ProjectService(ProjectRepository projectRepository,
                          AuditLogService auditLogService) {
        this.projectRepository = projectRepository;
        this.auditLogService = auditLogService;
    }

    public Project createProject(Project project) {

        Project savedProject = projectRepository.save(project);

        logger.info("Project created: {}", savedProject.getProjectName());

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Project"
        );

        return savedProject;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
    }

    public Project updateProject(Long id, Project updatedProject) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));

        project.setProjectName(updatedProject.getProjectName());
        project.setClientName(updatedProject.getClientName());
        project.setTechnologyStack(updatedProject.getTechnologyStack());
        project.setStartDate(updatedProject.getStartDate());
        project.setEndDate(updatedProject.getEndDate());
        project.setBudget(updatedProject.getBudget());
        project.setStatus(updatedProject.getStatus());

        Project savedProject = projectRepository.save(project);

        logger.info("Project updated: {}", savedProject.getProjectName());

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Project"
        );

        return savedProject;
    }

    public void deleteProject(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));

        projectRepository.delete(project);

        logger.info("Project deleted: {}", project.getProjectName());

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Project"
        );
    }
}

