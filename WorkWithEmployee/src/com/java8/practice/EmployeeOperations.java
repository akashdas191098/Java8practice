package com.java8.practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class EmployeeOperations {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "John Doe", "IT", 50000, 28));
        employees.add(new Employee(2, "Jane Smith", "IT", 55000, 32));
        employees.add(new Employee(3, "Michael Johnson", "HR", 60000, 35));
        employees.add(new Employee(4, "Emily Davis", "IT", 52000, 26));
        employees.add(new Employee(5, "Robert Brown", "Finance", 58000, 40));
        employees.add(new Employee(6, "Sarah Wilson", "HR", 61000, 38));
        employees.add(new Employee(7, "David Martinez", "Finance", 56000, 29));
        employees.add(new Employee(8, "Lisa Anderson", "IT", 59000, 34));
        employees.add(new Employee(9, "James Taylor", "Sales", 56000, 31));
        employees.add(new Employee(10, "Karen Thomas", "HR", 63000, 42));

        EmployeeMethods employeeMethods = new EmployeeMethods();

        List<Employee> allInIt = employeeMethods.findAllInIt(employees);

        System.out.println("All in IT : ");
        employeeMethods.printEmployees(allInIt);

        Employee employee = employeeMethods.heightsSalary(employees);

        System.out.println("Employee with heights salary : "+employee.toString());

        Employee employeeSecondHeights = employeeMethods.secondHeightsSalary(employees);

        System.out.println("Employee with 2ndheights salary : "+employeeSecondHeights.toString());

        List<Employee> sortBySalary = employeeMethods.sortBySalary(employees);

        System.out.println("sort by salary: ");
        employeeMethods.printEmployees(sortBySalary);

        List<Employee> sortBySalaryThenName = employeeMethods.sortBySalaryThenName(employees);
        System.out.println("sort by salary then name: ");
        employeeMethods.printEmployees(sortBySalaryThenName);

        Map<String, List<Employee>> depratmentMap = employeeMethods.groupByDept(employees);

        System.out.println("group by dept: ");
        //System.out.println(depratmentMap);
        depratmentMap.keySet().stream()
                .forEach(e->System.out.println("Dept : "+e+" | Employess"+depratmentMap.get(e)));

        Map<String, Long> countByDept = employeeMethods.countByDept(employees);

        System.out.println("count by dept : \n"+countByDept);

        Map<String,Double> avgByDept = employeeMethods.avgByDept(employees);

        System.out.println("Avg by dept : \n"+avgByDept);

        Map<String,Employee> youngestEmpEachDept = employeeMethods.youngestByDept(employees);

        System.out.println("youngest from dept : \n"+youngestEmpEachDept);

        Employee nthheightsSalary = employeeMethods.nthHeightsSalary(employees,3);

        System.out.println("nth heights salary : "+nthheightsSalary.toString());

        Map<String, Employee> deptWiseMaxSalary = employeeMethods.deptWiseMaxSalary(employees);

        System.out.println("dept wise max salary : "+deptWiseMaxSalary);

//        List<Employee> salaryGreaterByavg = employeeMethods.salaryGreaterByAvg(employees);
//
//        System.out.println("salarg greater by dept avg : "+salaryGreaterByavg);

        System.out.println("\n2nd Longest name : "+employeeMethods.LongestName(employees));

        System.out.println("\nEmployee Map\n");

        Map<Integer,String> employeeMap = employeeMethods.employeeMap(employees);
        employeeMap.forEach((id,name)->System.out.println(id+" -> "+name));

        System.out.println("Partition by name\n");
        employeeMethods.partitionBySalary(employees).forEach((result,employeeData)->System.out.println(result+" -> "+employeeData.stream().map(Employee::getName).collect(Collectors.toList())));
    }
}