package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("akash","prajit","sayan");

       List<String> names = list.stream().map(String::toUpperCase).collect(Collectors.toList());

       System.out.println(names);
    }
}