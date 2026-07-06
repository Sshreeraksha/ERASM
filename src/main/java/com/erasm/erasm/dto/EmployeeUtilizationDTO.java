package com.erasm.erasm.dto;

public class EmployeeUtilizationDTO {

    private Long employeeId;
    private String employeeCode;
    private String department;
    private String designation;
    private int allocationPercentage;
    private String utilizationStatus;

    public EmployeeUtilizationDTO() {
    }

    public EmployeeUtilizationDTO(Long employeeId,
                                  String employeeCode,
                                  String department,
                                  String designation,
                                  int allocationPercentage,
                                  String utilizationStatus) {

        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.department = department;
        this.designation = designation;
        this.allocationPercentage = allocationPercentage;
        this.utilizationStatus = utilizationStatus;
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

    public int getAllocationPercentage() {
        return allocationPercentage;
    }

    public void setAllocationPercentage(int allocationPercentage) {
        this.allocationPercentage = allocationPercentage;
    }

    public String getUtilizationStatus() {
        return utilizationStatus;
    }

    public void setUtilizationStatus(String utilizationStatus) {
        this.utilizationStatus = utilizationStatus;
    }
}