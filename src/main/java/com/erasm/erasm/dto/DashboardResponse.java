package com.erasm.erasm.dto;

public class DashboardResponse {

    private long totalEmployees;
    private long totalProjects;
    private long totalSkills;
    private long totalResourceRequests;
    private long pendingRequests;
    private long approvedRequests;
    private long rejectedRequests;
    private long totalAllocations;
    private long employeesOnBench;
    private long fullyUtilizedEmployees;

    public DashboardResponse() {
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

    public long getTotalResourceRequests() {
        return totalResourceRequests;
    }

    public void setTotalResourceRequests(long totalResourceRequests) {
        this.totalResourceRequests = totalResourceRequests;
    }

    public long getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(long pendingRequests) {
        this.pendingRequests = pendingRequests;
    }

    public long getApprovedRequests() {
        return approvedRequests;
    }

    public void setApprovedRequests(long approvedRequests) {
        this.approvedRequests = approvedRequests;
    }

    public long getRejectedRequests() {
        return rejectedRequests;
    }

    public void setRejectedRequests(long rejectedRequests) {
        this.rejectedRequests = rejectedRequests;
    }

    public long getTotalAllocations() {
        return totalAllocations;
    }

    public void setTotalAllocations(long totalAllocations) {
        this.totalAllocations = totalAllocations;
    }

    public long getEmployeesOnBench() {
        return employeesOnBench;
    }

    public void setEmployeesOnBench(long employeesOnBench) {
        this.employeesOnBench = employeesOnBench;
    }

    public long getFullyUtilizedEmployees() {
        return fullyUtilizedEmployees;
    }

    public void setFullyUtilizedEmployees(long fullyUtilizedEmployees) {
        this.fullyUtilizedEmployees = fullyUtilizedEmployees;
    }
}