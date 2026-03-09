package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,25,6,9,25,5,1,1,1,2,56,89);

        List<Integer> result = list.stream().distinct().collect(Collectors.toList());

        System.out.println(result);
    }
}