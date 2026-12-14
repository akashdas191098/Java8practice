package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SecondHeights {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(50000, 70000, 90000, 70000, 80000, 90000);

//        Integer num = list.stream()
//                .sorted(Comparator.reverseOrder())
//                .skip(1)
//                .findFirst().get();
//
//        System.out.println(num);

        Integer secondHeightDistinct = list.stream().distinct().sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();

        System.out.println(secondHeightDistinct);
    }
}