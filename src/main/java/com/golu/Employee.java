package com.golu;

import java.util.List;
import java.util.Objects;

public class Employee {


    private String employeeName;
    private String department;
    private String band;
    private double salary;

    @Override
    public String toString() {
        return "Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", department='" + department + '\'' +
                ", band='" + band + '\'' +
                ", salary=" + salary +
                ", projectList=" + projectList +
                '}';
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getBand() {
        return band;
    }

    public void setBand(String band) {
        this.band = band;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<String> getProjectList() {
        return projectList;
    }

    public void setProjectList(List<String> projectList) {
        this.projectList = projectList;
    }

    private List<String> projectList;

    public Employee(String employeeName, String department, String band, double salary, List<String> projectList) {
        this.employeeName = employeeName;
        this.department = department;
        this.band = band;
        this.salary = salary;
        this.projectList = projectList;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Double.compare(salary, employee.salary) == 0 && Objects.equals(employeeName, employee.employeeName) && Objects.equals(department, employee.department) && Objects.equals(band, employee.band) && Objects.equals(projectList, employee.projectList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeName, department, band, salary, projectList);
    }
}
