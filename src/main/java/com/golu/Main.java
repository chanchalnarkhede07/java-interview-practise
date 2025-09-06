package com.golu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //highest paid employee
        //sort employee according band and salary
        //distinct project list
        //duplicate employee remove duplicate and create department wise list

        List<Employee> employeeList = List.of(
                new Employee("Alice", "IT", "6A", 35000, List.of("Inventory", "ChatBot")),
                new Employee("Davis", "IT", "6A", 40000, List.of("Billing", "Inventory")),
                new Employee("Bob", "HR", "7B", 25000, List.of("HRMS", "ChatBot")),
                new Employee("Charlie", "HR", "6B", 30000, List.of("HRMS", "ChatBot")),
                new Employee("Alice", "IT", "6A", 35000, List.of("Inventory", "ChatBot"))
        );

        System.out.println("Original Employee List: ");
        employeeList.forEach(System.out::println);
        System.out.println("+++++++++++++++++++++++++++++++++++++");
        System.out.println();

        //1).Removed Duplicates Employee
        List<Employee> removeDuplicateEmployeeList = employeeList.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Remove Duplicates Employee from List: ");
        removeDuplicateEmployeeList.forEach(System.out::println);
        System.out.println("+++++++++++++++++++++++++++++++++++++");
        System.out.println();

        Map<String, List<Employee>> filterDepartmentEmpList = removeDuplicateEmployeeList.stream()
                .collect(
                        Collectors.groupingBy(Employee::getDepartment)
                );

        List<Department> departmentList = new ArrayList<>();

        filterDepartmentEmpList.entrySet()
                .forEach(entry -> {
                    Department department = new Department();
                    department.setDepartment(entry.getKey());

                    //2). Sort Employee By Band And Salary
                    List<Employee> sortedList = entry.getValue().stream()
                            .sorted(
                                    Comparator.comparing(Employee::getBand)
                                            .thenComparing(
                                                    Comparator.comparingDouble(Employee::getSalary)
                                                            .reversed()))
                            .toList();

                    department.setSortedEmployeesByBandAndSalary(sortedList);

                    //3). Highest Paid Employee
                    Employee highPaidEmployee = entry.getValue().stream()
                            .max(Comparator.comparing(Employee::getSalary))
                            .get();

                    department.setHighestPaidEmployee(highPaidEmployee);

                    //4). AverageSalary of the employee
                    double averageSalary = entry.getValue().stream()
                            .map(Employee::getSalary)
                            .collect(Collectors.averagingDouble(Double::doubleValue));

                    department.setAverageSalary(averageSalary);

                    //4). List of distinct projects in department
                    List<String> distinctProjectList = entry.getValue().stream()
                            .flatMap(emp -> emp.getProjectList().stream())
                            .distinct()
                            .collect(Collectors.toList());

                    department.setDistinctProjects(distinctProjectList);

                    departmentList.add(department);
                });



        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Result List: ");
        departmentList.forEach(e->
                System.out.println(e)
        );


    }
}