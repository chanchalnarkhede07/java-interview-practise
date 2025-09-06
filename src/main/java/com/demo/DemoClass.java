package com.demo;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DemoClass {

    public static void main(String[] args) {
//name,dept,salary
        //max salary in each dept

        List<Employee> list = new ArrayList<Employee>();
        list.add(new Employee("ABC", "HR", 20000));
        list.add(new Employee("BOB", "HR", 30000));
        list.add(new Employee("XYZ", "IT", 10000));
        list.add(new Employee("PQR", "IT", 35000));
        list.add(new Employee("ABC", "HR", 25000));

        Map<String, Employee> newList = list.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                Optional::get
                        )
                ));

        list.stream()
                .collect(
                        Collectors.toMap(
                                Employee::getDepartment,
                                Function.identity(),
                                BinaryOperator.maxBy(
                                        Comparator.comparing(Employee::getSalary)
                                )
                        ))
                .forEach(
                        (dept, emp) ->
                                System.out.println(dept + " => " + emp)
                );

        Employee salary = list.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();

        System.out.println(salary);
    }
}
