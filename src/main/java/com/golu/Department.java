package com.golu;

import java.util.List;

public class Department {

    private String department;
    private double averageSalary;
    private Employee highestPaidEmployee;
    private List<Employee> sortedEmployeesByBandAndSalary;
    private List<String> distinctProjects;

    public Department() {
    }

    public Department(String department, double averageSalary, Employee highestPaidEmployee, List<Employee> sortedEmployeesByBandAndSalary, List<String> distinctProjects) {
        this.department = department;
        this.averageSalary = averageSalary;
        this.highestPaidEmployee = highestPaidEmployee;
        this.sortedEmployeesByBandAndSalary = sortedEmployeesByBandAndSalary;
        this.distinctProjects = distinctProjects;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Department{" +
                "department='" + department + '\'' +
                ", averageSalary=" + averageSalary +
                ", highestPaidEmployee=" + highestPaidEmployee +
                ", sortedEmployeesByBandAndSalary=" + sortedEmployeesByBandAndSalary +
                ", distinctProjects=" + distinctProjects +
                '}';
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getAverageSalary() {
        return averageSalary;
    }

    public void setAverageSalary(double averageSalary) {
        this.averageSalary = averageSalary;
    }

    public Employee getHighestPaidEmployee() {
        return highestPaidEmployee;
    }

    public void setHighestPaidEmployee(Employee highestPaidEmployee) {
        this.highestPaidEmployee = highestPaidEmployee;
    }

    public List<Employee> getSortedEmployeesByBandAndSalary() {
        return sortedEmployeesByBandAndSalary;
    }

    public void setSortedEmployeesByBandAndSalary(List<Employee> sortedEmployeesByBandAndSalary) {
        this.sortedEmployeesByBandAndSalary = sortedEmployeesByBandAndSalary;
    }

    public List<String> getDistinctProjects() {
        return distinctProjects;
    }

    public void setDistinctProjects(List<String> distinctProjects) {
        this.distinctProjects = distinctProjects;
    }
}
