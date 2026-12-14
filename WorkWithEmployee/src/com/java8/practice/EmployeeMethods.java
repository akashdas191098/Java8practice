package com.java8.practice;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeMethods {


    public List<Employee> findAllInIt(List<Employee> employees) {

       return employees.stream()
                .filter(e->e.getDepartment()=="IT")
                .collect(Collectors.toList());
    }

    public void printEmployees(List<Employee> employees){
        employees.stream()
                .forEach(e->System.out.println("Name : "+e.getName()
                +", Department : "+e.getDepartment()+", Salary : "+e.getSalary()+", Age : "+e.getAge()));
    }

    public Employee heightsSalary(List<Employee> employees) {
        return employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).get();
    }

    public Employee secondHeightsSalary(List<Employee> employees) {
        return employees
                .stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1).findFirst().get();
    }

    public List<Employee> sortBySalary(List<Employee> employees) {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.toList());
    }

    public List<Employee> sortBySalaryThenName(List<Employee> employees) {
        return employees
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed().thenComparing(Employee::getName))
                .collect(Collectors.toList());
    }


    public Map<String, List<Employee>> groupByDept(List<Employee> employees) {
        return employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList()));
    }

    public Map<String, Long> countByDept(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
    }

    public Map<String, Double> avgByDept(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
    }

    public Map<String, Employee> youngestByDept(List<Employee> employees) {
        return employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                ,Collectors.collectingAndThen(Collectors.minBy(Comparator.comparing(Employee::getAge)),
                        Optional::get)));

    }

    public Employee nthHeightsSalary(List<Employee> employees, int i) {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(i-1).findFirst().get();
    }

    public Map<String, Employee> deptWiseMaxSalary(List<Employee> employees) {
        return employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                        ,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                Optional::get)));
    }

//    public List<Employee> salaryGreaterByAvg(List<Employee> employees) {
//
//        Map<String,Double> avgSalary = avgByDept(employees);
//        return employees
//                .stream()
//                .filter(e->e.getSalary()> avgSalary.get(e))
//                .collect(Collectors.toList());
//    }

    public Integer LongestName(List<Employee> employees){
        return employees
                .stream().map(Employee::getName).sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1).findFirst().get().length();
    }

    public Map<Integer,String> employeeMap(List<Employee> employees){
        return employees.stream()
                .collect(Collectors.toMap(Employee::getId,Employee::getName));
    }

    public Map<Boolean, List<Employee>> partitionBySalary(List<Employee> employees){
        return employees.stream()
                .collect(Collectors.partitioningBy(e->e.getSalary()>60000));
    }
}
