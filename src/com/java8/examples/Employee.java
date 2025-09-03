package com.java8.examples;

import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    int getSalary() { return salary; }
    String getName() { return name; }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 48000),
                new Employee("Bob", 52000),
                new Employee("Charlie", 60000),
                new Employee("Diana", 45000)
        );

        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());

        highEarners.forEach(e ->
                System.out.println(e.getName() + " earns " + e.getSalary())
        );
    }
}
