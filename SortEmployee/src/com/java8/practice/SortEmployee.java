package com.java8.practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SortEmployee {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"Akash",900.00));
        employees.add(new Employee(2,"Prajit",800.00));
        employees.add(new Employee(3,"Saikat",900.00));
        employees.add(new Employee(4,"Niranjan",600.00));
        employees.add(new Employee(5,"suparna",400.00));
        employees.add(new Employee(6,"Sharan",200.00));
        employees.add(new Employee(7,"Nikhil",150.00));

        List<Employee> sortedEmployee = employees
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toUnmodifiableList());


//        sortedEmployee.stream().forEach(employee -> {
//            System.out.println("Name : "+employee.getName()+" Salary : "+employee.getSalary());
//        });

        List<Employee> twoWaySorting = employees
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed().thenComparing(Employee::getName))
                .collect(Collectors.toList());

        twoWaySorting.stream().forEach(employee -> {
            System.out.println("Name : "+employee.getName()+" Salary : "+employee.getSalary());
        });
    }
}