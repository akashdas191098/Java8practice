package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Top3heights {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12,56,89,55,78,90,52);

        List<Integer> list2 = list.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3).collect(Collectors.toList());

        System.out.println(list2);
    }
}