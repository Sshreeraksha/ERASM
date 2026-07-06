package com.erasm.erasm.dto;

public class DashboardDTO {

    private long totalEmployees;
    private long totalProjects;
    private long totalSkills;
    private long totalAllocations;
    private long benchEmployees;
    private long pendingRequests;

    public DashboardDTO() {
    }

    public DashboardDTO(long totalEmployees,
                        long totalProjects,
                        long totalSkills,
                        long totalAllocations,
                        long benchEmployees,
                        long pendingRequests) {

        this.totalEmployees = totalEmployees;
        this.totalProjects = totalProjects;
        this.totalSkills = totalSkills;
        this.totalAllocations = totalAllocations;
        this.benchEmployees = benchEmployees;
        this.pendingRequests = pendingRequests;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public long getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(long totalProjects) {
        this.totalProjects = totalProjects;
    }

    public long getTotalSkills() {
        return totalSkills;
    }

    public void setTotalSkills(long totalSkills) {
        this.totalSkills = totalSkills;
    }

    public long getTotalAllocations() {
        return totalAllocations;
    }

    public void setTotalAllocations(long totalAllocations) {
        this.totalAllocations = totalAllocations;
    }

    public long getBenchEmployees() {
        return benchEmployees;
    }

    public void setBenchEmployees(long benchEmployees) {
        this.benchEmployees = benchEmployees;
    }

    public long getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(long pendingRequests) {
        this.pendingRequests = pendingRequests;
    }
}