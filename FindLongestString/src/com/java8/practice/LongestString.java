package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LongestString {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java","Microservices","Spring");

        String longest = words.stream()
                .max(Comparator.comparing(String::length)).get();

        System.out.println(longest);
    }
}