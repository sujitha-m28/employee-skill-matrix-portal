package com.skillmatrix.employee_skill_matrix.dto;


public class DepartmentCoverage {

    private String department;
    private double coveredPercent;
    private double gapPercent;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCoveredPercent() {
        return coveredPercent;
    }

    public void setCoveredPercent(double coveredPercent) {
        this.coveredPercent = coveredPercent;
    }

    public double getGapPercent() {
        return gapPercent;
    }

    public void setGapPercent(double gapPercent) {
        this.gapPercent = gapPercent;
    }
}
