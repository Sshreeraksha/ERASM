package com.erasm.erasm.dto;

public class EmployeeRecommendationDTO {

    private Long employeeId;
    private String employeeCode;
    private String department;
    private String designation;
    private int experience;
    private int currentAllocation;

    public EmployeeRecommendationDTO() {
    }

    public EmployeeRecommendationDTO(Long employeeId,
                                     String employeeCode,
                                     String department,
                                     String designation,
                                     int experience,
                                     int currentAllocation) {

        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.department = department;
        this.designation = designation;
        this.experience = experience;
        this.currentAllocation = currentAllocation;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public int getCurrentAllocation() {
        return currentAllocation;
    }

    public void setCurrentAllocation(int currentAllocation) {
        this.currentAllocation = currentAllocation;
    }
}