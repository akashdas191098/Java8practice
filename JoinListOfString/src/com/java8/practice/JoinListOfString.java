package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class JoinListOfString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java", "Spring", "Microservices");

        String result = list.stream()
                .collect(Collectors.joining(", "));

        System.out.println(result);
    }
}